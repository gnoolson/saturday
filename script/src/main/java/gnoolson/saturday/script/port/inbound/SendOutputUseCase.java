package gnoolson.saturday.script.port.inbound;

import gnoolson.saturday.script.model.vo.OutputResponse;
import gnoolson.saturday.script.model.vo.OutputSessionId;

public interface SendOutputUseCase {

    void execute(OutputSessionId outputSessionId, OutputResponse response);

}
