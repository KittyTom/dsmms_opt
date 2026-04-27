package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DrgGroupRule;

import java.util.List;
import java.util.Map;

/**
 * DRG分组规则Service接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface IDrgGroupRuleService {
    /**
     * 查询DRG分组规则
     *
     * @param drgGroupRuleId DRG分组规则主键
     * @return DRG分组规则
     */
    public DrgGroupRule selectDrgGroupRuleByDrgGroupRuleId(Long drgGroupRuleId);

    /**
     * 查询DRG分组规则列表
     *
     * @param drgGroupRule DRG分组规则
     * @return DRG分组规则集合
     */
    public List<DrgGroupRule> selectDrgGroupRuleList(DrgGroupRule drgGroupRule);

    /**
     * 新增DRG分组规则
     *
     * @param drgGroupRule DRG分组规则
     * @return 结果
     */
    public int insertDrgGroupRule(DrgGroupRule drgGroupRule);

    /**
     * 修改DRG分组规则
     *
     * @param drgGroupRule DRG分组规则
     * @return 结果
     */
    public int updateDrgGroupRule(DrgGroupRule drgGroupRule);

    /**
     * 批量删除DRG分组规则
     *
     * @param drgGroupRuleIds 需要删除的DRG分组规则主键集合
     * @return 结果
     */
    public int deleteDrgGroupRuleByDrgGroupRuleIds(String drgGroupRuleIds);

    /**
     * 删除DRG分组规则信息
     *
     * @param drgGroupRuleId DRG分组规则主键
     * @return 结果
     */
    public int deleteDrgGroupRuleByDrgGroupRuleId(Long drgGroupRuleId);

    void insertDrgGroupRules(List<DrgGroupRule> userList);

    Map<String, List<String[]>> getDrgGzXqMap();

    Map<String, List<String[]>> getDRG_GZ_map();

    /**
     * 根据mdcCode分类获取分组规则
     * @return
     */
    public Map<String,List<DrgGroupRule>> getClassifyDrgRule();
}
