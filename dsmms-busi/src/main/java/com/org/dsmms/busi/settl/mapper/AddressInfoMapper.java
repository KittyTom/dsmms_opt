package com.org.dsmms.busi.settl.mapper;

import com.org.dsmms.busi.settl.domain.AddressInfo;

import java.util.List;

/**
 * 地址信息Mapper接口
 *
 * @author Captain
 * @date 2023-05-14
 */
public interface AddressInfoMapper {
    /**
     * 查询地址信息
     *
     * @param addressInfoId 地址信息主键
     * @return 地址信息
     */
    public AddressInfo selectAddressInfoByAddressInfoId(Long addressInfoId);

    /**
     * 查询地址信息列表
     *
     * @param addressInfo 地址信息
     * @return 地址信息集合
     */
    public List<AddressInfo> selectAddressInfoList(AddressInfo addressInfo);

    /**
     * 新增地址信息
     *
     * @param addressInfo 地址信息
     * @return 结果
     */
    public int insertAddressInfo(AddressInfo addressInfo);

    /**
     * 修改地址信息
     *
     * @param addressInfo 地址信息
     * @return 结果
     */
    public int updateAddressInfo(AddressInfo addressInfo);

    /**
     * 删除地址信息
     *
     * @param addressInfoId 地址信息主键
     * @return 结果
     */
    public int deleteAddressInfoByAddressInfoId(Long addressInfoId);

    /**
     * 批量删除地址信息
     *
     * @param addressInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAddressInfoByAddressInfoIds(String[] addressInfoIds);
}
