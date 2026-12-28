package gnoolson.saturday.script.port.outbound;

import gnoolson.saturday.common.model.vo.DashboardId;
import gnoolson.saturday.common.model.vo.DashboardName;
import gnoolson.saturday.common.model.vo.ScriptId;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

public interface DashboardRepositoryGateway {

    List<Dashboard> findDashboardsByScriptHandler(ScriptId id);

    /*
     *
     *
     * */
    @Getter
    @RequiredArgsConstructor
    class Dashboard {
        private final DashboardName name;
        private final DashboardId id;
    }

}
