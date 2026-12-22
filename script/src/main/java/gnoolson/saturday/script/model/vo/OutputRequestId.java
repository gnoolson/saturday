package gnoolson.saturday.script.model.vo;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import java.util.UUID;

@Getter
@EqualsAndHashCode
@ToString
public class OutputRequestId {

    private final UUID value;

    /*
     *
     *
     * */
    public OutputRequestId() {
        this.value = UUID.randomUUID();
    }

}