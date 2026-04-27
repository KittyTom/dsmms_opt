package com.org.dsmms.busi.settl.service.impl;

import com.org.dsmms.busi.settl.domain.AddressInfoHis;
import com.org.dsmms.busi.settl.mapper.AddressInfoHisMapper;
import com.org.dsmms.busi.settl.service.IAddressInfoHisService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 地址信息历史Service业务层处理
 *
 * @author Captain
 * @date 2023-05-14
 */
@Service
public class AddressInfoHisServiceImpl implements IAddressInfoHisService {
    @Autowired
    private AddressInfoHisMapper addressInfoHisMapper;

    /**
     * 查询地址信息历史
     *
     * @param addressInfoHisId 地址信息历史主键
     * @return 地址信息历史
     */
    @Override
    public AddressInfoHis selectAddressInfoHisByAddressInfoHisId(Long addressInfoHisId) {
        return addressInfoHisMapper.selectAddressInfoHisByAddressInfoHisId(addressInfoHisId);
    }

    /**
     * 查询地址信息历史列表
     *
     * @param addressInfoHis 地址信息历史
     * @return 地址信息历史
     */
    @Override
    public List<AddressInfoHis> selectAddressInfoHisList(AddressInfoHis addressInfoHis) {
        return addressInfoHisMapper.selectAddressInfoHisList(addressInfoHis);
    }

    /**
     * 新增地址信息历史
     *
     * @param addressInfoHis 地址信息历史
     * @return 结果
     */
    @Override
    public int insertAddressInfoHis(AddressInfoHis addressInfoHis) {
        addressInfoHis.setCreateTime(DateUtils.getNowDate());
        return addressInfoHisMapper.insertAddressInfoHis(addressInfoHis);
    }

    /**
     * 修改地址信息历史
     *
     * @param addressInfoHis 地址信息历史
     * @return 结果
     */
    @Override
    public int updateAddressInfoHis(AddressInfoHis addressInfoHis) {
        addressInfoHis.setUpdateTime(DateUtils.getNowDate());
        return addressInfoHisMapper.updateAddressInfoHis(addressInfoHis);
    }

    /**
     * 批量删除地址信息历史
     *
     * @param addressInfoHisIds 需要删除的地址信息历史主键
     * @return 结果
     */
    @Override
    public int deleteAddressInfoHisByAddressInfoHisIds(String addressInfoHisIds) {
        return addressInfoHisMapper.deleteAddressInfoHisByAddressInfoHisIds(Convert.toStrArray(addressInfoHisIds));
    }

    /**
     * 删除地址信息历史信息
     *
     * @param addressInfoHisId 地址信息历史主键
     * @return 结果
     */
    @Override
    public int deleteAddressInfoHisByAddressInfoHisId(Long addressInfoHisId) {
        return addressInfoHisMapper.deleteAddressInfoHisByAddressInfoHisId(addressInfoHisId);
    }
}
