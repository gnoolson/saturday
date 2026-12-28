package gnoolson.saturday.script.port.outbound;

import gnoolson.saturday.common.model.vo.ClientId;
import gnoolson.saturday.common.model.vo.ClientName;
import gnoolson.saturday.common.model.vo.ScriptId;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

public interface ClientRepositoryGateway {

    List<Client> findClientsByConnectionEventHandler(ScriptId id);

    List<Client> findClientsByDisconnectionEventHandler(ScriptId id);

    /*
     *
     *
     * */
    @Getter
    @RequiredArgsConstructor
    class Client {
        private final ClientName name;
        private final ClientId id;
    }

}
