package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgMcc;
import com.org.dsmms.busi.drg.mapper.DrgMccMapper;
import com.org.dsmms.busi.drg.service.IDrgMccService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * MCCService业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgMccServiceImpl implements IDrgMccService {
    @Autowired
    private DrgMccMapper drgMccMapper;

    /**
     * 查询MCC
     *
     * @param drgMccId MCC主键
     * @return MCC
     */
    @Override
    public DrgMcc selectDrgMccByDrgMccId(Long drgMccId) {
        return drgMccMapper.selectDrgMccByDrgMccId(drgMccId);
    }

    /**
     * 查询MCC列表
     *
     * @param drgMcc MCC
     * @return MCC
     */
    @Override
    public List<DrgMcc> selectDrgMccList(DrgMcc drgMcc) {
        return drgMccMapper.selectDrgMccList(drgMcc);
    }

    /**
     * 新增MCC
     *
     * @param drgMcc MCC
     * @return 结果
     */
    @Override
    public int insertDrgMcc(DrgMcc drgMcc) {
        return drgMccMapper.insertDrgMcc(drgMcc);
    }

    /**
     * 修改MCC
     *
     * @param drgMcc MCC
     * @return 结果
     */
    @Override
    public int updateDrgMcc(DrgMcc drgMcc) {
        return drgMccMapper.updateDrgMcc(drgMcc);
    }

    /**
     * 批量删除MCC
     *
     * @param drgMccIds 需要删除的MCC主键
     * @return 结果
     */
    @Override
    public int deleteDrgMccByDrgMccIds(String drgMccIds) {
        return drgMccMapper.deleteDrgMccByDrgMccIds(Convert.toStrArray(drgMccIds));
    }

    /**
     * 删除MCC信息
     *
     * @param drgMccId MCC主键
     * @return 结果
     */
    @Override
    public int deleteDrgMccByDrgMccId(Long drgMccId) {
        return drgMccMapper.deleteDrgMccByDrgMccId(drgMccId);
    }

    @Override
    public void insertDrgMccs(List<DrgMcc> userList) {
        drgMccMapper.insertDrgMccs(userList);
    }

    @Override
    public Map<String, Boolean> getMccMap() {

        List<DrgMcc> drgMccs = drgMccMapper.selectDrgMccList(new DrgMcc());
        Map<String, Boolean> MCC_map=new ConcurrentHashMap<>();
        for (DrgMcc drgMcc : drgMccs) {
            MCC_map.put(drgMcc.getMccOperCode(), true);
        }
        return MCC_map;
    }
}
