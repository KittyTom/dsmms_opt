package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DrgAdrg;

import java.util.List;

/**
 * ADRGService接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface IDrgAdrgService {
    /**
     * 查询ADRG
     *
     * @param drgAdrgId ADRG主键
     * @return ADRG
     */
    public DrgAdrg selectDrgAdrgByDrgAdrgId(Long drgAdrgId);

    /**
     * 查询ADRG列表
     *
     * @param drgAdrg ADRG
     * @return ADRG集合
     */
    public List<DrgAdrg> selectDrgAdrgList(DrgAdrg drgAdrg);

    /**
     * 新增ADRG
     *
     * @param drgAdrg ADRG
     * @return 结果
     */
    public int insertDrgAdrg(DrgAdrg drgAdrg);

    /**
     * 修改ADRG
     *
     * @param drgAdrg ADRG
     * @return 结果
     */
    public int updateDrgAdrg(DrgAdrg drgAdrg);

    /**
     * 批量删除ADRG
     *
     * @param drgAdrgIds 需要删除的ADRG主键集合
     * @return 结果
     */
    public int deleteDrgAdrgByDrgAdrgIds(String drgAdrgIds);

    /**
     * 删除ADRG信息
     *
     * @param drgAdrgId ADRG主键
     * @return 结果
     */
    public int deleteDrgAdrgByDrgAdrgId(Long drgAdrgId);
}
