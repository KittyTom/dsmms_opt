package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.Kc21;

import java.util.List;

/**
 * 参保人员住院信息Service接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface IKc21Service {
    /**
     * 查询参保人员住院信息
     *
     * @param kc21Id 参保人员住院信息主键
     * @return 参保人员住院信息
     */
    public Kc21 selectKc21ByKc21Id(Long kc21Id);

    /**
     * 查询参保人员住院信息列表
     *
     * @param kc21 参保人员住院信息
     * @return 参保人员住院信息集合
     */
    public List<Kc21> selectKc21List(Kc21 kc21);

    /**
     * 新增参保人员住院信息
     *
     * @param kc21 参保人员住院信息
     * @return 结果
     */
    public int insertKc21(Kc21 kc21);

    /**
     * 修改参保人员住院信息
     *
     * @param kc21 参保人员住院信息
     * @return 结果
     */
    public int updateKc21(Kc21 kc21);

    /**
     * 批量删除参保人员住院信息
     *
     * @param kc21Ids 需要删除的参保人员住院信息主键集合
     * @return 结果
     */
    public int deleteKc21ByKc21Ids(String kc21Ids);

    /**
     * 删除参保人员住院信息信息
     *
     * @param kc21Id 参保人员住院信息主键
     * @return 结果
     */
    public int deleteKc21ByKc21Id(Long kc21Id);
}
