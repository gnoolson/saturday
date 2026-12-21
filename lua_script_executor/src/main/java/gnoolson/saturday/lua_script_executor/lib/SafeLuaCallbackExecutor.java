package gnoolson.saturday.lua_script_executor.lib;

import gnoolson.saturday.lua_script_executor.SafeLuaCallbackExecutorGateway;
import gnoolson.saturday.lua_script_executor.CheckScriptSandboxGateway;
import org.luaj.vm2.*;

public interface SafeLuaCallbackExecutor {

    void setup(String scriptId, CheckScriptSandboxGateway checkScriptSandboxGateway, SafeLuaCallbackExecutorGateway safeLuaCallbackExecutorGateway);

    Varargs execute(org.luaj.vm2.LuaFunction luaFunction, LuaValue... args);

}
