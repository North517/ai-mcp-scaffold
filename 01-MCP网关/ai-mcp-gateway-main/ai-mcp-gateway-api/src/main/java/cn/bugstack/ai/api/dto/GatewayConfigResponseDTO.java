package cn.bugstack.ai.api.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 网关配置应答对象
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GatewayConfigResponseDTO {

    private Boolean success;

}
