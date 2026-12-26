package cn.bugstack.ai.domain.auth.service;

import cn.bugstack.ai.domain.auth.model.entity.RateLimitCommandEntity;

/**
 * 调用限制服务接口
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
public interface IAuthRateLimitService {

    /**
     * 限流操作
     * true - 限流
     * false - 未限流
     */
    boolean rateLimit(RateLimitCommandEntity commandEntity);

}
