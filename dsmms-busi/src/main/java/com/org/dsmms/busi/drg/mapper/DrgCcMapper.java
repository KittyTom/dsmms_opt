package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.DrgCc;

import java.util.List;

/**
 * CCMapper接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface DrgCcMapper {
    /**
     * 查询CC
     *
     * @param drgCcId CC主键
     * @return CC
     */
    public DrgCc selectDrgCcByDrgCcId(Long drgCcId);

    /**
     * 查询CC列表
     *
     * @param drgCc CC
     * @return CC集合
     */
    public List<DrgCc> selectDrgCcList(DrgCc drgCc);

    /**
     * 新增CC
     *
     * @param drgCc CC
     * @return 结果
     */
    public int insertDrgCc(DrgCc drgCc);

    /**
     * 修改CC
     *
     * @param drgCc CC
     * @return 结果
     */
    public int updateDrgCc(DrgCc drgCc);

    /**
     * 删除CC
     *
     * @param drgCcId CC主键
     * @return 结果
     */
    public int deleteDrgCcByDrgCcId(Long drgCcId);

    /**
     * 批量删除CC
     *
     * @param drgCcIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrgCcByDrgCcIds(String[] drgCcIds);

    void insertDrgCcs(List<DrgCc> userList);
}
