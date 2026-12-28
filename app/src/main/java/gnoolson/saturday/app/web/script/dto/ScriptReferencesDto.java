package gnoolson.saturday.app.web.script.dto;

import gnoolson.saturday.script.port.inbound.GetScriptReferencesUseCase;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Getter
@RequiredArgsConstructor
public class ScriptReferencesDto {

    private final List<ScriptDto> parentScripts;
    private final List<ScriptDto> errorHandlers;
    private final List<DashboardDto> dashboards;
    private final List<ClientDto> clientConnections;
    private final List<ClientDto> clientDisconnections;
    private final List<SubscriptionDto> subscriptions;
    private final List<ScheduleDto> schedules;
    private final List<ScriptDto> scriptCodes;

    /*
     *
     *
     * */
    public static ScriptReferencesDto of(GetScriptReferencesUseCase.ResultDto result) {
        return new ScriptReferencesDto(
                result.getParentScripts().stream().map(script -> new ScriptDto(script.getName().getValue(), script.getId().getValue())).collect(Collectors.toList()),
                result.getErrorHandlers().stream().map(script -> new ScriptDto(script.getName().getValue(), script.getId().getValue())).collect(Collectors.toList()),
                result.getDashboards().stream().map(dashboard -> new DashboardDto(dashboard.getName().getValue(), dashboard.getId().getValue())).collect(Collectors.toList()),
                result.getClientConnections().stream().map(client -> new ClientDto(client.getName().getValue(), client.getId().getValue())).collect(Collectors.toList()),
                result.getClientDisconnections().stream().map(client -> new ClientDto(client.getName().getValue(), client.getId().getValue())).collect(Collectors.toList()),
                result.getSubscriptions().stream().map(subscription -> new SubscriptionDto(subscription.getTopicFilter().getValue(), subscription.getId().getValue(), subscription.getClientId().getValue())).collect(Collectors.toList()),
                result.getSchedules().stream().map(schedule -> new ScheduleDto(schedule.getName().getValue(), schedule.getId().getValue())).collect(Collectors.toList()),
                result.getScriptCodes().stream().map(script -> new ScriptDto(script.getName().getValue(), script.getId().getValue())).collect(Collectors.toList())
        );
    }

    /*
     *
     *
     * */
    @Getter
    @RequiredArgsConstructor
    public static class ScriptDto {
        private final String name;
        private final UUID id;
    }

    @Getter
    @RequiredArgsConstructor
    public static class DashboardDto {
        private final String name;
        private final UUID id;
    }

    @Getter
    @RequiredArgsConstructor
    public static class ClientDto {
        private final String name;
        private final UUID id;
    }

    @Getter
    @RequiredArgsConstructor
    public static class ScheduleDto {
        private final String name;
        private final UUID id;
    }

    @Getter
    @RequiredArgsConstructor
    public static class SubscriptionDto {
        private final String topicFilter;
        private final UUID id;
        private final UUID clientId;
    }

}
