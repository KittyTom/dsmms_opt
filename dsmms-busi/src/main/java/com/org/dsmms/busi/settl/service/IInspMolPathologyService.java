package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.InspMolPathology;

/**
 * 分子病理检查记录Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IInspMolPathologyService {
    /**
     * 查询分子病理检查记录
     *
     * @param inspMolPathologyId 分子病理检查记录主键
     * @return 分子病理检查记录
     */
    public InspMolPathology selectInspMolPathologyByInspMolPathologyId(Long inspMolPathologyId);

    /**
     * 查询分子病理检查记录列表
     *
     * @param inspMolPathology 分子病理检查记录
     * @return 分子病理检查记录集合
     */
    public List<InspMolPathology> selectInspMolPathologyList(InspMolPathology inspMolPathology);

    /**
     * 新增分子病理检查记录
     *
     * @param inspMolPathology 分子病理检查记录
     * @return 结果
     */
    public int insertInspMolPathology(InspMolPathology inspMolPathology);

    /**
     * 修改分子病理检查记录
     *
     * @param inspMolPathology 分子病理检查记录
     * @return 结果
     */
    public int updateInspMolPathology(InspMolPathology inspMolPathology);

    /**
     * 批量删除分子病理检查记录
     *
     * @param inspMolPathologyIds 需要删除的分子病理检查记录主键集合
     * @return 结果
     */
    public int deleteInspMolPathologyByInspMolPathologyIds(String inspMolPathologyIds);

    /**
     * 删除分子病理检查记录信息
     *
     * @param inspMolPathologyId 分子病理检查记录主键
     * @return 结果
     */
    public int deleteInspMolPathologyByInspMolPathologyId(Long inspMolPathologyId);
}
