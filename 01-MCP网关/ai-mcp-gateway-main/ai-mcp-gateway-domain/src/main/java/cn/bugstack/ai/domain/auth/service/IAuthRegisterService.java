package cn.bugstack.ai.domain.auth.service;

import cn.bugstack.ai.domain.auth.model.entity.RegisterCommandEntity;

/**
 * 认证服务注册接口
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
public interface IAuthRegisterService {

    /**
     * 注册
     */
    void register(RegisterCommandEntity commandEntity);

    /**
     * 删除
     */
    void deleteGatewayAuth(String gatewayId);

}
