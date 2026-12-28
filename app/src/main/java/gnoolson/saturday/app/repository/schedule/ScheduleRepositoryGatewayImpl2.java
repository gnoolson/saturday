package gnoolson.saturday.app.repository.schedule;

import gnoolson.saturday.app.repository.schedule.entity.ScheduleEntity;
import gnoolson.saturday.common.model.vo.ScheduleId;
import gnoolson.saturday.common.model.vo.ScheduleName;
import gnoolson.saturday.common.model.vo.ScriptId;
import gnoolson.saturday.script.port.outbound.ScheduleRepositoryGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Repository
public class ScheduleRepositoryGatewayImpl2 implements ScheduleRepositoryGateway {

    private final ScheduleJPARepository scheduleJPARepository;

    /*
     *
     *
     * */
    @Override
    public List<Schedule> findSchedulesByScriptHandler(ScriptId id) {
        List<ScheduleEntity> schedules = scheduleJPARepository.findSchedulesByScriptHandler(id.getValue());

        return schedules.stream().map(schedule -> new Schedule(
                        ScheduleName.of(schedule.getName()),
                        ScheduleId.of(schedule.getId())))
                .collect(Collectors.toList());
    }

}
