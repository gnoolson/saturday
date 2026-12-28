package gnoolson.saturday.script.port.inbound;

import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.script.model.vo.OutputRequest;
import gnoolson.saturday.script.model.vo.OutputSessionId;

public interface RegistrationOutputRequestUseCase {

    void execute(ScriptId scriptId, OutputSessionId outputSessionId, OutputRequest outputRequest);

}
