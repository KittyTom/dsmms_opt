package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgExclude;
import com.org.dsmms.busi.drg.mapper.DrgExcludeMapper;
import com.org.dsmms.busi.drg.service.IDrgExcludeService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * 排除诊断Service业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgExcludeServiceImpl implements IDrgExcludeService {
    @Autowired
    private DrgExcludeMapper drgExcludeMapper;

    /**
     * 查询排除诊断
     *
     * @param drgExcludeId 排除诊断主键
     * @return 排除诊断
     */
    @Override
    public DrgExclude selectDrgExcludeByDrgExcludeId(Long drgExcludeId) {
        return drgExcludeMapper.selectDrgExcludeByDrgExcludeId(drgExcludeId);
    }

    /**
     * 查询排除诊断列表
     *
     * @param drgExclude 排除诊断
     * @return 排除诊断
     */
    @Override
    public List<DrgExclude> selectDrgExcludeList(DrgExclude drgExclude) {
        return drgExcludeMapper.selectDrgExcludeList(drgExclude);
    }

    /**
     * 新增排除诊断
     *
     * @param drgExclude 排除诊断
     * @return 结果
     */
    @Override
    public int insertDrgExclude(DrgExclude drgExclude) {
        return drgExcludeMapper.insertDrgExclude(drgExclude);
    }

    /**
     * 修改排除诊断
     *
     * @param drgExclude 排除诊断
     * @return 结果
     */
    @Override
    public int updateDrgExclude(DrgExclude drgExclude) {
        return drgExcludeMapper.updateDrgExclude(drgExclude);
    }

    /**
     * 批量删除排除诊断
     *
     * @param drgExcludeIds 需要删除的排除诊断主键
     * @return 结果
     */
    @Override
    public int deleteDrgExcludeByDrgExcludeIds(String drgExcludeIds) {
        return drgExcludeMapper.deleteDrgExcludeByDrgExcludeIds(Convert.toStrArray(drgExcludeIds));
    }

    /**
     * 删除排除诊断信息
     *
     * @param drgExcludeId 排除诊断主键
     * @return 结果
     */
    @Override
    public int deleteDrgExcludeByDrgExcludeId(Long drgExcludeId) {
        return drgExcludeMapper.deleteDrgExcludeByDrgExcludeId(drgExcludeId);
    }

    @Override
    public void insertDrgExcludes(List<DrgExclude> userList) {
        drgExcludeMapper.insertDrgExcludes(userList);
    }

    @Override
    public Map<String, String> getPczzMap() {

        List<DrgExclude> drgExcludes = drgExcludeMapper.selectDrgExcludeList(new DrgExclude());
        Map<String, String> PCZZ_map = new ConcurrentHashMap<>();
        for (DrgExclude drgExclude : drgExcludes) {
            PCZZ_map.put(drgExclude.getExcludeOperCode(), drgExclude.getExcludeExcludeTableId());
        }
        return PCZZ_map;
    }
}
