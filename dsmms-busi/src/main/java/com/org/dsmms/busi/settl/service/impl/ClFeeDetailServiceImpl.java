package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.ClFeeDetailMapper;
import com.org.dsmms.busi.settl.domain.ClFeeDetail;
import com.org.dsmms.busi.settl.service.IClFeeDetailService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 门诊收费记录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ClFeeDetailServiceImpl implements IClFeeDetailService {
    @Autowired
    private ClFeeDetailMapper clFeeDetailMapper;

    /**
     * 查询门诊收费记录信息
     *
     * @param clFeeDetailId 门诊收费记录信息主键
     * @return 门诊收费记录信息
     */
    @Override
    public ClFeeDetail selectClFeeDetailByClFeeDetailId(Long clFeeDetailId) {
        return clFeeDetailMapper.selectClFeeDetailByClFeeDetailId(clFeeDetailId);
    }

    /**
     * 查询门诊收费记录信息列表
     *
     * @param clFeeDetail 门诊收费记录信息
     * @return 门诊收费记录信息
     */
    @Override
    public List<ClFeeDetail> selectClFeeDetailList(ClFeeDetail clFeeDetail) {
        return clFeeDetailMapper.selectClFeeDetailList(clFeeDetail);
    }

    /**
     * 新增门诊收费记录信息
     *
     * @param clFeeDetail 门诊收费记录信息
     * @return 结果
     */
    @Override
    public int insertClFeeDetail(ClFeeDetail clFeeDetail) {
        clFeeDetail.setCreateTime(DateUtils.getNowDate());
        return clFeeDetailMapper.insertClFeeDetail(clFeeDetail);
    }

    /**
     * 修改门诊收费记录信息
     *
     * @param clFeeDetail 门诊收费记录信息
     * @return 结果
     */
    @Override
    public int updateClFeeDetail(ClFeeDetail clFeeDetail) {
        clFeeDetail.setUpdateTime(DateUtils.getNowDate());
        return clFeeDetailMapper.updateClFeeDetail(clFeeDetail);
    }

    /**
     * 批量删除门诊收费记录信息
     *
     * @param clFeeDetailIds 需要删除的门诊收费记录信息主键
     * @return 结果
     */
    @Override
    public int deleteClFeeDetailByClFeeDetailIds(String clFeeDetailIds) {
        return clFeeDetailMapper.deleteClFeeDetailByClFeeDetailIds(Convert.toStrArray(clFeeDetailIds));
    }

    /**
     * 删除门诊收费记录信息信息
     *
     * @param clFeeDetailId 门诊收费记录信息主键
     * @return 结果
     */
    @Override
    public int deleteClFeeDetailByClFeeDetailId(Long clFeeDetailId) {
        return clFeeDetailMapper.deleteClFeeDetailByClFeeDetailId(clFeeDetailId);
    }
}
