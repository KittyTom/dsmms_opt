package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.MislDiag;
import com.org.dsmms.busi.kc.mapper.MislDiagMapper;
import com.org.dsmms.busi.kc.service.IMislDiagService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参保人员住院诊断信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class MislDiagServiceImpl implements IMislDiagService {
    @Autowired
    private MislDiagMapper mislDiagMapper;

    /**
     * 查询参保人员住院诊断信息
     *
     * @param mislDiagId 参保人员住院诊断信息主键
     * @return 参保人员住院诊断信息
     */
    @Override
    public MislDiag selectMislDiagByMislDiagId(Long mislDiagId) {
        return mislDiagMapper.selectMislDiagByMislDiagId(mislDiagId);
    }

    /**
     * 查询参保人员住院诊断信息列表
     *
     * @param mislDiag 参保人员住院诊断信息
     * @return 参保人员住院诊断信息
     */
    @Override
    public List<MislDiag> selectMislDiagList(MislDiag mislDiag) {
        return mislDiagMapper.selectMislDiagList(mislDiag);
    }

    /**
     * 新增参保人员住院诊断信息
     *
     * @param mislDiag 参保人员住院诊断信息
     * @return 结果
     */
    @Override
    public int insertMislDiag(MislDiag mislDiag) {
        return mislDiagMapper.insertMislDiag(mislDiag);
    }

    /**
     * 修改参保人员住院诊断信息
     *
     * @param mislDiag 参保人员住院诊断信息
     * @return 结果
     */
    @Override
    public int updateMislDiag(MislDiag mislDiag) {
        return mislDiagMapper.updateMislDiag(mislDiag);
    }

    /**
     * 批量删除参保人员住院诊断信息
     *
     * @param mislDiagIds 需要删除的参保人员住院诊断信息主键
     * @return 结果
     */
    @Override
    public int deleteMislDiagByMislDiagIds(String mislDiagIds) {
        return mislDiagMapper.deleteMislDiagByMislDiagIds(Convert.toStrArray(mislDiagIds));
    }

    /**
     * 删除参保人员住院诊断信息信息
     *
     * @param mislDiagId 参保人员住院诊断信息主键
     * @return 结果
     */
    @Override
    public int deleteMislDiagByMislDiagId(Long mislDiagId) {
        return mislDiagMapper.deleteMislDiagByMislDiagId(mislDiagId);
    }
}
