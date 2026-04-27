package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.RegionDiseaseRel;
import com.org.dsmms.busi.common.mapper.RegionDiseaseRelMapper;
import com.org.dsmms.busi.common.service.IRegionDiseaseRelService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 系统分组和当地分组病对照关系Service业务层处理
 *
 * @author Captain
 * @date 2023-02-25
 */
@Service
public class RegionDiseaseRelServiceImpl implements IRegionDiseaseRelService {
    @Autowired
    private RegionDiseaseRelMapper regionDiseaseRelMapper;

    /**
     * 查询系统分组和当地分组病对照关系
     *
     * @param regionDiseaseRelId 系统分组和当地分组病对照关系主键
     * @return 系统分组和当地分组病对照关系
     */
    @Override
    public RegionDiseaseRel selectRegionDiseaseRelByRegionDiseaseRelId(Long regionDiseaseRelId) {
        return regionDiseaseRelMapper.selectRegionDiseaseRelByRegionDiseaseRelId(regionDiseaseRelId);
    }

    /**
     * 查询系统分组和当地分组病对照关系列表
     *
     * @param regionDiseaseRel 系统分组和当地分组病对照关系
     * @return 系统分组和当地分组病对照关系
     */
    @Override
    public List<RegionDiseaseRel> selectRegionDiseaseRelList(RegionDiseaseRel regionDiseaseRel) {
        return regionDiseaseRelMapper.selectRegionDiseaseRelList(regionDiseaseRel);
    }

    /**
     * 新增系统分组和当地分组病对照关系
     *
     * @param regionDiseaseRel 系统分组和当地分组病对照关系
     * @return 结果
     */
    @Override
    public int insertRegionDiseaseRel(RegionDiseaseRel regionDiseaseRel) {
        return regionDiseaseRelMapper.insertRegionDiseaseRel(regionDiseaseRel);
    }

    /**
     * 修改系统分组和当地分组病对照关系
     *
     * @param regionDiseaseRel 系统分组和当地分组病对照关系
     * @return 结果
     */
    @Override
    public int updateRegionDiseaseRel(RegionDiseaseRel regionDiseaseRel) {
        return regionDiseaseRelMapper.updateRegionDiseaseRel(regionDiseaseRel);
    }

    /**
     * 批量删除系统分组和当地分组病对照关系
     *
     * @param regionDiseaseRelIds 需要删除的系统分组和当地分组病对照关系主键
     * @return 结果
     */
    @Override
    public int deleteRegionDiseaseRelByRegionDiseaseRelIds(String regionDiseaseRelIds) {
        return regionDiseaseRelMapper.deleteRegionDiseaseRelByRegionDiseaseRelIds(Convert.toStrArray(regionDiseaseRelIds));
    }

    /**
     * 删除系统分组和当地分组病对照关系信息
     *
     * @param regionDiseaseRelId 系统分组和当地分组病对照关系主键
     * @return 结果
     */
    @Override
    public int deleteRegionDiseaseRelByRegionDiseaseRelId(Long regionDiseaseRelId) {
        return regionDiseaseRelMapper.deleteRegionDiseaseRelByRegionDiseaseRelId(regionDiseaseRelId);
    }

    @Override
    public String selectregionCodeBySysCode(String drg_group) {
        RegionDiseaseRel regionDiseaseRel = new RegionDiseaseRel();
        regionDiseaseRel.setSysDiseCode(drg_group);
        List<RegionDiseaseRel> regionDiseaseRels = selectRegionDiseaseRelList(regionDiseaseRel);
        if (regionDiseaseRels.size() > 0) {
            return regionDiseaseRels.get(0).getRegionDiseCode();
        }
        return drg_group;
    }
}
