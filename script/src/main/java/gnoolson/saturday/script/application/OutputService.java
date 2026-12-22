package gnoolson.saturday.script.application;


import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.script.model.vo.OutputRequest;
import gnoolson.saturday.script.model.vo.OutputRequestId;
import gnoolson.saturday.script.model.vo.OutputResponse;
import gnoolson.saturday.script.model.vo.OutputSessionId;

public interface OutputService {

    void registration(ScriptId scriptId, OutputSessionId outputSessionId, OutputRequest outputRequest);

    void timeout(OutputRequestId id);

    boolean send(OutputSessionId outputSessionId, OutputResponse response);

}
