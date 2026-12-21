package gnoolson.saturday.app.script.launch;

import gnoolson.saturday.app.script.ScriptData;
import gnoolson.saturday.app.script.ScriptDataProvider;
import gnoolson.saturday.app.script.lib.LuaLibProvider;
import gnoolson.saturday.common.cache.Cache;
import gnoolson.saturday.common.cache.CachingTime;
import gnoolson.saturday.common.cache.Entity;
import gnoolson.saturday.common.cache.EntityProvider;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.lua_script_executor.*;
import gnoolson.saturday.lua_script_executor.lib.SafeLuaCallbackExecutor;
import gnoolson.saturday.lua_script_executor.lib.Functionality;
import lombok.RequiredArgsConstructor;

import java.io.File;
import java.util.Collection;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class ScriptExecutor {

    private final File luaLib;
    private final boolean luajFullAccess;
    private final LuaScriptExecutor luaScriptExecutor;
    private final Cache<ScriptId, Sandbox> cache;
    private final LuaLibProvider luaLibProvider;
    private final SafeLuaCallbackExecutorGateway safeLuaCallbackExecutorGateway;

    /*
     *
     *
     * */
    public void prod(Collection<Functionality> functionalities, ScriptId scriptId, ScriptDataProvider scriptDataProvider) {
        Sandbox sandbox = cache.getAndProlongOrCreate(scriptId, new EntityProviderImpl(scriptDataProvider));
        sandbox.setupFunctionalities(functionalities);
        luaScriptExecutor.execute(sandbox);
    }

    public long dev(Collection<Functionality> functionalities, ScriptId scriptId, ScriptDataProvider scriptDataProvider) {
        Sandbox sandbox = createSandbox(scriptId, scriptDataProvider.execute(scriptId));
        sandbox.setupFunctionalities(functionalities);
        return luaScriptExecutor.execute(sandbox);
    }

    /*
     *
     *
     * */
    private Sandbox createSandbox(ScriptId scriptId, ScriptData scriptData) {
        SafeLuaCallbackExecutor safeLuaCallbackExecutor = new SafeLuaCallbackExecutorImpl();

        Sandbox sandbox = new Sandbox(
                new gnoolson.saturday.lua_script_executor.ScriptData(
                        new Script(
                                scriptData.getScript().getId().getValue().toString(),
                                scriptData.getScript().getName().getValue(),
                                scriptData.getScript().getCode().getValue()
                        ),
                        scriptData.getIncludedScripts().stream().map(obj -> {
                            return new Script(
                                    obj.getId().getValue().toString(),
                                    obj.getName().getValue(),
                                    obj.getCode().getValue()
                            );
                        }).collect(Collectors.toList())
                ),
                luajFullAccess,
                luaLibProvider.initLibs(scriptId.getValue().toString(), safeLuaCallbackExecutor),
                luaLib
        );

        safeLuaCallbackExecutor.setup(scriptId.getValue().toString(), new CheckScriptSandboxGateway() {
            @Override
            public boolean isValid() {
                return sandbox.isValid();
            }
        }, safeLuaCallbackExecutorGateway);

        return sandbox;
    }

    /*
     *
     *
     * */
    @RequiredArgsConstructor
    public class EntityProviderImpl implements EntityProvider<ScriptId, Sandbox> {

        private final ScriptDataProvider scriptDataProvider;

        @Override
        public Entity<Sandbox> create(ScriptId id) {
            ScriptData scriptData = scriptDataProvider.execute(id);
            Sandbox sandbox = ScriptExecutor.this.createSandbox(id, scriptData);

            return new Entity<Sandbox>() {
                @Override
                public CachingTime getCachingTime() {
                    return scriptData.getCachingTime();
                }

                @Override
                public Sandbox getValue() {
                    return sandbox;
                }

                @Override
                public void destroy() {
                    sandbox.invalid();
                }
            };
        }

    }

}
