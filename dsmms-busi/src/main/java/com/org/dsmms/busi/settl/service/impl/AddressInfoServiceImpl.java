package com.org.dsmms.busi.settl.service.impl;

import com.org.dsmms.busi.settl.domain.AddressInfo;
import com.org.dsmms.busi.settl.mapper.AddressInfoMapper;
import com.org.dsmms.busi.settl.service.IAddressInfoService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 地址信息Service业务层处理
 *
 * @author Captain
 * @date 2023-05-14
 */
@Service
public class AddressInfoServiceImpl implements IAddressInfoService {
    @Autowired
    private AddressInfoMapper addressInfoMapper;

    /**
     * 查询地址信息
     *
     * @param addressInfoId 地址信息主键
     * @return 地址信息
     */
    @Override
    public AddressInfo selectAddressInfoByAddressInfoId(Long addressInfoId) {
        return addressInfoMapper.selectAddressInfoByAddressInfoId(addressInfoId);
    }

    /**
     * 查询地址信息列表
     *
     * @param addressInfo 地址信息
     * @return 地址信息
     */
    @Override
    public List<AddressInfo> selectAddressInfoList(AddressInfo addressInfo) {
        return addressInfoMapper.selectAddressInfoList(addressInfo);
    }

    /**
     * 新增地址信息
     *
     * @param addressInfo 地址信息
     * @return 结果
     */
    @Override
    public int insertAddressInfo(AddressInfo addressInfo) {
        addressInfo.setCreateTime(DateUtils.getNowDate());
        return addressInfoMapper.insertAddressInfo(addressInfo);
    }

    /**
     * 修改地址信息
     *
     * @param addressInfo 地址信息
     * @return 结果
     */
    @Override
    public int updateAddressInfo(AddressInfo addressInfo) {
        addressInfo.setUpdateTime(DateUtils.getNowDate());
        return addressInfoMapper.updateAddressInfo(addressInfo);
    }

    /**
     * 批量删除地址信息
     *
     * @param addressInfoIds 需要删除的地址信息主键
     * @return 结果
     */
    @Override
    public int deleteAddressInfoByAddressInfoIds(String addressInfoIds) {
        return addressInfoMapper.deleteAddressInfoByAddressInfoIds(Convert.toStrArray(addressInfoIds));
    }

    /**
     * 删除地址信息信息
     *
     * @param addressInfoId 地址信息主键
     * @return 结果
     */
    @Override
    public int deleteAddressInfoByAddressInfoId(Long addressInfoId) {
        return addressInfoMapper.deleteAddressInfoByAddressInfoId(addressInfoId);
    }
}
