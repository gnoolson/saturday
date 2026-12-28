package gnoolson.saturday.script.application;

import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.script.model.vo.OutputRequest;
import gnoolson.saturday.script.model.vo.OutputSessionId;
import gnoolson.saturday.script.port.inbound.RegistrationOutputRequestUseCase;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RegistrationOutputRequestUseCaseImpl implements RegistrationOutputRequestUseCase {

    private final OutputService outputService;

    /*
     *
     *
     * */
    @Override
    public void execute(ScriptId scriptId, OutputSessionId outputSessionId, OutputRequest outputRequest) {
        outputService.registration(scriptId, outputSessionId, outputRequest);
    }

}
