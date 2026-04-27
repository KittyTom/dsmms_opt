package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.LabMicrobio;

/**
 * 微生物检验记录Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ILabMicrobioService {
    /**
     * 查询微生物检验记录
     *
     * @param labMicrobioId 微生物检验记录主键
     * @return 微生物检验记录
     */
    public LabMicrobio selectLabMicrobioByLabMicrobioId(Long labMicrobioId);

    /**
     * 查询微生物检验记录列表
     *
     * @param labMicrobio 微生物检验记录
     * @return 微生物检验记录集合
     */
    public List<LabMicrobio> selectLabMicrobioList(LabMicrobio labMicrobio);

    /**
     * 新增微生物检验记录
     *
     * @param labMicrobio 微生物检验记录
     * @return 结果
     */
    public int insertLabMicrobio(LabMicrobio labMicrobio);

    /**
     * 修改微生物检验记录
     *
     * @param labMicrobio 微生物检验记录
     * @return 结果
     */
    public int updateLabMicrobio(LabMicrobio labMicrobio);

    /**
     * 批量删除微生物检验记录
     *
     * @param labMicrobioIds 需要删除的微生物检验记录主键集合
     * @return 结果
     */
    public int deleteLabMicrobioByLabMicrobioIds(String labMicrobioIds);

    /**
     * 删除微生物检验记录信息
     *
     * @param labMicrobioId 微生物检验记录主键
     * @return 结果
     */
    public int deleteLabMicrobioByLabMicrobioId(Long labMicrobioId);
}
