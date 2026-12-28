package gnoolson.saturday.lua_script_executor;

import gnoolson.saturday.lua_script_executor.lib.SafeLuaCallbackExecutor;
import lombok.Setter;
import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

@Setter
public class SafeLuaCallbackExecutorImpl implements SafeLuaCallbackExecutor {

    private String scriptId;
    private CheckScriptSandboxGateway checkScriptSandboxGateway;
    private SafeLuaCallbackExecutorGateway safeLuaCallbackExecutorGateway;

    /*
     *
     *
     * */
    @Override
    public void setup(String scriptId, CheckScriptSandboxGateway checkScriptSandboxGateway, SafeLuaCallbackExecutorGateway safeLuaCallbackExecutorGateway) {
        this.scriptId = scriptId;
        this.checkScriptSandboxGateway = checkScriptSandboxGateway;
        this.safeLuaCallbackExecutorGateway = safeLuaCallbackExecutorGateway;
    }

    @Override
    public Varargs execute(LuaFunction luaFunction, LuaValue... args) {
        return safeLuaCallbackExecutorGateway.execute(scriptId, checkScriptSandboxGateway, luaFunction, args);
    }

}