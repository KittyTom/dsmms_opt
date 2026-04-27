package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.RegionDiseaseRel;

import java.util.List;

/**
 * 系统分组和当地分组病对照关系Service接口
 *
 * @author Captain
 * @date 2023-02-25
 */
public interface IRegionDiseaseRelService {
    /**
     * 查询系统分组和当地分组病对照关系
     *
     * @param regionDiseaseRelId 系统分组和当地分组病对照关系主键
     * @return 系统分组和当地分组病对照关系
     */
    public RegionDiseaseRel selectRegionDiseaseRelByRegionDiseaseRelId(Long regionDiseaseRelId);

    /**
     * 查询系统分组和当地分组病对照关系列表
     *
     * @param regionDiseaseRel 系统分组和当地分组病对照关系
     * @return 系统分组和当地分组病对照关系集合
     */
    public List<RegionDiseaseRel> selectRegionDiseaseRelList(RegionDiseaseRel regionDiseaseRel);

    /**
     * 新增系统分组和当地分组病对照关系
     *
     * @param regionDiseaseRel 系统分组和当地分组病对照关系
     * @return 结果
     */
    public int insertRegionDiseaseRel(RegionDiseaseRel regionDiseaseRel);

    /**
     * 修改系统分组和当地分组病对照关系
     *
     * @param regionDiseaseRel 系统分组和当地分组病对照关系
     * @return 结果
     */
    public int updateRegionDiseaseRel(RegionDiseaseRel regionDiseaseRel);

    /**
     * 批量删除系统分组和当地分组病对照关系
     *
     * @param regionDiseaseRelIds 需要删除的系统分组和当地分组病对照关系主键集合
     * @return 结果
     */
    public int deleteRegionDiseaseRelByRegionDiseaseRelIds(String regionDiseaseRelIds);

    /**
     * 删除系统分组和当地分组病对照关系信息
     *
     * @param regionDiseaseRelId 系统分组和当地分组病对照关系主键
     * @return 结果
     */
    public int deleteRegionDiseaseRelByRegionDiseaseRelId(Long regionDiseaseRelId);

    String selectregionCodeBySysCode(String drg_group);
}
