package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgDrg;
import com.org.dsmms.busi.drg.mapper.DrgDrgMapper;
import com.org.dsmms.busi.drg.service.IDrgDrgService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * DRGService业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgDrgServiceImpl implements IDrgDrgService {
    @Autowired
    private DrgDrgMapper drgDrgMapper;

    /**
     * 查询DRG
     *
     * @param drgDrgId DRG主键
     * @return DRG
     */
    @Override
    public DrgDrg selectDrgDrgByDrgDrgId(Long drgDrgId) {
        return drgDrgMapper.selectDrgDrgByDrgDrgId(drgDrgId);
    }

    /**
     * 查询DRG列表
     *
     * @param drgDrg DRG
     * @return DRG
     */
    @Override
    public List<DrgDrg> selectDrgDrgList(DrgDrg drgDrg) {
        return drgDrgMapper.selectDrgDrgList(drgDrg);
    }

    /**
     * 新增DRG
     *
     * @param drgDrg DRG
     * @return 结果
     */
    @Override
    public int insertDrgDrg(DrgDrg drgDrg) {
        return drgDrgMapper.insertDrgDrg(drgDrg);
    }

    /**
     * 修改DRG
     *
     * @param drgDrg DRG
     * @return 结果
     */
    @Override
    public int updateDrgDrg(DrgDrg drgDrg) {
        return drgDrgMapper.updateDrgDrg(drgDrg);
    }

    /**
     * 批量删除DRG
     *
     * @param drgDrgIds 需要删除的DRG主键
     * @return 结果
     */
    @Override
    public int deleteDrgDrgByDrgDrgIds(String drgDrgIds) {
        return drgDrgMapper.deleteDrgDrgByDrgDrgIds(Convert.toStrArray(drgDrgIds));
    }

    /**
     * 删除DRG信息
     *
     * @param drgDrgId DRG主键
     * @return 结果
     */
    @Override
    public int deleteDrgDrgByDrgDrgId(Long drgDrgId) {
        return drgDrgMapper.deleteDrgDrgByDrgDrgId(drgDrgId);
    }
}
