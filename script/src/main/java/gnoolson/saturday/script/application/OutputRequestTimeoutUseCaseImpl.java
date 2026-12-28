package gnoolson.saturday.script.application;

import gnoolson.saturday.script.model.vo.OutputRequestId;
import gnoolson.saturday.script.port.inbound.OutputRequestTimeoutUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class OutputRequestTimeoutUseCaseImpl implements OutputRequestTimeoutUseCase {

    private final OutputService outputService;

    /*
     *
     *
     * */
    @Override
    public void execute(OutputRequestId id) {
        outputService.timeout(id);
    }

}
