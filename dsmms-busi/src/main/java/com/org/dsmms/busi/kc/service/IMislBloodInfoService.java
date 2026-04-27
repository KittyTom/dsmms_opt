package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.MislBloodInfo;

import java.util.List;

/**
 * 血液信息Service接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface IMislBloodInfoService {
    /**
     * 查询血液信息
     *
     * @param mislBloodId 血液信息主键
     * @return 血液信息
     */
    public MislBloodInfo selectMislBloodInfoByMislBloodId(Long mislBloodId);

    /**
     * 查询血液信息列表
     *
     * @param mislBloodInfo 血液信息
     * @return 血液信息集合
     */
    public List<MislBloodInfo> selectMislBloodInfoList(MislBloodInfo mislBloodInfo);

    /**
     * 新增血液信息
     *
     * @param mislBloodInfo 血液信息
     * @return 结果
     */
    public int insertMislBloodInfo(MislBloodInfo mislBloodInfo);

    /**
     * 修改血液信息
     *
     * @param mislBloodInfo 血液信息
     * @return 结果
     */
    public int updateMislBloodInfo(MislBloodInfo mislBloodInfo);

    /**
     * 批量删除血液信息
     *
     * @param mislBloodIds 需要删除的血液信息主键集合
     * @return 结果
     */
    public int deleteMislBloodInfoByMislBloodIds(String mislBloodIds);

    /**
     * 删除血液信息信息
     *
     * @param mislBloodId 血液信息主键
     * @return 结果
     */
    public int deleteMislBloodInfoByMislBloodId(Long mislBloodId);
}
