package gnoolson.saturday.script.application;

import gnoolson.locker.Locker;
import gnoolson.saturday.common.cache.Cache;
import gnoolson.saturday.common.cache.CachingTime;
import gnoolson.saturday.common.cache.Entity;
import gnoolson.saturday.common.cache.EntityProvider;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.common.time.TimeProvider;
import gnoolson.saturday.common.time.vo.TimeInSec;
import gnoolson.saturday.script.model.OutputSession;
import gnoolson.saturday.script.model.vo.OutputRequest;
import gnoolson.saturday.script.model.vo.OutputRequestId;
import gnoolson.saturday.script.model.vo.OutputResponse;
import gnoolson.saturday.script.model.vo.OutputSessionId;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class OutputServiceImpl implements OutputService {

    private final Cache<OutputSessionId, OutputSession> cache;
    private final TimeProvider timeProvider;

    /*
     *
     *
     * */
    public OutputServiceImpl(TimeProvider timeProvider, Locker locker) {
        this.timeProvider = timeProvider;
        this.cache = new Cache<>(TimeInSec.of(5), timeProvider, new EntityProviderImpl(), locker);
    }

    @Override
    public synchronized void registration(ScriptId scriptId, OutputSessionId outputSessionId, OutputRequest outputRequest) {
        OutputSession outputSession = cache.getAndProlongOrCreate(outputSessionId);
        outputSession.registrationRequest(outputRequest);
    }

    @Override
    public synchronized void timeout(OutputRequestId id) {
        for (OutputSession outputSession : sessions(cache)) {
            Optional<OutputRequestId> outputRequestId = outputSession.getRequestId();
            outputRequestId.ifPresent(requestId -> {
                if (requestId.equals(id)) {
                    outputSession.clearRequest();
                }
            });
        }
    }

    @Override
    public synchronized boolean send(OutputSessionId outputSessionId, OutputResponse response) {
        Optional<OutputSession> sessionOpt = cache.getIfExists(outputSessionId);
        if (!sessionOpt.isPresent())
            return false;

        OutputSession outputSession = sessionOpt.get();
        outputSession.send(response);
        return false;
    }

    /*
     *
     *
     * */
    private static List<OutputSession> sessions(Cache<OutputSessionId, OutputSession> cache) {
        Set<OutputSessionId> ids = cache.getIds();
        List<OutputSession> result = new ArrayList<>();

        for (OutputSessionId outputSessionId : ids) {
            Optional<OutputSession> sessionOpt = cache.getIfExists(outputSessionId);
            sessionOpt.ifPresent(result::add);
        }

        return result;
    }

    private class EntityProviderImpl implements EntityProvider<OutputSessionId, OutputSession> {
        @Override
        public Entity<OutputSession> create(OutputSessionId id) {
            OutputSession outputSession = new OutputSession(id, timeProvider);

            return new Entity<OutputSession>() {
                @Override
                public CachingTime getCachingTime() {
                    return CachingTime.of(45);
                }

                @Override
                public OutputSession getValue() {
                    return outputSession;
                }

                @Override
                public void destroy() {
                }
            };
        }
    }

}
