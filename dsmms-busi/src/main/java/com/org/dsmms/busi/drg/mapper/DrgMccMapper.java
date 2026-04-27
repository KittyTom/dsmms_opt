package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.DrgMcc;

import java.util.List;

/**
 * MCCMapper接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface DrgMccMapper {
    /**
     * 查询MCC
     *
     * @param drgMccId MCC主键
     * @return MCC
     */
    public DrgMcc selectDrgMccByDrgMccId(Long drgMccId);

    /**
     * 查询MCC列表
     *
     * @param drgMcc MCC
     * @return MCC集合
     */
    public List<DrgMcc> selectDrgMccList(DrgMcc drgMcc);

    /**
     * 新增MCC
     *
     * @param drgMcc MCC
     * @return 结果
     */
    public int insertDrgMcc(DrgMcc drgMcc);

    /**
     * 修改MCC
     *
     * @param drgMcc MCC
     * @return 结果
     */
    public int updateDrgMcc(DrgMcc drgMcc);

    /**
     * 删除MCC
     *
     * @param drgMccId MCC主键
     * @return 结果
     */
    public int deleteDrgMccByDrgMccId(Long drgMccId);

    /**
     * 批量删除MCC
     *
     * @param drgMccIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrgMccByDrgMccIds(String[] drgMccIds);

    void insertDrgMccs(List<DrgMcc> userList);
}
