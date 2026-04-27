package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeeExt;

import java.util.List;

/**
 * 收费明细扩展Service接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface IListFeeExtService {
    /**
     * 查询收费明细扩展
     *
     * @param listFeeExtId 收费明细扩展主键
     * @return 收费明细扩展
     */
    public ListFeeExt selectListFeeExtByListFeeExtId(Long listFeeExtId);

    /**
     * 查询收费明细扩展列表
     *
     * @param listFeeExt 收费明细扩展
     * @return 收费明细扩展集合
     */
    public List<ListFeeExt> selectListFeeExtList(ListFeeExt listFeeExt);

    /**
     * 新增收费明细扩展
     *
     * @param listFeeExt 收费明细扩展
     * @return 结果
     */
    public int insertListFeeExt(ListFeeExt listFeeExt);

    /**
     * 修改收费明细扩展
     *
     * @param listFeeExt 收费明细扩展
     * @return 结果
     */
    public int updateListFeeExt(ListFeeExt listFeeExt);

    /**
     * 批量删除收费明细扩展
     *
     * @param listFeeExtIds 需要删除的收费明细扩展主键集合
     * @return 结果
     */
    public int deleteListFeeExtByListFeeExtIds(String listFeeExtIds);

    /**
     * 删除收费明细扩展信息
     *
     * @param listFeeExtId 收费明细扩展主键
     * @return 结果
     */
    public int deleteListFeeExtByListFeeExtId(Long listFeeExtId);

    void deleteListFeeExtByAdmission(String admissionNo);
}
