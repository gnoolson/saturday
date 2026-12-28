package gnoolson.saturday.script.port.inbound;

import gnoolson.saturday.common.model.vo.*;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

public interface GetScriptReferencesUseCase {

    ResultDto execute(ScriptId id);

    /*
     *
     *
     * */
    @Getter
    @RequiredArgsConstructor
    class ResultDto {
        private final List<ScriptDto> parentScripts;
        private final List<ScriptDto> errorHandlers;
        private final List<DashboardDto> dashboards;
        private final List<ClientDto> clientConnections;
        private final List<ClientDto> clientDisconnections;
        private final List<SubscriptionDto> subscriptions;
        private final List<ScheduleDto> schedules;
        private final List<ScriptDto> scriptCodes;
    }

    @Getter
    @RequiredArgsConstructor
    class ScriptDto {
        private final ScriptName name;
        private final ScriptId id;
    }

    @Getter
    @RequiredArgsConstructor
    class DashboardDto {
        private final DashboardName name;
        private final DashboardId id;
    }

    @Getter
    @RequiredArgsConstructor
    class ClientDto {
        private final ClientName name;
        private final ClientId id;
    }

    @Getter
    @RequiredArgsConstructor
    class ScheduleDto {
        private final ScheduleName name;
        private final ScheduleId id;
    }

    @Getter
    @RequiredArgsConstructor
    class SubscriptionDto {
        private final TopicFilter topicFilter;
        private final SubscriptionId id;
        private final ClientId clientId;
    }

}
