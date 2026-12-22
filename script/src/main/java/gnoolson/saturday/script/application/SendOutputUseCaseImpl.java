package gnoolson.saturday.script.application;

import gnoolson.saturday.script.model.vo.OutputResponse;
import gnoolson.saturday.script.model.vo.OutputSessionId;
import gnoolson.saturday.script.port.inbound.SendOutputUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class SendOutputUseCaseImpl implements SendOutputUseCase {
    
    private final OutputService outputService;

    /*
    *
    *
    * */
    @Override
    public void execute(OutputSessionId outputSessionId, OutputResponse response) {
        outputService.send(outputSessionId, response);
    }
    
}
