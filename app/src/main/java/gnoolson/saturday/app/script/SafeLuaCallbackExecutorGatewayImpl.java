package gnoolson.saturday.app.script;

import gnoolson.locker.Locker;
import gnoolson.saturday.common.locker.LockId;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.lua_script_executor.SafeLuaCallbackExecutorGateway;
import gnoolson.saturday.lua_script_executor.CheckScriptSandboxGateway;
import gnoolson.saturday.lua_script_executor.LuaExecutionContext;
import gnoolson.saturday.lua_script_executor.utils.LuaErrorUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

import java.util.UUID;
import java.util.concurrent.*;

@Log4j2
@RequiredArgsConstructor
public class SafeLuaCallbackExecutorGatewayImpl implements SafeLuaCallbackExecutorGateway {

    private final Locker locker;
    private final ExecutorService executor = Executors.newCachedThreadPool();
    private final long maxExecutionTime;
    private final ScriptErrorEventPublisher scriptErrorEventPublisher;

    /*
     *
     *
     * */
    @Override
    public Varargs execute(String scriptIdStr, CheckScriptSandboxGateway checkScriptSandboxGateway, org.luaj.vm2.LuaFunction function, LuaValue... args) {
        if (LuaExecutionContext.isInsideScript(scriptIdStr)) {
            return syncCall(function, args);
        } else {
            return asyncCall(scriptIdStr, checkScriptSandboxGateway, function, args);
        }
    }

    /*
     *
     *
     *
     * */
    public Varargs syncCall(org.luaj.vm2.LuaFunction function, LuaValue... args) {
        return function.invoke(args);
    }

    public Varargs asyncCall(String scriptIdStr, CheckScriptSandboxGateway checkScriptSandboxGateway, org.luaj.vm2.LuaFunction function, LuaValue... args) {
        ScriptId scriptId = ScriptId.of(UUID.fromString(scriptIdStr));

        try {
            if (LuaExecutionContext.isInsideScript(scriptIdStr)) {
                throw new IllegalStateException("AsyncLuaCallbackExecutor must be called asynchronously (outside the script execution thread).");
            }

            try (Locker.LockHandle ignore = locker.lockIds(LockId.of(scriptId))) {
                if (!checkScriptSandboxGateway.isValid()) {
                    if (log.isDebugEnabled()) {
                        log.debug("Callback. Sandbox is not valid");
                    }
                    return LuaValue.NIL;
                }

                Callable<Varargs> task = () -> {
                    return function.invoke(args);
                };

                Future<Varargs> future = executor.submit(task);

                try {
                    return future.get(maxExecutionTime, TimeUnit.MILLISECONDS);
                } catch (TimeoutException e) {
                    future.cancel(true);
                    throw new RuntimeException(String.format("Callback execution time limit exceeded (%d ms)", maxExecutionTime)); // +
                } catch (Exception e) {
                    throw LuaErrorUtil.getLuaError(e); // +
                }
            }

        } catch (Exception ex) {
            if (log.isDebugEnabled())
                log.debug("Callback exception", ex);

            scriptErrorEventPublisher.execute(scriptId, ex);
            return LuaValue.NIL;
        }
    }

}
