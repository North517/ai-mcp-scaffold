package cn.bugstack.ai.cases.distributed;

import cn.bugstack.ai.domain.session.model.valobj.SessionSyncEventVO;

import java.util.function.Consumer;

/**
 * 分布式服务接口
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
public interface IDistributedService {

    void handleSessionSyncEvent(SessionSyncEventVO event);

    void subscribeSessionSyncEvent(Consumer<SessionSyncEventVO> consumer);

}
