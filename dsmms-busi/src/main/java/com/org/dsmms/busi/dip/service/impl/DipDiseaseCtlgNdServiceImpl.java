package com.org.dsmms.busi.dip.service.impl;

import com.org.dsmms.busi.dip.domain.DipDiseaseCtlgNd;
import com.org.dsmms.busi.dip.mapper.DipDiseaseCtlgNdMapper;
import com.org.dsmms.busi.dip.service.IDipDiseaseCtlgNdService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * DIP病种二级目录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-13
 */
@Service
public class DipDiseaseCtlgNdServiceImpl implements IDipDiseaseCtlgNdService {
    @Autowired
    private DipDiseaseCtlgNdMapper dipDiseaseCtlgNdMapper;

    /**
     * 查询DIP病种二级目录信息
     *
     * @param ctlgIdStId DIP病种二级目录信息主键
     * @return DIP病种二级目录信息
     */
    @Override
    public DipDiseaseCtlgNd selectDipDiseaseCtlgNdByCtlgIdStId(Long ctlgIdStId) {
        return dipDiseaseCtlgNdMapper.selectDipDiseaseCtlgNdByCtlgIdStId(ctlgIdStId);
    }

    /**
     * 查询DIP病种二级目录信息列表
     *
     * @param dipDiseaseCtlgNd DIP病种二级目录信息
     * @return DIP病种二级目录信息
     */
    @Override
    public List<DipDiseaseCtlgNd> selectDipDiseaseCtlgNdList(DipDiseaseCtlgNd dipDiseaseCtlgNd) {
        return dipDiseaseCtlgNdMapper.selectDipDiseaseCtlgNdList(dipDiseaseCtlgNd);
    }

    /**
     * 新增DIP病种二级目录信息
     *
     * @param dipDiseaseCtlgNd DIP病种二级目录信息
     * @return 结果
     */
    @Override
    public int insertDipDiseaseCtlgNd(DipDiseaseCtlgNd dipDiseaseCtlgNd) {
        return dipDiseaseCtlgNdMapper.insertDipDiseaseCtlgNd(dipDiseaseCtlgNd);
    }

    /**
     * 修改DIP病种二级目录信息
     *
     * @param dipDiseaseCtlgNd DIP病种二级目录信息
     * @return 结果
     */
    @Override
    public int updateDipDiseaseCtlgNd(DipDiseaseCtlgNd dipDiseaseCtlgNd) {
        return dipDiseaseCtlgNdMapper.updateDipDiseaseCtlgNd(dipDiseaseCtlgNd);
    }

    /**
     * 批量删除DIP病种二级目录信息
     *
     * @param ctlgIdStIds 需要删除的DIP病种二级目录信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseCtlgNdByCtlgIdStIds(String ctlgIdStIds) {
        return dipDiseaseCtlgNdMapper.deleteDipDiseaseCtlgNdByCtlgIdStIds(Convert.toStrArray(ctlgIdStIds));
    }

    /**
     * 删除DIP病种二级目录信息信息
     *
     * @param ctlgIdStId DIP病种二级目录信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseCtlgNdByCtlgIdStId(Long ctlgIdStId) {
        return dipDiseaseCtlgNdMapper.deleteDipDiseaseCtlgNdByCtlgIdStId(ctlgIdStId);
    }
}
