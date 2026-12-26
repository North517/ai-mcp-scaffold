package cn.bugstack.ai.cases.mcp;

import cn.bugstack.ai.domain.session.model.entity.HandleMessageCommandEntity;
import org.springframework.http.ResponseEntity;

/**
 * MCP 消息服务接口
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
public interface IMcpMessageService<T> {

    ResponseEntity<T> handleMessage(HandleMessageCommandEntity commandEntity) throws Exception;

}
