package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.MislOperation;
import com.org.dsmms.busi.kc.mapper.MislOperationMapper;
import com.org.dsmms.busi.kc.service.IMislOperationService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参保人员住院操作信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class MislOperationServiceImpl implements IMislOperationService {
    @Autowired
    private MislOperationMapper mislOperationMapper;

    /**
     * 查询参保人员住院操作信息
     *
     * @param mislOperationId 参保人员住院操作信息主键
     * @return 参保人员住院操作信息
     */
    @Override
    public MislOperation selectMislOperationByMislOperationId(Long mislOperationId) {
        return mislOperationMapper.selectMislOperationByMislOperationId(mislOperationId);
    }

    /**
     * 查询参保人员住院操作信息列表
     *
     * @param mislOperation 参保人员住院操作信息
     * @return 参保人员住院操作信息
     */
    @Override
    public List<MislOperation> selectMislOperationList(MislOperation mislOperation) {
        return mislOperationMapper.selectMislOperationList(mislOperation);
    }

    /**
     * 新增参保人员住院操作信息
     *
     * @param mislOperation 参保人员住院操作信息
     * @return 结果
     */
    @Override
    public int insertMislOperation(MislOperation mislOperation) {
        return mislOperationMapper.insertMislOperation(mislOperation);
    }

    /**
     * 修改参保人员住院操作信息
     *
     * @param mislOperation 参保人员住院操作信息
     * @return 结果
     */
    @Override
    public int updateMislOperation(MislOperation mislOperation) {
        return mislOperationMapper.updateMislOperation(mislOperation);
    }

    /**
     * 批量删除参保人员住院操作信息
     *
     * @param mislOperationIds 需要删除的参保人员住院操作信息主键
     * @return 结果
     */
    @Override
    public int deleteMislOperationByMislOperationIds(String mislOperationIds) {
        return mislOperationMapper.deleteMislOperationByMislOperationIds(Convert.toStrArray(mislOperationIds));
    }

    /**
     * 删除参保人员住院操作信息信息
     *
     * @param mislOperationId 参保人员住院操作信息主键
     * @return 结果
     */
    @Override
    public int deleteMislOperationByMislOperationId(Long mislOperationId) {
        return mislOperationMapper.deleteMislOperationByMislOperationId(mislOperationId);
    }
}
