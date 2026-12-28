package gnoolson.saturday.script.application;

import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.script.model.entity.Script;
import gnoolson.saturday.script.port.inbound.GetScriptReferencesUseCase;
import gnoolson.saturday.script.port.outbound.*;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class GetScriptReferencesUseCaseImpl implements GetScriptReferencesUseCase {

    private final ScriptRepositoryGateway scriptRepositoryGateway;
    private final DashboardRepositoryGateway dashboardRepositoryGateway;
    private final ClientRepositoryGateway clientRepositoryGateway;
    private final SubscriptionRepositoryGateway subscriptionRepositoryGateway;
    private final ScheduleRepositoryGateway scheduleRepositoryGateway;

    /*
     *
     *
     * */
    @Override
    public ResultDto execute(ScriptId id) {

        List<Script> list1 = scriptRepositoryGateway.findScriptsByIncludedScript(id);
        List<Script> list2 = scriptRepositoryGateway.findScriptsByErrorEventHandler(id);
        List<DashboardRepositoryGateway.Dashboard> list3 = dashboardRepositoryGateway.findDashboardsByScriptHandler(id);
        List<ClientRepositoryGateway.Client> list4 = clientRepositoryGateway.findClientsByConnectionEventHandler(id);
        List<ClientRepositoryGateway.Client> list5 = clientRepositoryGateway.findClientsByDisconnectionEventHandler(id);
        List<SubscriptionRepositoryGateway.Subscription> list6 = subscriptionRepositoryGateway.findSubscriptionsByScriptHandler(id);
        List<ScheduleRepositoryGateway.Schedule> list7 = scheduleRepositoryGateway.findSchedulesByScriptHandler(id);
        List<Script> list8 = scriptRepositoryGateway.findScriptsByTextInCode(id.getValue().toString());

        return new ResultDto(
                list1.stream().map(s -> new GetScriptReferencesUseCase.ScriptDto(s.getName(), s.getId())).collect(Collectors.toList()),
                list2.stream().map(s -> new GetScriptReferencesUseCase.ScriptDto(s.getName(), s.getId())).collect(Collectors.toList()),
                list3.stream().map(d -> new GetScriptReferencesUseCase.DashboardDto(d.getName(), d.getId())).collect(Collectors.toList()),
                list4.stream().map(c -> new GetScriptReferencesUseCase.ClientDto(c.getName(), c.getId())).collect(Collectors.toList()),
                list5.stream().map(c -> new GetScriptReferencesUseCase.ClientDto(c.getName(), c.getId())).collect(Collectors.toList()),
                list6.stream().map(s -> new GetScriptReferencesUseCase.SubscriptionDto(s.getTopicFilter(), s.getId(), s.getClientId())).collect(Collectors.toList()),
                list7.stream().map(s -> new GetScriptReferencesUseCase.ScheduleDto(s.getName(), s.getId())).collect(Collectors.toList()),
                list8.stream().map(s -> new GetScriptReferencesUseCase.ScriptDto(s.getName(), s.getId())).collect(Collectors.toList())
        );
    }

}
