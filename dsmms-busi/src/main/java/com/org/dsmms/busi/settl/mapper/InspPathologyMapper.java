package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.InspPathology;

/**
 * 病理检查记录Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface InspPathologyMapper {
    /**
     * 查询病理检查记录
     *
     * @param inspPathologyId 病理检查记录主键
     * @return 病理检查记录
     */
    public InspPathology selectInspPathologyByInspPathologyId(Long inspPathologyId);

    /**
     * 查询病理检查记录列表
     *
     * @param inspPathology 病理检查记录
     * @return 病理检查记录集合
     */
    public List<InspPathology> selectInspPathologyList(InspPathology inspPathology);

    /**
     * 新增病理检查记录
     *
     * @param inspPathology 病理检查记录
     * @return 结果
     */
    public int insertInspPathology(InspPathology inspPathology);

    /**
     * 修改病理检查记录
     *
     * @param inspPathology 病理检查记录
     * @return 结果
     */
    public int updateInspPathology(InspPathology inspPathology);

    /**
     * 删除病理检查记录
     *
     * @param inspPathologyId 病理检查记录主键
     * @return 结果
     */
    public int deleteInspPathologyByInspPathologyId(Long inspPathologyId);

    /**
     * 批量删除病理检查记录
     *
     * @param inspPathologyIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInspPathologyByInspPathologyIds(String[] inspPathologyIds);
}
