package gnoolson.saturday.common.eventbus.events;

import gnoolson.saturday.common.model.vo.ScriptId;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.ToString;

@EqualsAndHashCode
@ToString
@Getter
@RequiredArgsConstructor
public class ScriptErrorEvent implements Event {

    private final ScriptId scriptId;
    private final Exception ex;

}
