package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.Kc22N041;

import java.util.List;

/**
 * 出院（在院）患者费用明细信息Service接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface IKc22N041Service {
    /**
     * 查询出院（在院）患者费用明细信息
     *
     * @param kc22N041Id 出院（在院）患者费用明细信息主键
     * @return 出院（在院）患者费用明细信息
     */
    public Kc22N041 selectKc22N041ByKc22N041Id(Long kc22N041Id);

    /**
     * 查询出院（在院）患者费用明细信息列表
     *
     * @param kc22N041 出院（在院）患者费用明细信息
     * @return 出院（在院）患者费用明细信息集合
     */
    public List<Kc22N041> selectKc22N041List(Kc22N041 kc22N041);

    /**
     * 新增出院（在院）患者费用明细信息
     *
     * @param kc22N041 出院（在院）患者费用明细信息
     * @return 结果
     */
    public int insertKc22N041(Kc22N041 kc22N041);

    /**
     * 修改出院（在院）患者费用明细信息
     *
     * @param kc22N041 出院（在院）患者费用明细信息
     * @return 结果
     */
    public int updateKc22N041(Kc22N041 kc22N041);

    /**
     * 批量删除出院（在院）患者费用明细信息
     *
     * @param kc22N041Ids 需要删除的出院（在院）患者费用明细信息主键集合
     * @return 结果
     */
    public int deleteKc22N041ByKc22N041Ids(String kc22N041Ids);

    /**
     * 删除出院（在院）患者费用明细信息信息
     *
     * @param kc22N041Id 出院（在院）患者费用明细信息主键
     * @return 结果
     */
    public int deleteKc22N041ByKc22N041Id(Long kc22N041Id);

    /**
     * @description:通过就诊记录号查询信息
     * @Param : id
     * @Date: 2023/12/20 17:07
     * @Return: List<Kc22N041>
     */
    List<Kc22N041> selectKc22N041ByAaz217(Long id);
}
