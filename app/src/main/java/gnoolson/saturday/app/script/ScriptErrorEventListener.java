package gnoolson.saturday.app.script;

import gnoolson.saturday.app.script.launch.ScriptLauncherForScriptErrorHandler;
import gnoolson.saturday.common.eventbus.Callback;
import gnoolson.saturday.common.eventbus.EventBus;
import gnoolson.saturday.common.eventbus.events.ScriptErrorEvent;
import gnoolson.saturday.script.application.ScriptErrorHandler;

public class ScriptErrorEventListener implements Callback<ScriptErrorEvent> {

    private final ScriptErrorHandler scriptErrorHandler;
    private final ScriptLauncherForScriptErrorHandler scriptLauncherForScriptErrorHandler;

    /*
     *
     *
     * */
    public ScriptErrorEventListener(EventBus eventBus, ScriptErrorHandler scriptErrorHandler, ScriptLauncherForScriptErrorHandler scriptLauncherForScriptErrorHandler) {
        this.scriptErrorHandler = scriptErrorHandler;
        this.scriptLauncherForScriptErrorHandler = scriptLauncherForScriptErrorHandler;

        eventBus.on(ScriptErrorEvent.class, this);
    }

    @Override
    public void exec(ScriptErrorEvent event) {
        scriptErrorHandler.execute(event.getScriptId(), event.getEx(), scriptLauncherForScriptErrorHandler);
    }

}
