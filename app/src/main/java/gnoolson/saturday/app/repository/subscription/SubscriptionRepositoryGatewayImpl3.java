package gnoolson.saturday.app.repository.subscription;

import gnoolson.saturday.app.repository.subscription.entity.SubscriptionEntity;
import gnoolson.saturday.common.model.vo.ClientId;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.common.model.vo.SubscriptionId;
import gnoolson.saturday.common.model.vo.TopicFilter;
import gnoolson.saturday.script.port.outbound.SubscriptionRepositoryGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Repository
public class SubscriptionRepositoryGatewayImpl3 implements SubscriptionRepositoryGateway {

    private final SubscriptionJPARepository subscriptionJPARepository;

    /*
     *
     *
     * */
    @Override
    public List<Subscription> findSubscriptionsByScriptHandler(ScriptId id) {
        List<SubscriptionEntity> subscriptions = subscriptionJPARepository.findSubscriptionsByScriptHandler(id.getValue());

        return subscriptions.stream().map(subscription -> new Subscription(
                TopicFilter.of(subscription.getTopicFilter()),
                SubscriptionId.of(subscription.getId()),
                ClientId.of(subscription.getClient().getId())
        )).collect(Collectors.toList());
    }

}
