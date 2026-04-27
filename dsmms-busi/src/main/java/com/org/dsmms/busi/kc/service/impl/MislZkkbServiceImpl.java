package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.MislZkkb;
import com.org.dsmms.busi.kc.mapper.MislZkkbMapper;
import com.org.dsmms.busi.kc.service.IMislZkkbService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参保人员住院转科信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class MislZkkbServiceImpl implements IMislZkkbService {
    @Autowired
    private MislZkkbMapper mislZkkbMapper;

    /**
     * 查询参保人员住院转科信息
     *
     * @param mislZkkbId 参保人员住院转科信息主键
     * @return 参保人员住院转科信息
     */
    @Override
    public MislZkkb selectMislZkkbByMislZkkbId(Long mislZkkbId) {
        return mislZkkbMapper.selectMislZkkbByMislZkkbId(mislZkkbId);
    }

    /**
     * 查询参保人员住院转科信息列表
     *
     * @param mislZkkb 参保人员住院转科信息
     * @return 参保人员住院转科信息
     */
    @Override
    public List<MislZkkb> selectMislZkkbList(MislZkkb mislZkkb) {
        return mislZkkbMapper.selectMislZkkbList(mislZkkb);
    }

    /**
     * 新增参保人员住院转科信息
     *
     * @param mislZkkb 参保人员住院转科信息
     * @return 结果
     */
    @Override
    public int insertMislZkkb(MislZkkb mislZkkb) {
        return mislZkkbMapper.insertMislZkkb(mislZkkb);
    }

    /**
     * 修改参保人员住院转科信息
     *
     * @param mislZkkb 参保人员住院转科信息
     * @return 结果
     */
    @Override
    public int updateMislZkkb(MislZkkb mislZkkb) {
        return mislZkkbMapper.updateMislZkkb(mislZkkb);
    }

    /**
     * 批量删除参保人员住院转科信息
     *
     * @param mislZkkbIds 需要删除的参保人员住院转科信息主键
     * @return 结果
     */
    @Override
    public int deleteMislZkkbByMislZkkbIds(String mislZkkbIds) {
        return mislZkkbMapper.deleteMislZkkbByMislZkkbIds(Convert.toStrArray(mislZkkbIds));
    }

    /**
     * 删除参保人员住院转科信息信息
     *
     * @param mislZkkbId 参保人员住院转科信息主键
     * @return 结果
     */
    @Override
    public int deleteMislZkkbByMislZkkbId(Long mislZkkbId) {
        return mislZkkbMapper.deleteMislZkkbByMislZkkbId(mislZkkbId);
    }
}
