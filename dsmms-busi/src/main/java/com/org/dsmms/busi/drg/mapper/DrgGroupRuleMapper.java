package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.DrgGroupRule;

import java.util.List;

/**
 * DRG分组规则Mapper接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface DrgGroupRuleMapper {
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
     * 删除DRG分组规则
     *
     * @param drgGroupRuleId DRG分组规则主键
     * @return 结果
     */
    public int deleteDrgGroupRuleByDrgGroupRuleId(Long drgGroupRuleId);

    /**
     * 批量删除DRG分组规则
     *
     * @param drgGroupRuleIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrgGroupRuleByDrgGroupRuleIds(String[] drgGroupRuleIds);

    void insertDrgGroupRules(List<DrgGroupRule> userList);
}
