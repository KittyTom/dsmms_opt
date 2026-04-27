package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgAdrgDiag;
import com.org.dsmms.busi.drg.domain.DrgAdrgOper;
import com.org.dsmms.busi.drg.mapper.DrgAdrgOperMapper;
import com.org.dsmms.busi.drg.service.IDrgAdrgOperService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * ADRG手术Service业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgAdrgOperServiceImpl implements IDrgAdrgOperService {
    @Autowired
    private DrgAdrgOperMapper drgAdrgOperMapper;

    /**
     * 查询ADRG手术
     *
     * @param drgAdrgOperId ADRG手术主键
     * @return ADRG手术
     */
    @Override
    public DrgAdrgOper selectDrgAdrgOperByDrgAdrgOperId(Long drgAdrgOperId) {
        return drgAdrgOperMapper.selectDrgAdrgOperByDrgAdrgOperId(drgAdrgOperId);
    }

    /**
     * 查询ADRG手术列表
     *
     * @param drgAdrgOper ADRG手术
     * @return ADRG手术
     */
    @Override
    public List<DrgAdrgOper> selectDrgAdrgOperList(DrgAdrgOper drgAdrgOper) {
        return drgAdrgOperMapper.selectDrgAdrgOperList(drgAdrgOper);
    }

    /**
     * 新增ADRG手术
     *
     * @param drgAdrgOper ADRG手术
     * @return 结果
     */
    @Override
    public int insertDrgAdrgOper(DrgAdrgOper drgAdrgOper) {
        return drgAdrgOperMapper.insertDrgAdrgOper(drgAdrgOper);
    }

    /**
     * 修改ADRG手术
     *
     * @param drgAdrgOper ADRG手术
     * @return 结果
     */
    @Override
    public int updateDrgAdrgOper(DrgAdrgOper drgAdrgOper) {
        return drgAdrgOperMapper.updateDrgAdrgOper(drgAdrgOper);
    }

    /**
     * 批量删除ADRG手术
     *
     * @param drgAdrgOperIds 需要删除的ADRG手术主键
     * @return 结果
     */
    @Override
    public int deleteDrgAdrgOperByDrgAdrgOperIds(String drgAdrgOperIds) {
        return drgAdrgOperMapper.deleteDrgAdrgOperByDrgAdrgOperIds(Convert.toStrArray(drgAdrgOperIds));
    }

    /**
     * 删除ADRG手术信息
     *
     * @param drgAdrgOperId ADRG手术主键
     * @return 结果
     */
    @Override
    public int deleteDrgAdrgOperByDrgAdrgOperId(Long drgAdrgOperId) {
        return drgAdrgOperMapper.deleteDrgAdrgOperByDrgAdrgOperId(drgAdrgOperId);
    }

    @Override
    public void insertDrgAdrgOpers(List<DrgAdrgOper> userList) {
        drgAdrgOperMapper.insertDrgAdrgOpers(userList);
    }

    @Override
    public Map<String, List<String[]>> getAdrgSsMap() {
        List<DrgAdrgOper> drgAdrgOpers = drgAdrgOperMapper.selectDrgAdrgOperList(new DrgAdrgOper());
        Map<String, List<String[]>> ADRG_SS_map = new ConcurrentHashMap<>();
        for (DrgAdrgOper drgAdrgOper : drgAdrgOpers) {
            if (!ADRG_SS_map.containsKey(drgAdrgOper.getMdcCode())) {
                List<String[]> map = new CopyOnWriteArrayList<>();
                String[] strings = new String[2];
                strings[0] = drgAdrgOper.getAdrgClassify();
                strings[1] = drgAdrgOper.getAdrgOpercode();
                map.add(strings);
                ADRG_SS_map.put(drgAdrgOper.getMdcCode(), map);
            } else {
                List<String[]> map = ADRG_SS_map.get(drgAdrgOper.getMdcCode());
                String[] strings = new String[2];
                strings[0] = drgAdrgOper.getAdrgClassify();
                strings[1] = drgAdrgOper.getAdrgOpercode();
                map.add(strings);
                ADRG_SS_map.put(drgAdrgOper.getMdcCode(), map);
            }
        }
        return ADRG_SS_map;
    }
}
