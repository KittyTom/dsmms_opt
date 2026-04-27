package com.org.dsmms.busi.settl.service;

import com.org.dsmms.busi.settl.domain.AddressInfoHis;

import java.util.List;

/**
 * 地址信息历史Service接口
 *
 * @author Captain
 * @date 2023-05-14
 */
public interface IAddressInfoHisService {
    /**
     * 查询地址信息历史
     *
     * @param addressInfoHisId 地址信息历史主键
     * @return 地址信息历史
     */
    public AddressInfoHis selectAddressInfoHisByAddressInfoHisId(Long addressInfoHisId);

    /**
     * 查询地址信息历史列表
     *
     * @param addressInfoHis 地址信息历史
     * @return 地址信息历史集合
     */
    public List<AddressInfoHis> selectAddressInfoHisList(AddressInfoHis addressInfoHis);

    /**
     * 新增地址信息历史
     *
     * @param addressInfoHis 地址信息历史
     * @return 结果
     */
    public int insertAddressInfoHis(AddressInfoHis addressInfoHis);

    /**
     * 修改地址信息历史
     *
     * @param addressInfoHis 地址信息历史
     * @return 结果
     */
    public int updateAddressInfoHis(AddressInfoHis addressInfoHis);

    /**
     * 批量删除地址信息历史
     *
     * @param addressInfoHisIds 需要删除的地址信息历史主键集合
     * @return 结果
     */
    public int deleteAddressInfoHisByAddressInfoHisIds(String addressInfoHisIds);

    /**
     * 删除地址信息历史信息
     *
     * @param addressInfoHisId 地址信息历史主键
     * @return 结果
     */
    public int deleteAddressInfoHisByAddressInfoHisId(Long addressInfoHisId);
}
