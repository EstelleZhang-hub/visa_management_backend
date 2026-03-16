package com.visa.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.visa.dto.ApplicationQueryDTO;
import com.visa.dto.ApplicationUpdateDTO;
import com.visa.vo.ApplicationVO;

import java.util.List;

/**
 * 签证申请服务接口
 * 
 * @author System
 * @since 2026-03-16
 */
public interface VisaApplicationService {

    /**
     * 创建申请
     * 
     * @param userId 用户ID
     * @return 申请编号
     */
    String createApplication(Long userId);

    /**
     * 更新申请（保存草稿）
     * 
     * @param updateDTO 更新信息
     * @param userId 用户ID
     */
    void updateApplication(ApplicationUpdateDTO updateDTO, Long userId);

    /**
     * 提交申请
     * 
     * @param applicationId 申请ID
     * @param userId 用户ID
     */
    void submitApplication(Long applicationId, Long userId);

    /**
     * 查询我的申请列表
     * 
     * @param userId 用户ID
     * @return 申请列表
     */
    List<ApplicationVO> getMyApplications(Long userId);

    /**
     * 根据申请编号查询申请
     * 
     * @param applicationNo 申请编号
     * @param userId 用户ID
     * @return 申请信息
     */
    ApplicationVO getApplicationByNo(String applicationNo, Long userId);

    /**
     * 查询申请详情
     * 
     * @param applicationId 申请ID
     * @param userId 用户ID
     * @return 申请信息
     */
    ApplicationVO getApplicationDetail(Long applicationId, Long userId);

    /**
     * 分页查询申请列表（审核员）
     * 
     * @param queryDTO 查询条件
     * @return 分页结果
     */
    Page<ApplicationVO> getApplicationPage(ApplicationQueryDTO queryDTO);

    /**
     * 查询申请详情（审核员）
     * 
     * @param applicationId 申请ID
     * @return 申请信息
     */
    ApplicationVO getApplicationDetailForReviewer(Long applicationId);
}
