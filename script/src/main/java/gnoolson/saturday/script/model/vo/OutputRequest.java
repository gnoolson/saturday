package gnoolson.saturday.script.model.vo;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public abstract class OutputRequest {

    @Getter
    private final OutputRequestId id = new OutputRequestId();

    /*
     *
     *
     * */
    abstract public boolean setResult(Object data);

}
