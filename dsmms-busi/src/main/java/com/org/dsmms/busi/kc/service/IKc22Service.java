package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.Kc22;

import java.util.List;

/**
 * 参保人员医疗服务明细信息Service接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface IKc22Service {
    /**
     * 查询参保人员医疗服务明细信息
     *
     * @param kc22Id 参保人员医疗服务明细信息主键
     * @return 参保人员医疗服务明细信息
     */
    public Kc22 selectKc22ByKc22Id(Long kc22Id);

    /**
     * 查询参保人员医疗服务明细信息列表
     *
     * @param kc22 参保人员医疗服务明细信息
     * @return 参保人员医疗服务明细信息集合
     */
    public List<Kc22> selectKc22List(Kc22 kc22);

    /**
     * 新增参保人员医疗服务明细信息
     *
     * @param kc22 参保人员医疗服务明细信息
     * @return 结果
     */
    public int insertKc22(Kc22 kc22);

    /**
     * 修改参保人员医疗服务明细信息
     *
     * @param kc22 参保人员医疗服务明细信息
     * @return 结果
     */
    public int updateKc22(Kc22 kc22);

    /**
     * 批量删除参保人员医疗服务明细信息
     *
     * @param kc22Ids 需要删除的参保人员医疗服务明细信息主键集合
     * @return 结果
     */
    public int deleteKc22ByKc22Ids(String kc22Ids);

    /**
     * 删除参保人员医疗服务明细信息信息
     *
     * @param kc22Id 参保人员医疗服务明细信息主键
     * @return 结果
     */
    public int deleteKc22ByKc22Id(Long kc22Id);
}
