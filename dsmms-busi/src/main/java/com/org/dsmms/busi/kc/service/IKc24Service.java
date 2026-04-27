package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.Kc24;

import java.util.List;

/**
 * 参保人员住院结算信息Service接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface IKc24Service {
    /**
     * 查询参保人员住院结算信息
     *
     * @param kc24Id 参保人员住院结算信息主键
     * @return 参保人员住院结算信息
     */
    public Kc24 selectKc24ByKc24Id(Long kc24Id);

    /**
     * 查询参保人员住院结算信息列表
     *
     * @param kc24 参保人员住院结算信息
     * @return 参保人员住院结算信息集合
     */
    public List<Kc24> selectKc24List(Kc24 kc24);

    /**
     * 新增参保人员住院结算信息
     *
     * @param kc24 参保人员住院结算信息
     * @return 结果
     */
    public int insertKc24(Kc24 kc24);

    /**
     * 修改参保人员住院结算信息
     *
     * @param kc24 参保人员住院结算信息
     * @return 结果
     */
    public int updateKc24(Kc24 kc24);

    /**
     * 批量删除参保人员住院结算信息
     *
     * @param kc24Ids 需要删除的参保人员住院结算信息主键集合
     * @return 结果
     */
    public int deleteKc24ByKc24Ids(String kc24Ids);

    /**
     * 删除参保人员住院结算信息信息
     *
     * @param kc24Id 参保人员住院结算信息主键
     * @return 结果
     */
    public int deleteKc24ByKc24Id(Long kc24Id);
}
