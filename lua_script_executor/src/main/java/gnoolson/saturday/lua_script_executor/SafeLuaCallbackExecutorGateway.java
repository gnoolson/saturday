package gnoolson.saturday.lua_script_executor;

import org.luaj.vm2.*;

public interface SafeLuaCallbackExecutorGateway {

    Varargs execute(String scriptId, CheckScriptSandboxGateway checkScriptSandboxGateway, LuaFunction function, LuaValue... args);

}
