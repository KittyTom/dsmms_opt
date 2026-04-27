package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.InspMolPathology;

/**
 * 分子病理检查记录Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface InspMolPathologyMapper {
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
     * 删除分子病理检查记录
     *
     * @param inspMolPathologyId 分子病理检查记录主键
     * @return 结果
     */
    public int deleteInspMolPathologyByInspMolPathologyId(Long inspMolPathologyId);

    /**
     * 批量删除分子病理检查记录
     *
     * @param inspMolPathologyIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInspMolPathologyByInspMolPathologyIds(String[] inspMolPathologyIds);
}
