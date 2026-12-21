package gnoolson.saturday.app.script;

import gnoolson.saturday.common.eventbus.EventBus;
import gnoolson.saturday.common.eventbus.events.ScriptErrorEvent;
import gnoolson.saturday.common.model.vo.ScriptId;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ScriptErrorEventPublisherImpl implements ScriptErrorEventPublisher {

    private final EventBus eventBus;

    /*
     *
     *
     * */
    @Override
    public void execute(ScriptId scriptId, Exception ex) {
        eventBus.emit(new ScriptErrorEvent(scriptId, ex));
    }

}
