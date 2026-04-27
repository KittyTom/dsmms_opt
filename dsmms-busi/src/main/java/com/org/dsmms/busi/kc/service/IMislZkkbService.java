package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.MislZkkb;

import java.util.List;

/**
 * 参保人员住院转科信息Service接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface IMislZkkbService {
    /**
     * 查询参保人员住院转科信息
     *
     * @param mislZkkbId 参保人员住院转科信息主键
     * @return 参保人员住院转科信息
     */
    public MislZkkb selectMislZkkbByMislZkkbId(Long mislZkkbId);

    /**
     * 查询参保人员住院转科信息列表
     *
     * @param mislZkkb 参保人员住院转科信息
     * @return 参保人员住院转科信息集合
     */
    public List<MislZkkb> selectMislZkkbList(MislZkkb mislZkkb);

    /**
     * 新增参保人员住院转科信息
     *
     * @param mislZkkb 参保人员住院转科信息
     * @return 结果
     */
    public int insertMislZkkb(MislZkkb mislZkkb);

    /**
     * 修改参保人员住院转科信息
     *
     * @param mislZkkb 参保人员住院转科信息
     * @return 结果
     */
    public int updateMislZkkb(MislZkkb mislZkkb);

    /**
     * 批量删除参保人员住院转科信息
     *
     * @param mislZkkbIds 需要删除的参保人员住院转科信息主键集合
     * @return 结果
     */
    public int deleteMislZkkbByMislZkkbIds(String mislZkkbIds);

    /**
     * 删除参保人员住院转科信息信息
     *
     * @param mislZkkbId 参保人员住院转科信息主键
     * @return 结果
     */
    public int deleteMislZkkbByMislZkkbId(Long mislZkkbId);
}
