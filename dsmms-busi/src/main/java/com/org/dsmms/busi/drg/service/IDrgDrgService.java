package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DrgDrg;

import java.util.List;

/**
 * DRGService接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface IDrgDrgService {
    /**
     * 查询DRG
     *
     * @param drgDrgId DRG主键
     * @return DRG
     */
    public DrgDrg selectDrgDrgByDrgDrgId(Long drgDrgId);

    /**
     * 查询DRG列表
     *
     * @param drgDrg DRG
     * @return DRG集合
     */
    public List<DrgDrg> selectDrgDrgList(DrgDrg drgDrg);

    /**
     * 新增DRG
     *
     * @param drgDrg DRG
     * @return 结果
     */
    public int insertDrgDrg(DrgDrg drgDrg);

    /**
     * 修改DRG
     *
     * @param drgDrg DRG
     * @return 结果
     */
    public int updateDrgDrg(DrgDrg drgDrg);

    /**
     * 批量删除DRG
     *
     * @param drgDrgIds 需要删除的DRG主键集合
     * @return 结果
     */
    public int deleteDrgDrgByDrgDrgIds(String drgDrgIds);

    /**
     * 删除DRG信息
     *
     * @param drgDrgId DRG主键
     * @return 结果
     */
    public int deleteDrgDrgByDrgDrgId(Long drgDrgId);
}
