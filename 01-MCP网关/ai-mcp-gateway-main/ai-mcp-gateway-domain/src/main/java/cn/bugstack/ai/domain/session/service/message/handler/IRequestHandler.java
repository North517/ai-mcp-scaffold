package cn.bugstack.ai.domain.session.service.message.handler;

import cn.bugstack.ai.domain.session.model.valobj.McpSchemaVO;

/**
 * 处理请求接口
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
public interface IRequestHandler {

    McpSchemaVO.JSONRPCResponse handle(String gatewayId, McpSchemaVO.JSONRPCRequest message);

}
