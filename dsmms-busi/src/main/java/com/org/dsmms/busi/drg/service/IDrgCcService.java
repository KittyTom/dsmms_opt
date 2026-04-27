package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DrgCc;

import java.util.List;
import java.util.Map;

/**
 * CCService接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface IDrgCcService {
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
     * 批量删除CC
     *
     * @param drgCcIds 需要删除的CC主键集合
     * @return 结果
     */
    public int deleteDrgCcByDrgCcIds(String drgCcIds);

    /**
     * 删除CC信息
     *
     * @param drgCcId CC主键
     * @return 结果
     */
    public int deleteDrgCcByDrgCcId(Long drgCcId);

    void insertDrgCcs(List<DrgCc> userList);

    Map<String, Boolean> getCMap();
}
