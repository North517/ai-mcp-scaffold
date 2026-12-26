package cn.bugstack.ai.domain.session.model.valobj.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 会话传输协议类型
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
@Getter
@AllArgsConstructor
public enum SessionTransportTypeEnumVO {

    SSE("sse", "SSE 传输协议"),
    STREAMABLE("streamable", "Streamable HTTP 传输协议"),

    ;

    private final String code;
    private final String info;

}
