package gnoolson.saturday.app.config;

import gnoolson.saturday.broker.model.MQTTBroker;
import gnoolson.saturday.broker.port.inbount.ShutdownMQTTBrokerUseCase;
import gnoolson.saturday.client.application.MQTTClientManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.ContextClosedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Log4j2
@Component
@RequiredArgsConstructor
public class ShutdownListener {

    @Autowired
    private final MQTTClientManager mqttClientManager;
    private final MQTTBroker mqttBroker;

    /*
     *
     *
     * */
    @EventListener
    public void onShutdown(ContextClosedEvent event) {
        mqttClientManager.shutdown();
        mqttBroker.shutdown();
    }

}