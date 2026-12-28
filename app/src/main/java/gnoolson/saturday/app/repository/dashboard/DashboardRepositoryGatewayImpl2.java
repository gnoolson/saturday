package gnoolson.saturday.app.repository.dashboard;

import gnoolson.saturday.app.repository.dashboard.entity.DashboardEntity;
import gnoolson.saturday.common.model.vo.DashboardId;
import gnoolson.saturday.common.model.vo.DashboardName;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.script.port.outbound.DashboardRepositoryGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Repository
public class DashboardRepositoryGatewayImpl2 implements DashboardRepositoryGateway {

    private final DashboardJPARepository dashboardJPARepository;

    /*
     *
     *
     * */
    @Override
    public List<Dashboard> findDashboardsByScriptHandler(ScriptId id) {
        List<DashboardEntity> dashboards = dashboardJPARepository.findDashboardsByScriptHandler(id.getValue());

        return dashboards.stream().map(dashboard -> new Dashboard(
                        DashboardName.of(dashboard.getName()),
                        DashboardId.of(dashboard.getId())))
                .collect(Collectors.toList());
    }

}
