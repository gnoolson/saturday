package gnoolson.saturday.script.port.outbound;

import gnoolson.saturday.common.model.vo.ClientId;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.common.model.vo.SubscriptionId;
import gnoolson.saturday.common.model.vo.TopicFilter;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

public interface SubscriptionRepositoryGateway {

    List<Subscription> findSubscriptionsByScriptHandler(ScriptId id);

    /*
     *
     *
     * */
    @Getter
    @RequiredArgsConstructor
    class Subscription {
        private final TopicFilter topicFilter;
        private final SubscriptionId id;
        private final ClientId clientId;
    }

}
