package com.org.dsmms.busi.dip.service.impl;

import com.org.dsmms.busi.dip.domain.DipDiseaseCtlgSt;
import com.org.dsmms.busi.dip.mapper.DipDiseaseCtlgStMapper;
import com.org.dsmms.busi.dip.service.IDipDiseaseCtlgStService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * DIP病种一级目录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-13
 */
@Service
public class DipDiseaseCtlgStServiceImpl implements IDipDiseaseCtlgStService {
    @Autowired
    private DipDiseaseCtlgStMapper dipDiseaseCtlgStMapper;

    /**
     * 查询DIP病种一级目录信息
     *
     * @param ctlgStId DIP病种一级目录信息主键
     * @return DIP病种一级目录信息
     */
    @Override
    public DipDiseaseCtlgSt selectDipDiseaseCtlgStByCtlgStId(Long ctlgStId) {
        return dipDiseaseCtlgStMapper.selectDipDiseaseCtlgStByCtlgStId(ctlgStId);
    }

    /**
     * 查询DIP病种一级目录信息列表
     *
     * @param dipDiseaseCtlgSt DIP病种一级目录信息
     * @return DIP病种一级目录信息
     */
    @Override
    public List<DipDiseaseCtlgSt> selectDipDiseaseCtlgStList(DipDiseaseCtlgSt dipDiseaseCtlgSt) {
        return dipDiseaseCtlgStMapper.selectDipDiseaseCtlgStList(dipDiseaseCtlgSt);
    }

    /**
     * 新增DIP病种一级目录信息
     *
     * @param dipDiseaseCtlgSt DIP病种一级目录信息
     * @return 结果
     */
    @Override
    public int insertDipDiseaseCtlgSt(DipDiseaseCtlgSt dipDiseaseCtlgSt) {
        return dipDiseaseCtlgStMapper.insertDipDiseaseCtlgSt(dipDiseaseCtlgSt);
    }

    /**
     * 修改DIP病种一级目录信息
     *
     * @param dipDiseaseCtlgSt DIP病种一级目录信息
     * @return 结果
     */
    @Override
    public int updateDipDiseaseCtlgSt(DipDiseaseCtlgSt dipDiseaseCtlgSt) {
        return dipDiseaseCtlgStMapper.updateDipDiseaseCtlgSt(dipDiseaseCtlgSt);
    }

    /**
     * 批量删除DIP病种一级目录信息
     *
     * @param ctlgStIds 需要删除的DIP病种一级目录信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseCtlgStByCtlgStIds(String ctlgStIds) {
        return dipDiseaseCtlgStMapper.deleteDipDiseaseCtlgStByCtlgStIds(Convert.toStrArray(ctlgStIds));
    }

    /**
     * 删除DIP病种一级目录信息信息
     *
     * @param ctlgStId DIP病种一级目录信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseCtlgStByCtlgStId(Long ctlgStId) {
        return dipDiseaseCtlgStMapper.deleteDipDiseaseCtlgStByCtlgStId(ctlgStId);
    }
}
