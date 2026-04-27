package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DrgAdrgDiag;

import java.util.List;
import java.util.Map;

/**
 * ADRG诊断Service接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface IDrgAdrgDiagService {
    /**
     * 查询ADRG诊断
     *
     * @param drgAdrgDiagId ADRG诊断主键
     * @return ADRG诊断
     */
    public DrgAdrgDiag selectDrgAdrgDiagByDrgAdrgDiagId(Long drgAdrgDiagId);

    /**
     * 查询ADRG诊断列表
     *
     * @param drgAdrgDiag ADRG诊断
     * @return ADRG诊断集合
     */
    public List<DrgAdrgDiag> selectDrgAdrgDiagList(DrgAdrgDiag drgAdrgDiag);

    /**
     * 新增ADRG诊断
     *
     * @param drgAdrgDiag ADRG诊断
     * @return 结果
     */
    public int insertDrgAdrgDiag(DrgAdrgDiag drgAdrgDiag);

    /**
     * 修改ADRG诊断
     *
     * @param drgAdrgDiag ADRG诊断
     * @return 结果
     */
    public int updateDrgAdrgDiag(DrgAdrgDiag drgAdrgDiag);

    /**
     * 批量删除ADRG诊断
     *
     * @param drgAdrgDiagIds 需要删除的ADRG诊断主键集合
     * @return 结果
     */
    public int deleteDrgAdrgDiagByDrgAdrgDiagIds(String drgAdrgDiagIds);

    /**
     * 删除ADRG诊断信息
     *
     * @param drgAdrgDiagId ADRG诊断主键
     * @return 结果
     */
    public int deleteDrgAdrgDiagByDrgAdrgDiagId(Long drgAdrgDiagId);

    void insertDrgAdrgDiags(List<DrgAdrgDiag> userList);

    Map<String, List<String[]>> getAdrgZdMap();

}
