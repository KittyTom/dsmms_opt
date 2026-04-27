package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.MislIcu;

import java.util.List;

/**
 * 参保人员住院重症信息Service接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface IMislIcuService {
    /**
     * 查询参保人员住院重症信息
     *
     * @param mislIcuId 参保人员住院重症信息主键
     * @return 参保人员住院重症信息
     */
    public MislIcu selectMislIcuByMislIcuId(Long mislIcuId);

    /**
     * 查询参保人员住院重症信息列表
     *
     * @param mislIcu 参保人员住院重症信息
     * @return 参保人员住院重症信息集合
     */
    public List<MislIcu> selectMislIcuList(MislIcu mislIcu);

    /**
     * 新增参保人员住院重症信息
     *
     * @param mislIcu 参保人员住院重症信息
     * @return 结果
     */
    public int insertMislIcu(MislIcu mislIcu);

    /**
     * 修改参保人员住院重症信息
     *
     * @param mislIcu 参保人员住院重症信息
     * @return 结果
     */
    public int updateMislIcu(MislIcu mislIcu);

    /**
     * 批量删除参保人员住院重症信息
     *
     * @param mislIcuIds 需要删除的参保人员住院重症信息主键集合
     * @return 结果
     */
    public int deleteMislIcuByMislIcuIds(String mislIcuIds);

    /**
     * 删除参保人员住院重症信息信息
     *
     * @param mislIcuId 参保人员住院重症信息主键
     * @return 结果
     */
    public int deleteMislIcuByMislIcuId(Long mislIcuId);
}
