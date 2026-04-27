package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgGroupRule;
import com.org.dsmms.busi.drg.mapper.DrgGroupRuleMapper;
import com.org.dsmms.busi.drg.service.IDrgGroupRuleService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * DRG分组规则Service业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgGroupRuleServiceImpl implements IDrgGroupRuleService {
    @Autowired
    private DrgGroupRuleMapper drgGroupRuleMapper;

    /**
     * 查询DRG分组规则
     *
     * @param drgGroupRuleId DRG分组规则主键
     * @return DRG分组规则
     */
    @Override
    public DrgGroupRule selectDrgGroupRuleByDrgGroupRuleId(Long drgGroupRuleId) {
        return drgGroupRuleMapper.selectDrgGroupRuleByDrgGroupRuleId(drgGroupRuleId);
    }

    /**
     * 查询DRG分组规则列表
     *
     * @param drgGroupRule DRG分组规则
     * @return DRG分组规则
     */
    @Override
    public List<DrgGroupRule> selectDrgGroupRuleList(DrgGroupRule drgGroupRule) {
        return drgGroupRuleMapper.selectDrgGroupRuleList(drgGroupRule);
    }

    /**
     * 新增DRG分组规则
     *
     * @param drgGroupRule DRG分组规则
     * @return 结果
     */
    @Override
    public int insertDrgGroupRule(DrgGroupRule drgGroupRule) {
        return drgGroupRuleMapper.insertDrgGroupRule(drgGroupRule);
    }

    /**
     * 修改DRG分组规则
     *
     * @param drgGroupRule DRG分组规则
     * @return 结果
     */
    @Override
    public int updateDrgGroupRule(DrgGroupRule drgGroupRule) {
        return drgGroupRuleMapper.updateDrgGroupRule(drgGroupRule);
    }

    /**
     * 批量删除DRG分组规则
     *
     * @param drgGroupRuleIds 需要删除的DRG分组规则主键
     * @return 结果
     */
    @Override
    public int deleteDrgGroupRuleByDrgGroupRuleIds(String drgGroupRuleIds) {
        return drgGroupRuleMapper.deleteDrgGroupRuleByDrgGroupRuleIds(Convert.toStrArray(drgGroupRuleIds));
    }

    /**
     * 删除DRG分组规则信息
     *
     * @param drgGroupRuleId DRG分组规则主键
     * @return 结果
     */
    @Override
    public int deleteDrgGroupRuleByDrgGroupRuleId(Long drgGroupRuleId) {
        return drgGroupRuleMapper.deleteDrgGroupRuleByDrgGroupRuleId(drgGroupRuleId);
    }

    @Override
    public void insertDrgGroupRules(List<DrgGroupRule> userList) {
        drgGroupRuleMapper.insertDrgGroupRules(userList);
    }

    @Override
    public Map<String, List<String[]>> getDrgGzXqMap() {
        List<DrgGroupRule> drgGroupRules = drgGroupRuleMapper.selectDrgGroupRuleList(new DrgGroupRule());
        Map<String, List<String[]>> DRG_GZ_xq_map = new ConcurrentHashMap<>();
        for (DrgGroupRule drgGroupRule : drgGroupRules) {
            String mdcCode = drgGroupRule.getMdcCode();
            List<String[]> mdca = new CopyOnWriteArrayList<>();
            if ("MDCA".equals(mdcCode)) {
                String[] strings = new String[6];
                strings[0] = drgGroupRule.getAdrgCode();
                strings[1] = drgGroupRule.getDrgCode();
                strings[2] = drgGroupRule.getMdcRule();
                strings[3] = drgGroupRule.getAdrgRule();
                strings[4] = drgGroupRule.getDrgRule();
                strings[5] = drgGroupRule.getOpFlag();
                mdca.add(strings);
                DRG_GZ_xq_map.put("Value", mdca);
            }
        }
        return DRG_GZ_xq_map;
    }

    @Override
    public Map<String, List<String[]>> getDRG_GZ_map() {
        List<DrgGroupRule> drgGroupRules = drgGroupRuleMapper.selectDrgGroupRuleList(new DrgGroupRule());
        Map<String, List<String[]>> DRG_GZ_map = new ConcurrentHashMap<>();
        for (DrgGroupRule drgGroupRule : drgGroupRules) {
            String mdcCode = drgGroupRule.getMdcCode();
            if ("MDCA".equals(mdcCode)) {
            } else {
                if (!DRG_GZ_map.containsKey(drgGroupRule.getMdcCode())) {
                    List<String[]> map = new CopyOnWriteArrayList<>();
                    String[] strings = new String[6];
                    strings[0] = drgGroupRule.getAdrgCode();
                    strings[1] = drgGroupRule.getDrgCode();
                    strings[2] = drgGroupRule.getMdcRule();
                    strings[3] = drgGroupRule.getAdrgRule();
                    strings[4] = drgGroupRule.getDrgRule();
                    strings[5] = drgGroupRule.getOpFlag();
                    map.add(strings);
                    DRG_GZ_map.put(drgGroupRule.getMdcCode(), map);
                } else {
                    List<String[]> map = DRG_GZ_map.get(drgGroupRule.getMdcCode());
                    String[] strings = new String[6];
                    strings[0] = drgGroupRule.getAdrgCode();
                    strings[1] = drgGroupRule.getDrgCode();
                    strings[2] = drgGroupRule.getMdcRule();
                    strings[3] = drgGroupRule.getAdrgRule();
                    strings[4] = drgGroupRule.getDrgRule();
                    strings[5] = drgGroupRule.getOpFlag();
                    map.add(strings);
                }
            }
        }
        return DRG_GZ_map;
    }

    @Override
    public Map<String,List<DrgGroupRule>> getClassifyDrgRule(){
        List<DrgGroupRule> drgGroupRules = drgGroupRuleMapper.selectDrgGroupRuleList(new DrgGroupRule());
        Map<String,List<DrgGroupRule>> result =new HashMap<>();
        for (DrgGroupRule drgGroupRule : drgGroupRules) {
            String mdcCode = drgGroupRule.getMdcCode();
            List<DrgGroupRule> temp = result.get(mdcCode);
            if(temp == null){
                temp = new ArrayList<>();
                result.put(mdcCode,temp);
            }
            temp.add(drgGroupRule);
        }
        return result;
    }
}
