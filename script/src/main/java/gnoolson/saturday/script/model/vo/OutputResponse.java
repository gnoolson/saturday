package gnoolson.saturday.script.model.vo;

import gnoolson.saturday.common.validator.ValueObjectValidator;
import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode
public class OutputResponse {

    private final String value;

    /*
     *
     *
     * */
    public OutputResponse(String value) {
        ValueObjectValidator.checkNotNull(value, "value"); // +
        this.value = value;
    }

}
