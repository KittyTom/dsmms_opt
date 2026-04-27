package com.org.dsmms.busi.dip.service;

import com.org.dsmms.busi.dip.domain.DipDiseaseCtlgNd;

import java.util.List;

/**
 * DIP病种二级目录信息Service接口
 *
 * @author Captain
 * @date 2022-11-13
 */
public interface IDipDiseaseCtlgNdService {
    /**
     * 查询DIP病种二级目录信息
     *
     * @param ctlgIdStId DIP病种二级目录信息主键
     * @return DIP病种二级目录信息
     */
    public DipDiseaseCtlgNd selectDipDiseaseCtlgNdByCtlgIdStId(Long ctlgIdStId);

    /**
     * 查询DIP病种二级目录信息列表
     *
     * @param dipDiseaseCtlgNd DIP病种二级目录信息
     * @return DIP病种二级目录信息集合
     */
    public List<DipDiseaseCtlgNd> selectDipDiseaseCtlgNdList(DipDiseaseCtlgNd dipDiseaseCtlgNd);

    /**
     * 新增DIP病种二级目录信息
     *
     * @param dipDiseaseCtlgNd DIP病种二级目录信息
     * @return 结果
     */
    public int insertDipDiseaseCtlgNd(DipDiseaseCtlgNd dipDiseaseCtlgNd);

    /**
     * 修改DIP病种二级目录信息
     *
     * @param dipDiseaseCtlgNd DIP病种二级目录信息
     * @return 结果
     */
    public int updateDipDiseaseCtlgNd(DipDiseaseCtlgNd dipDiseaseCtlgNd);

    /**
     * 批量删除DIP病种二级目录信息
     *
     * @param ctlgIdStIds 需要删除的DIP病种二级目录信息主键集合
     * @return 结果
     */
    public int deleteDipDiseaseCtlgNdByCtlgIdStIds(String ctlgIdStIds);

    /**
     * 删除DIP病种二级目录信息信息
     *
     * @param ctlgIdStId DIP病种二级目录信息主键
     * @return 结果
     */
    public int deleteDipDiseaseCtlgNdByCtlgIdStId(Long ctlgIdStId);
}
