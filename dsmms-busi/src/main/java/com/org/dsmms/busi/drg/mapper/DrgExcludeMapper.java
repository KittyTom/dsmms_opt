package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.DrgExclude;

import java.util.List;

/**
 * 排除诊断Mapper接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface DrgExcludeMapper {
    /**
     * 查询排除诊断
     *
     * @param drgExcludeId 排除诊断主键
     * @return 排除诊断
     */
    public DrgExclude selectDrgExcludeByDrgExcludeId(Long drgExcludeId);

    /**
     * 查询排除诊断列表
     *
     * @param drgExclude 排除诊断
     * @return 排除诊断集合
     */
    public List<DrgExclude> selectDrgExcludeList(DrgExclude drgExclude);

    /**
     * 新增排除诊断
     *
     * @param drgExclude 排除诊断
     * @return 结果
     */
    public int insertDrgExclude(DrgExclude drgExclude);

    /**
     * 修改排除诊断
     *
     * @param drgExclude 排除诊断
     * @return 结果
     */
    public int updateDrgExclude(DrgExclude drgExclude);

    /**
     * 删除排除诊断
     *
     * @param drgExcludeId 排除诊断主键
     * @return 结果
     */
    public int deleteDrgExcludeByDrgExcludeId(Long drgExcludeId);

    /**
     * 批量删除排除诊断
     *
     * @param drgExcludeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrgExcludeByDrgExcludeIds(String[] drgExcludeIds);

    void insertDrgExcludes(List<DrgExclude> userList);
}
