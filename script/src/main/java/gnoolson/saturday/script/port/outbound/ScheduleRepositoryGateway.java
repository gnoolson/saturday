package gnoolson.saturday.script.port.outbound;

import gnoolson.saturday.common.model.vo.ScheduleId;
import gnoolson.saturday.common.model.vo.ScheduleName;
import gnoolson.saturday.common.model.vo.ScriptId;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.util.List;

public interface ScheduleRepositoryGateway {

    List<Schedule> findSchedulesByScriptHandler(ScriptId id);

    /*
     *
     *
     * */
    @Getter
    @RequiredArgsConstructor
    class Schedule {
        private final ScheduleName name;
        private final ScheduleId id;
    }

}
