package gnoolson.saturday.script.model;

import gnoolson.saturday.common.ring.Ring;
import gnoolson.saturday.common.ring.RingArrayImpl;
import gnoolson.saturday.common.time.TimeProvider;
import gnoolson.saturday.common.time.vo.TimeInMs;
import gnoolson.saturday.script.model.vo.OutputRequest;
import gnoolson.saturday.script.model.vo.OutputRequestId;
import gnoolson.saturday.script.model.vo.OutputResponse;
import gnoolson.saturday.script.model.vo.OutputSessionId;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Log4j2
@RequiredArgsConstructor
public class OutputSession {

    private final TimeInMs TTL = TimeInMs.of(5000);
    @Getter
    private final OutputSessionId outputSessionId;
    private final Ring<UndeliveredResponse> undeliveredResponses = new RingArrayImpl<>(16);
    private final TimeProvider timeProvider;

    private OutputRequest request;

    /*
     *
     *
     * */
    public synchronized void registrationRequest(OutputRequest outputRequest) {
        if (undeliveredResponses.isEmpty()) {
            this.request = outputRequest;
            return;
        }

        List<Object> listToResponse = new ArrayList<>(undeliveredResponses.size());
        for (int i = 0; i < undeliveredResponses.size(); i++) {
            UndeliveredResponse undeliveredResponse = undeliveredResponses.poll();
            if (undeliveredResponse.expired.isMore(timeProvider.now()))
                listToResponse.add(undeliveredResponse.response.getValue());
        }

        if (listToResponse.isEmpty()) {
            this.request = outputRequest;
        } else {
            outputRequest.setResult(listToResponse);
        }
    }

    public synchronized void send(OutputResponse response) {
        if (request != null) {
            request.setResult(Collections.singletonList(response.getValue()));
            request = null;
        } else {
            undeliveredResponses.add(new UndeliveredResponse(response, timeProvider.now().add(TTL)));
        }
    }

    public synchronized void clearRequest() {
        request = null;
    }

    public synchronized Optional<OutputRequestId> getRequestId() {
        if (request == null)
            return Optional.empty();

        return Optional.of(request.getId());
    }

    /*
     *
     *
     * */
    @RequiredArgsConstructor
    private static class UndeliveredResponse {
        final OutputResponse response;
        final TimeInMs expired;
    }

}
