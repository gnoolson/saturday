package gnoolson.saturday.internal_lua_libs.client_info;

import gnoolson.saturday.internal_lua_libs.client_info.lua.ClientLuaModule;
import gnoolson.saturday.lua_script_executor.lib.LuaLib;
import gnoolson.saturday.lua_script_executor.lib.LuaLibFactory;
import gnoolson.saturday.lua_script_executor.lib.SafeLuaCallbackExecutor;

public class ClientInfoLuaLibFactory implements LuaLibFactory {

    @Override
    public String getLuaLibId() {
        return Id.VALUE;
    }

    @Override
    public LuaLib getInstance(String scriptId, SafeLuaCallbackExecutor safeLuaCallbackExecutor) {
        return new ClientLuaModule();
    }

}
