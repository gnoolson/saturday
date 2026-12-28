package gnoolson.saturday.lua_script_executor.lib;

import gnoolson.saturday.lua_script_executor.CheckScriptSandboxGateway;
import gnoolson.saturday.lua_script_executor.SafeLuaCallbackExecutorGateway;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public interface SafeLuaCallbackExecutor {

    void setup(String scriptId, CheckScriptSandboxGateway checkScriptSandboxGateway, SafeLuaCallbackExecutorGateway safeLuaCallbackExecutorGateway);

    Varargs execute(org.luaj.vm2.LuaFunction luaFunction, LuaValue... args);

}
