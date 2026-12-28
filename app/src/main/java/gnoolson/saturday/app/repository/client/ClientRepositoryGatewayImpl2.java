package gnoolson.saturday.app.repository.client;

import gnoolson.saturday.app.repository.client.entity.ClientEntity;
import gnoolson.saturday.common.model.vo.ClientId;
import gnoolson.saturday.common.model.vo.ClientName;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.script.port.outbound.ClientRepositoryGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Repository
public class ClientRepositoryGatewayImpl2 implements ClientRepositoryGateway {

    private final ClientJPARepository clientJPARepository;

    /*
     *
     *
     * */
    @Override
    public List<Client> findClientsByConnectionEventHandler(ScriptId id) {
        List<ClientEntity> clients = clientJPARepository.findClientsByConnectionEventHandler(id.getValue());

        return clients.stream().map(client -> new Client(ClientName.of(client.getName()), ClientId.of(client.getId()))).collect(Collectors.toList());
    }

    @Override
    public List<Client> findClientsByDisconnectionEventHandler(ScriptId id) {
        List<ClientEntity> clients = clientJPARepository.findClientsByDisconnectionEventHandler(id.getValue());

        return clients.stream().map(client -> new Client(ClientName.of(client.getName()), ClientId.of(client.getId()))).collect(Collectors.toList());
    }

}
