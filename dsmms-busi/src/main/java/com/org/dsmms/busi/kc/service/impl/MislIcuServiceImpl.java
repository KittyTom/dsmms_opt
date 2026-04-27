package com.org.dsmms.busi.kc.service.impl;

import com.org.dsmms.busi.kc.domain.MislIcu;
import com.org.dsmms.busi.kc.mapper.MislIcuMapper;
import com.org.dsmms.busi.kc.service.IMislIcuService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 参保人员住院重症信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-08
 */
@Service
public class MislIcuServiceImpl implements IMislIcuService {
    @Autowired
    private MislIcuMapper mislIcuMapper;

    /**
     * 查询参保人员住院重症信息
     *
     * @param mislIcuId 参保人员住院重症信息主键
     * @return 参保人员住院重症信息
     */
    @Override
    public MislIcu selectMislIcuByMislIcuId(Long mislIcuId) {
        return mislIcuMapper.selectMislIcuByMislIcuId(mislIcuId);
    }

    /**
     * 查询参保人员住院重症信息列表
     *
     * @param mislIcu 参保人员住院重症信息
     * @return 参保人员住院重症信息
     */
    @Override
    public List<MislIcu> selectMislIcuList(MislIcu mislIcu) {
        return mislIcuMapper.selectMislIcuList(mislIcu);
    }

    /**
     * 新增参保人员住院重症信息
     *
     * @param mislIcu 参保人员住院重症信息
     * @return 结果
     */
    @Override
    public int insertMislIcu(MislIcu mislIcu) {
        return mislIcuMapper.insertMislIcu(mislIcu);
    }

    /**
     * 修改参保人员住院重症信息
     *
     * @param mislIcu 参保人员住院重症信息
     * @return 结果
     */
    @Override
    public int updateMislIcu(MislIcu mislIcu) {
        return mislIcuMapper.updateMislIcu(mislIcu);
    }

    /**
     * 批量删除参保人员住院重症信息
     *
     * @param mislIcuIds 需要删除的参保人员住院重症信息主键
     * @return 结果
     */
    @Override
    public int deleteMislIcuByMislIcuIds(String mislIcuIds) {
        return mislIcuMapper.deleteMislIcuByMislIcuIds(Convert.toStrArray(mislIcuIds));
    }

    /**
     * 删除参保人员住院重症信息信息
     *
     * @param mislIcuId 参保人员住院重症信息主键
     * @return 结果
     */
    @Override
    public int deleteMislIcuByMislIcuId(Long mislIcuId) {
        return mislIcuMapper.deleteMislIcuByMislIcuId(mislIcuId);
    }
}
