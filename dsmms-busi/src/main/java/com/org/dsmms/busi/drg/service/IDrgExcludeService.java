package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DrgExclude;

import java.util.List;
import java.util.Map;

/**
 * 排除诊断Service接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface IDrgExcludeService {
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
     * 批量删除排除诊断
     *
     * @param drgExcludeIds 需要删除的排除诊断主键集合
     * @return 结果
     */
    public int deleteDrgExcludeByDrgExcludeIds(String drgExcludeIds);

    /**
     * 删除排除诊断信息
     *
     * @param drgExcludeId 排除诊断主键
     * @return 结果
     */
    public int deleteDrgExcludeByDrgExcludeId(Long drgExcludeId);

    void insertDrgExcludes(List<DrgExclude> userList);

    Map<String, String> getPczzMap();
}
