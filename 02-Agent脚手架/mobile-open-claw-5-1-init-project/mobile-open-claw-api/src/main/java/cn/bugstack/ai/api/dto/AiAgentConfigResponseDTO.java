package cn.bugstack.ai.api.dto;

import lombok.Data;

/**
 * 智能体配置响应对象
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
@Data
public class AiAgentConfigResponseDTO {

    /**
     * 智能体ID
     */
    private String agentId;

    /**
     * 智能体名称
     */
    private String agentName;

    /**
     * 智能体描述
     */
    private String agentDesc;

}
