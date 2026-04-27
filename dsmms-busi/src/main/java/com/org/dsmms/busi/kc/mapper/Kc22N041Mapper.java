package com.org.dsmms.busi.kc.mapper;

import com.org.dsmms.busi.kc.domain.Kc22N041;

import java.util.List;

/**
 * 出院（在院）患者费用明细信息Mapper接口
 *
 * @author Captain
 * @date 2023-12-03
 */
public interface Kc22N041Mapper {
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
     * 删除出院（在院）患者费用明细信息
     *
     * @param kc22N041Id 出院（在院）患者费用明细信息主键
     * @return 结果
     */
    public int deleteKc22N041ByKc22N041Id(Long kc22N041Id);

    /**
     * 批量删除出院（在院）患者费用明细信息
     *
     * @param kc22N041Ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteKc22N041ByKc22N041Ids(String[] kc22N041Ids);
}
