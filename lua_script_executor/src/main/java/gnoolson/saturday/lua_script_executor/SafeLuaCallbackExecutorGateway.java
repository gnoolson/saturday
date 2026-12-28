package gnoolson.saturday.lua_script_executor;

import org.luaj.vm2.LuaFunction;
import org.luaj.vm2.LuaValue;
import org.luaj.vm2.Varargs;

public interface SafeLuaCallbackExecutorGateway {

    Varargs execute(String scriptId, CheckScriptSandboxGateway checkScriptSandboxGateway, LuaFunction function, LuaValue... args);

}
