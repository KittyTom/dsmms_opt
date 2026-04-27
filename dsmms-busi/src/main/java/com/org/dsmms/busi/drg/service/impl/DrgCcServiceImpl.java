package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgCc;
import com.org.dsmms.busi.drg.mapper.DrgCcMapper;
import com.org.dsmms.busi.drg.service.IDrgCcService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * CCService业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgCcServiceImpl implements IDrgCcService {
    @Autowired
    private DrgCcMapper drgCcMapper;

    /**
     * 查询CC
     *
     * @param drgCcId CC主键
     * @return CC
     */
    @Override
    public DrgCc selectDrgCcByDrgCcId(Long drgCcId) {
        return drgCcMapper.selectDrgCcByDrgCcId(drgCcId);
    }

    /**
     * 查询CC列表
     *
     * @param drgCc CC
     * @return CC
     */
    @Override
    public List<DrgCc> selectDrgCcList(DrgCc drgCc) {
        return drgCcMapper.selectDrgCcList(drgCc);
    }

    /**
     * 新增CC
     *
     * @param drgCc CC
     * @return 结果
     */
    @Override
    public int insertDrgCc(DrgCc drgCc) {
        return drgCcMapper.insertDrgCc(drgCc);
    }

    /**
     * 修改CC
     *
     * @param drgCc CC
     * @return 结果
     */
    @Override
    public int updateDrgCc(DrgCc drgCc) {
        return drgCcMapper.updateDrgCc(drgCc);
    }

    /**
     * 批量删除CC
     *
     * @param drgCcIds 需要删除的CC主键
     * @return 结果
     */
    @Override
    public int deleteDrgCcByDrgCcIds(String drgCcIds) {
        return drgCcMapper.deleteDrgCcByDrgCcIds(Convert.toStrArray(drgCcIds));
    }

    /**
     * 删除CC信息
     *
     * @param drgCcId CC主键
     * @return 结果
     */
    @Override
    public int deleteDrgCcByDrgCcId(Long drgCcId) {
        return drgCcMapper.deleteDrgCcByDrgCcId(drgCcId);
    }

    @Override
    public void insertDrgCcs(List<DrgCc> userList) {
        drgCcMapper.insertDrgCcs(userList);
    }

    @Override
    public Map<String, Boolean> getCMap() {

        List<DrgCc> drgCcs = drgCcMapper.selectDrgCcList(new DrgCc());
        Map<String, Boolean> CC_map = new ConcurrentHashMap<>();
        for (DrgCc drgCc : drgCcs) {
            CC_map.put(drgCc.getCcOperCode(), true);
        }
        return CC_map;
    }
}
