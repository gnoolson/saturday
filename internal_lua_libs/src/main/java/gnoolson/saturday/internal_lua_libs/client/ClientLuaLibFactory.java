package gnoolson.saturday.internal_lua_libs.client;

import gnoolson.saturday.internal_lua_libs.client.lua.ClientInternalService;
import gnoolson.saturday.lua_script_executor.lib.LuaLib;
import gnoolson.saturday.lua_script_executor.lib.LuaLibFactory;
import gnoolson.saturday.lua_script_executor.lib.SafeLuaCallbackExecutor;

public class ClientLuaLibFactory implements LuaLibFactory {

    @Override
    public String getLuaLibId() {
        return Id.VALUE;
    }

    @Override
    public LuaLib getInstance(String scriptId, SafeLuaCallbackExecutor safeLuaCallbackExecutor) {
        return new ClientInternalService();
    }

}
