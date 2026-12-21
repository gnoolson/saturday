package gnoolson.saturday.lua_script_executor.lib;

public interface LuaLibFactory {

    String getLuaLibId();

    LuaLib getInstance(String scriptId, SafeLuaCallbackExecutor safeLuaCallbackExecutor);

}
