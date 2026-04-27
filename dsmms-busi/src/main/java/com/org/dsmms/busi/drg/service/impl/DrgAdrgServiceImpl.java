package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.drg.domain.DrgAdrg;
import com.org.dsmms.busi.drg.mapper.DrgAdrgMapper;
import com.org.dsmms.busi.drg.service.IDrgAdrgService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * ADRGService业务层处理
 *
 * @author Captain
 * @date 2022-12-11
 */
@Service
public class DrgAdrgServiceImpl implements IDrgAdrgService {
    @Autowired
    private DrgAdrgMapper drgAdrgMapper;

    /**
     * 查询ADRG
     *
     * @param drgAdrgId ADRG主键
     * @return ADRG
     */
    @Override
    public DrgAdrg selectDrgAdrgByDrgAdrgId(Long drgAdrgId) {
        return drgAdrgMapper.selectDrgAdrgByDrgAdrgId(drgAdrgId);
    }

    /**
     * 查询ADRG列表
     *
     * @param drgAdrg ADRG
     * @return ADRG
     */
    @Override
    public List<DrgAdrg> selectDrgAdrgList(DrgAdrg drgAdrg) {
        return drgAdrgMapper.selectDrgAdrgList(drgAdrg);
    }

    /**
     * 新增ADRG
     *
     * @param drgAdrg ADRG
     * @return 结果
     */
    @Override
    public int insertDrgAdrg(DrgAdrg drgAdrg) {
        return drgAdrgMapper.insertDrgAdrg(drgAdrg);
    }

    /**
     * 修改ADRG
     *
     * @param drgAdrg ADRG
     * @return 结果
     */
    @Override
    public int updateDrgAdrg(DrgAdrg drgAdrg) {
        return drgAdrgMapper.updateDrgAdrg(drgAdrg);
    }

    /**
     * 批量删除ADRG
     *
     * @param drgAdrgIds 需要删除的ADRG主键
     * @return 结果
     */
    @Override
    public int deleteDrgAdrgByDrgAdrgIds(String drgAdrgIds) {
        return drgAdrgMapper.deleteDrgAdrgByDrgAdrgIds(Convert.toStrArray(drgAdrgIds));
    }

    /**
     * 删除ADRG信息
     *
     * @param drgAdrgId ADRG主键
     * @return 结果
     */
    @Override
    public int deleteDrgAdrgByDrgAdrgId(Long drgAdrgId) {
        return drgAdrgMapper.deleteDrgAdrgByDrgAdrgId(drgAdrgId);
    }
}
