package gnoolson.saturday.app.script;

import gnoolson.saturday.common.model.vo.ScriptId;

public interface ScriptErrorEventPublisher {
    //     if (log.isDebugEnabled())
//             log.debug("Exception", ex);
//
//                scriptErrorHandler.execute(scriptId, ex, errorScriptLauncher);
    void execute(ScriptId scriptId, Exception ex);

}
