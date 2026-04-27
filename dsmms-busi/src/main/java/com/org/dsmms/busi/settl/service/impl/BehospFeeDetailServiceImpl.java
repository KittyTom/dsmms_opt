package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospFeeDetailMapper;
import com.org.dsmms.busi.settl.domain.BehospFeeDetail;
import com.org.dsmms.busi.settl.service.IBehospFeeDetailService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 住院收费记录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospFeeDetailServiceImpl implements IBehospFeeDetailService {
    @Autowired
    private BehospFeeDetailMapper behospFeeDetailMapper;

    /**
     * 查询住院收费记录信息
     *
     * @param behospFeeDetailId 住院收费记录信息主键
     * @return 住院收费记录信息
     */
    @Override
    public BehospFeeDetail selectBehospFeeDetailByBehospFeeDetailId(Long behospFeeDetailId) {
        return behospFeeDetailMapper.selectBehospFeeDetailByBehospFeeDetailId(behospFeeDetailId);
    }

    /**
     * 查询住院收费记录信息列表
     *
     * @param behospFeeDetail 住院收费记录信息
     * @return 住院收费记录信息
     */
    @Override
    public List<BehospFeeDetail> selectBehospFeeDetailList(BehospFeeDetail behospFeeDetail) {
        return behospFeeDetailMapper.selectBehospFeeDetailList(behospFeeDetail);
    }

    /**
     * 新增住院收费记录信息
     *
     * @param behospFeeDetail 住院收费记录信息
     * @return 结果
     */
    @Override
    public int insertBehospFeeDetail(BehospFeeDetail behospFeeDetail) {
        behospFeeDetail.setCreateTime(DateUtils.getNowDate());
        return behospFeeDetailMapper.insertBehospFeeDetail(behospFeeDetail);
    }

    /**
     * 修改住院收费记录信息
     *
     * @param behospFeeDetail 住院收费记录信息
     * @return 结果
     */
    @Override
    public int updateBehospFeeDetail(BehospFeeDetail behospFeeDetail) {
        behospFeeDetail.setUpdateTime(DateUtils.getNowDate());
        return behospFeeDetailMapper.updateBehospFeeDetail(behospFeeDetail);
    }

    /**
     * 批量删除住院收费记录信息
     *
     * @param behospFeeDetailIds 需要删除的住院收费记录信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospFeeDetailByBehospFeeDetailIds(String behospFeeDetailIds) {
        return behospFeeDetailMapper.deleteBehospFeeDetailByBehospFeeDetailIds(Convert.toStrArray(behospFeeDetailIds));
    }

    /**
     * 删除住院收费记录信息信息
     *
     * @param behospFeeDetailId 住院收费记录信息主键
     * @return 结果
     */
    @Override
    public int deleteBehospFeeDetailByBehospFeeDetailId(Long behospFeeDetailId) {
        return behospFeeDetailMapper.deleteBehospFeeDetailByBehospFeeDetailId(behospFeeDetailId);
    }
}
