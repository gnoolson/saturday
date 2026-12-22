package gnoolson.saturday.script.port.inbound;

import gnoolson.saturday.script.model.vo.OutputRequestId;

public interface OutputRequestTimeoutUseCase {

    void execute(OutputRequestId id);

}
