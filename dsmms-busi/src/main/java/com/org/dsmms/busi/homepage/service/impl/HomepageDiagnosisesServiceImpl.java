package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;
import com.org.dsmms.busi.homepage.domain.HomepageDiagnosises;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.mapper.HomepageDiagnosisesMapper;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisExtendService;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisesService;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 病案首页诊断信息Service业务层处理
 *
 * @author Captain
 * @date 2023-09-05
 */
@Service
public class HomepageDiagnosisesServiceImpl implements IHomepageDiagnosisesService {
    @Autowired
    private HomepageDiagnosisesMapper homepageDiagnosisesMapper;
    @Autowired
    private IHomepageDiagnosisExtendService homepageDiagnosisExtendService;

    /**
     * 查询病案首页诊断信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 病案首页诊断信息
     */
    @Override
    public HomepageDiagnosises selectHomepageDiagnosisesByHomepageDiagnosisId(Long homepageDiagnosisId) {
        return homepageDiagnosisesMapper.selectHomepageDiagnosisesByHomepageDiagnosisId(homepageDiagnosisId);
    }

    /**
     * 查询病案首页诊断信息列表
     *
     * @param homepageDiagnosises 病案首页诊断信息
     * @return 病案首页诊断信息
     */
    @Override
    public List<HomepageDiagnosises> selectHomepageDiagnosisesList(HomepageDiagnosises homepageDiagnosises) {
        return homepageDiagnosisesMapper.selectHomepageDiagnosisesList(homepageDiagnosises);
    }

    /**
     * 新增病案首页诊断信息
     *
     * @param homepageDiagnosises 病案首页诊断信息
     * @return 结果
     */
    @Override
    public int insertHomepageDiagnosises(HomepageDiagnosises homepageDiagnosises) {
        return homepageDiagnosisesMapper.insertHomepageDiagnosises(homepageDiagnosises);
    }

    /**
     * 修改病案首页诊断信息
     *
     * @param homepageDiagnosises 病案首页诊断信息
     * @return 结果
     */
    @Override
    public int updateHomepageDiagnosises(HomepageDiagnosises homepageDiagnosises) {
        return homepageDiagnosisesMapper.updateHomepageDiagnosises(homepageDiagnosises);
    }

    /**
     * 批量删除病案首页诊断信息
     *
     * @param homepageDiagnosisIds 需要删除的病案首页诊断信息主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisesByHomepageDiagnosisIds(String homepageDiagnosisIds) {
        return homepageDiagnosisesMapper.deleteHomepageDiagnosisesByHomepageDiagnosisIds(Convert.toStrArray(homepageDiagnosisIds));
    }

    /**
     * 删除病案首页诊断信息信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisesByHomepageDiagnosisId(Long homepageDiagnosisId) {
        return homepageDiagnosisesMapper.deleteHomepageDiagnosisesByHomepageDiagnosisId(homepageDiagnosisId);
    }

    @Override
    public List<HomePageDiagExtdVo> getHomePageDiagExtdVo(String admissionNo) {
        HomepageDiagnosises queryDiagnosises = new HomepageDiagnosises();
        queryDiagnosises.setAdmissionNo(admissionNo);
        List<HomepageDiagnosises> homepageDiagnosises = this.selectHomepageDiagnosisesList(queryDiagnosises);
        List<HomePageDiagExtdVo> homePageDiagExtdVos = homepageDiagnosises.stream().map((model) -> {
            HomePageDiagExtdVo homePageDiagExtdVo = new HomePageDiagExtdVo();
            BeanUtils.copyProperties(model, homePageDiagExtdVo);
            // 此处写HomepageDiagnosisExtendVO和domain不同的信息
            return homePageDiagExtdVo;
        }).collect(Collectors.toList());
        return homePageDiagExtdVos;
    }

    @Override
    public void updateHomepageDiagnosisesVo(List<HomePageDiagExtdVo> homePageDiagExtdVos, MedicalHomePage medicalHomePage) {
        homepageDiagnosisExtendService.dealMainDiagCount(homePageDiagExtdVos, medicalHomePage);
        if (homePageDiagExtdVos != null) {
            homepageDiagnosisExtendService.deleteHomepageDiagnosisExtendByAdmission(medicalHomePage.getAdmissionNo());
            homepageDiagnosisesMapper.deleteHomepageDiagnosisesByAdmissionNo(medicalHomePage.getAdmissionNo());
            //添加扩展信息
            long diagSort = 0;
            for (HomepageDiagnosisExtend homepageDiagnosisExtend : homePageDiagExtdVos) {
                //去除自动添加的id
                homepageDiagnosisExtend.setHomepageDiagnosisExtendId(null);
                diagSort++;
                homepageDiagnosisExtend.setDiagnosisSort(diagSort);

                homepageDiagnosisExtend.setAdmissionNo(medicalHomePage.getAdmissionNo());
                homepageDiagnosisExtendService.checkHomepageDiagnosisExtend(homepageDiagnosisExtend);
                HomepageDiagnosises homepageDiagnosises = new HomepageDiagnosises();
                BeanUtils.copyProperties(homepageDiagnosisExtend, homepageDiagnosises);
                homepageDiagnosisesMapper.insertHomepageDiagnosises(homepageDiagnosises);
            }
        } else {
            throw new RuntimeException("诊断列表不可为空,请检查");
        }
    }

    @Override
    public void deleteHomepageDiagnosisByAdmissionNo(String admissionNo) {
        homepageDiagnosisesMapper.deleteHomepageDiagnosisesByAdmissionNo(admissionNo);
    }
}
