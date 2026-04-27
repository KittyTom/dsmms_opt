package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.DrgAdrgOper;

import java.util.List;

/**
 * ADRG手术Mapper接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface DrgAdrgOperMapper {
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
     * 删除ADRG手术
     *
     * @param drgAdrgOperId ADRG手术主键
     * @return 结果
     */
    public int deleteDrgAdrgOperByDrgAdrgOperId(Long drgAdrgOperId);

    /**
     * 批量删除ADRG手术
     *
     * @param drgAdrgOperIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrgAdrgOperByDrgAdrgOperIds(String[] drgAdrgOperIds);

    void insertDrgAdrgOpers(List<DrgAdrgOper> userList);
}
