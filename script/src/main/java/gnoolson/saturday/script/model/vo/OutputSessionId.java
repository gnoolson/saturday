package gnoolson.saturday.script.model.vo;

import gnoolson.saturday.common.model.vo.EmptyId;
import gnoolson.saturday.common.model.vo.Id;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.common.validator.ValueObjectValidator;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.UUID;

@Getter
@EqualsAndHashCode
@ToString
public class OutputSessionId implements Id {

    private final UUID value;

    /*
     *
     *
     * */
    private OutputSessionId() {
        this.value = EmptyId.getValue();
    }

    public OutputSessionId(UUID value) {
        ValueObjectValidator.checkNotNull(value, "OutputSessionId"); // +
        this.value = value;
    }

    public static OutputSessionId of(UUID value) {
        return new OutputSessionId(value);
    }

    public static OutputSessionId empty() {
        return new OutputSessionId();
    }

    public boolean isEmpty() {
        return EmptyId.isEmpty(this.value);
    }

    @Override
    public String getStringValue() {
        return "output_session_id:" + value.toString();
    }
    }