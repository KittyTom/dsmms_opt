package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DrgAdrgOper;

import java.util.List;
import java.util.Map;

/**
 * ADRG手术Service接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface IDrgAdrgOperService {
    /**
     * 查询ADRG手术
     *
     * @param drgAdrgOperId ADRG手术主键
     * @return ADRG手术
     */
    public DrgAdrgOper selectDrgAdrgOperByDrgAdrgOperId(Long drgAdrgOperId);

    /**
     * 查询ADRG手术列表
     *
     * @param drgAdrgOper ADRG手术
     * @return ADRG手术集合
     */
    public List<DrgAdrgOper> selectDrgAdrgOperList(DrgAdrgOper drgAdrgOper);

    /**
     * 新增ADRG手术
     *
     * @param drgAdrgOper ADRG手术
     * @return 结果
     */
    public int insertDrgAdrgOper(DrgAdrgOper drgAdrgOper);

    /**
     * 修改ADRG手术
     *
     * @param drgAdrgOper ADRG手术
     * @return 结果
     */
    public int updateDrgAdrgOper(DrgAdrgOper drgAdrgOper);

    /**
     * 批量删除ADRG手术
     *
     * @param drgAdrgOperIds 需要删除的ADRG手术主键集合
     * @return 结果
     */
    public int deleteDrgAdrgOperByDrgAdrgOperIds(String drgAdrgOperIds);

    /**
     * 删除ADRG手术信息
     *
     * @param drgAdrgOperId ADRG手术主键
     * @return 结果
     */
    public int deleteDrgAdrgOperByDrgAdrgOperId(Long drgAdrgOperId);

    void insertDrgAdrgOpers(List<DrgAdrgOper> userList);

    Map<String, List<String[]>> getAdrgSsMap();
}
