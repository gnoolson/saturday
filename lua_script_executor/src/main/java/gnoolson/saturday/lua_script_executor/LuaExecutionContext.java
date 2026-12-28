package gnoolson.saturday.lua_script_executor;


public final class LuaExecutionContext {

    private static final ThreadLocal<String> ACTIVE_SCRIPT_ID = new ThreadLocal<>();

    private LuaExecutionContext() {
    }

    public static void enter(String scriptId) {
        ACTIVE_SCRIPT_ID.set(scriptId);
    }

    public static void exit() {
        ACTIVE_SCRIPT_ID.remove();
    }

    public static boolean isInsideScript(String scriptId) {
        String id = ACTIVE_SCRIPT_ID.get();
        return scriptId != null && scriptId.equals(id);
    }

}