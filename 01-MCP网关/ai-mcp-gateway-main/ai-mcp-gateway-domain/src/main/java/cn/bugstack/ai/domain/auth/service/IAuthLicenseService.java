package cn.bugstack.ai.domain.auth.service;

import cn.bugstack.ai.domain.auth.model.entity.LicenseCommandEntity;

/**
 * 权限证书服务接口
 *
 * @author https://north000.top @North517
 * 2026/12/27
 */
public interface IAuthLicenseService {

    boolean checkLicense(LicenseCommandEntity commandEntity);

}
