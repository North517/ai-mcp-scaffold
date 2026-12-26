package cn.bugstack.ai.cases.admin;

import cn.bugstack.ai.domain.auth.model.entity.RegisterCommandEntity;

/**
 * 运营；认证配置管理
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
public interface IAdminAuthService {

    void saveGatewayAuth(RegisterCommandEntity commandEntity);

    void deleteGatewayAuth(String gatewayId);

}
