package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.MislFee;
import com.org.dsmms.busi.kc.mapper.MislFeeMapper;
import com.org.dsmms.busi.kc.service.IMislFeeService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参保人员住院费用信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class MislFeeServiceImpl implements IMislFeeService {
    @Autowired
    private MislFeeMapper mislFeeMapper;

    /**
     * 查询参保人员住院费用信息
     *
     * @param mislFeeId 参保人员住院费用信息主键
     * @return 参保人员住院费用信息
     */
    @Override
    public MislFee selectMislFeeByMislFeeId(Long mislFeeId) {
        return mislFeeMapper.selectMislFeeByMislFeeId(mislFeeId);
    }

    /**
     * 查询参保人员住院费用信息列表
     *
     * @param mislFee 参保人员住院费用信息
     * @return 参保人员住院费用信息
     */
    @Override
    public List<MislFee> selectMislFeeList(MislFee mislFee) {
        return mislFeeMapper.selectMislFeeList(mislFee);
    }

    /**
     * 新增参保人员住院费用信息
     *
     * @param mislFee 参保人员住院费用信息
     * @return 结果
     */
    @Override
    public int insertMislFee(MislFee mislFee) {
        return mislFeeMapper.insertMislFee(mislFee);
    }

    /**
     * 修改参保人员住院费用信息
     *
     * @param mislFee 参保人员住院费用信息
     * @return 结果
     */
    @Override
    public int updateMislFee(MislFee mislFee) {
        return mislFeeMapper.updateMislFee(mislFee);
    }

    /**
     * 批量删除参保人员住院费用信息
     *
     * @param mislFeeIds 需要删除的参保人员住院费用信息主键
     * @return 结果
     */
    @Override
    public int deleteMislFeeByMislFeeIds(String mislFeeIds) {
        return mislFeeMapper.deleteMislFeeByMislFeeIds(Convert.toStrArray(mislFeeIds));
    }

    /**
     * 删除参保人员住院费用信息信息
     *
     * @param mislFeeId 参保人员住院费用信息主键
     * @return 结果
     */
    @Override
    public int deleteMislFeeByMislFeeId(Long mislFeeId) {
        return mislFeeMapper.deleteMislFeeByMislFeeId(mislFeeId);
    }
}
