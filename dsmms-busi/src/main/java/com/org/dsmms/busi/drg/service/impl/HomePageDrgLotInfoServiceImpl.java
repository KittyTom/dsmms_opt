package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.drg.mapper.HomePageDrgLotInfoMapper;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotInfoService;
import com.org.dsmms.busi.homepage.domain.QueryMedical;
import com.org.dsmms.busi.homepage.service.IQueryMedicalService;
import com.org.dsmms.busi.settl.service.IMedicalFeedbackService;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.busi.utils.NumberUtils;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.system.service.ISysDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * 病历DRG分组结果Service业务层处理
 *
 * @author Captain
 * @date 2022-12-29
 */
@Service
public class HomePageDrgLotInfoServiceImpl implements IHomePageDrgLotInfoService {
    @Resource
    private HomePageDrgLotInfoMapper homePageDrgLotInfoMapper;

    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    private IMedicalFeedbackService medicalFeedbackService;
    @Autowired
    private IQueryMedicalService queryMedicalService;

    /**
     * 查询病历DRG分组结果
     *
     * @param homePageDrgLotInfoId 病历DRG分组结果主键
     * @return 病历DRG分组结果
     */
    @Override
    public HomePageDrgLotInfo selectHomePageDrgLotInfoByHomePageDrgLotInfoId(Long homePageDrgLotInfoId) {
        return homePageDrgLotInfoMapper.selectHomePageDrgLotInfoByHomePageDrgLotInfoId(homePageDrgLotInfoId);
    }

    /**
     * 查询病历DRG分组结果列表
     *
     * @param homePageDrgLotInfo 病历DRG分组结果
     * @return 病历DRG分组结果
     */
    @Override
    public List<HomePageDrgLotInfo> selectHomePageDrgLotInfoList(HomePageDrgLotInfo homePageDrgLotInfo) {
        return homePageDrgLotInfoMapper.selectHomePageDrgLotInfoList(homePageDrgLotInfo);
    }

    /**
     * 新增病历DRG分组结果
     *
     * @param homePageDrgLotInfo 病历DRG分组结果
     * @return 结果
     */
    @Override
    public int insertHomePageDrgLotInfo(HomePageDrgLotInfo homePageDrgLotInfo) {
        QueryMedical updateQueryMedical = new QueryMedical();
        updateQueryMedical.setAdmissionNo(homePageDrgLotInfo.getAdmissionNo());
        updateQueryMedical.setGroupDiseCode(homePageDrgLotInfo.getDrgDiseCode());
        updateQueryMedical.setDiagType(homePageDrgLotInfo.getDiagType());
        updateQueryMedical.setPoolOfIncomeChange(homePageDrgLotInfo.getPoolOfIncomeChange());
        queryMedicalService.updateQueryMedicalByAdmissionNo(updateQueryMedical);
        return homePageDrgLotInfoMapper.insertHomePageDrgLotInfo(homePageDrgLotInfo);
    }

    /**
     * 修改病历DRG分组结果
     *
     * @param homePageDrgLotInfo 病历DRG分组结果
     * @return 结果
     */
    @Override
    public int updateHomePageDrgLotInfo(HomePageDrgLotInfo homePageDrgLotInfo) {
        return homePageDrgLotInfoMapper.updateHomePageDrgLotInfo(homePageDrgLotInfo);
    }

    /**
     * 批量删除病历DRG分组结果
     *
     * @param homePageDrgLotInfoIds 需要删除的病历DRG分组结果主键
     * @return 结果
     */
    @Override
    public int deleteHomePageDrgLotInfoByHomePageDrgLotInfoIds(String homePageDrgLotInfoIds) {
        return homePageDrgLotInfoMapper.deleteHomePageDrgLotInfoByHomePageDrgLotInfoIds(Convert.toStrArray(homePageDrgLotInfoIds));
    }

    /**
     * 删除病历DRG分组结果信息
     *
     * @param homePageDrgLotInfoId 病历DRG分组结果主键
     * @return 结果
     */
    @Override
    public int deleteHomePageDrgLotInfoByHomePageDrgLotInfoId(Long homePageDrgLotInfoId) {
        return homePageDrgLotInfoMapper.deleteHomePageDrgLotInfoByHomePageDrgLotInfoId(homePageDrgLotInfoId);
    }

    @Override
    public void selectOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String time) {
        HomePageDrgLotInfo homePageDrgLotInfo = new HomePageDrgLotInfo();
        if (sysDept != null) {
            homePageDrgLotInfo.setDeptCode(sysDept.getDeptCode());
        }
        if (StringUtils.isNotEmpty(time)) {
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = null;
            if (time.length() == 7) {
                simpleDateFormat = new SimpleDateFormat("yyyy-MM");
                homePageDrgLotInfo.setDateMouthStr(time);
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyy");
                homePageDrgLotInfo.setDateYearStr(time);
            }
            try {
                date = simpleDateFormat.parse(time);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            //  homePageDrgLotInfo.setCreateDate(date);
        }
        List<HomePageDrgLotInfo> homePageDrgLotInfos = this.selectHomePageDrgLotInfoList(homePageDrgLotInfo);
        settleMentListOverVo.setAllNumber(settleMentListOverVo.getAllNumber() + homePageDrgLotInfos.size());
        //定义存储数据
        int HighFeeNumber = 0;
        int normalFeeNumber = 0;
        int problemFeeNumber = 0;
        int kongNumber = 0;
        for (HomePageDrgLotInfo homePage : homePageDrgLotInfos) {
            String diagType = homePage.getDiagType();
            if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                HighFeeNumber++;
            } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                normalFeeNumber++;
            } else if (BusiConstants.SETTLE_TYPE_GROUP_NULL.equals(homePage.getDrgDiseCode())) {
                problemFeeNumber++;
            } else {
                kongNumber++;
            }
        }
        //添加同比数据，同时加入drg部分的数量
        settleMentListOverVo.setHighCaseNumber(settleMentListOverVo.getHighCaseNumber() + HighFeeNumber);
        settleMentListOverVo.setHighCaseNumberProportion((double) settleMentListOverVo.getHighCaseNumber() / settleMentListOverVo.getAllNumber());
        settleMentListOverVo.setNormalCaseNumber(settleMentListOverVo.getNormalCaseNumber() + normalFeeNumber);
        settleMentListOverVo.setNormalCaseNumberProportion((double) settleMentListOverVo.getNormalCaseNumber() / settleMentListOverVo.getAllNumber());
        settleMentListOverVo.setProblemNumber(settleMentListOverVo.getProblemNumber() + problemFeeNumber);
        settleMentListOverVo.setProblemNumberProportion((double) settleMentListOverVo.getProblemNumber() / settleMentListOverVo.getAllNumber());

    }

    @Override
    public HomePageDrgLotInfo isExist(List<HomePageDrgLotInfo> allHomePageDrgLotInfos, String admissionNo) {
        for (HomePageDrgLotInfo homePageDrgLotInfo : allHomePageDrgLotInfos) {
            if (homePageDrgLotInfo.getAdmissionNo().equals(admissionNo))
                return homePageDrgLotInfo;
        }
        return null;
    }

    @Override
    public void deleteHomePageDrgLotInfoByAdmission(String admissionNo) {
        homePageDrgLotInfoMapper.deleteHomePageDrgLotInfoByAdmission(admissionNo);
    }

    @Override
    public void addIncomes(HomePageDrgLotInfo homePageDrgLotInfo) {
        //添加Income 信息
        List<BigDecimal> incomes = medicalFeedbackService.calculateIncome(homePageDrgLotInfo.getSettleLevel(), homePageDrgLotInfo.getTotalAmount(), homePageDrgLotInfo.getAdmissionNo());
        homePageDrgLotInfo.setOldPoolOfIncome(incomes.get(0));
        homePageDrgLotInfo.setGroupPoolOfIncome(incomes.get(1));
        homePageDrgLotInfo.setPoolOfIncomeChange(incomes.get(2));
    }

    @Override
    public void selectOverView2(List<HomePageDrgLotInfo> homePageDrgLotInfos, SettleMentListOverVo settleMentListOverVo) {
        if (!ListUtil.isListEmpty(homePageDrgLotInfos)) {
            settleMentListOverVo.setAllNumber(settleMentListOverVo.getAllNumber() + homePageDrgLotInfos.size());
            //定义存储数据
            int HighFeeNumber = 0;
            int normalFeeNumber = 0;
            int problemFeeNumber = 0;
            int kongNumber = 0;
            for (HomePageDrgLotInfo homePage : homePageDrgLotInfos) {
                String diagType = homePage.getDiagType();
                if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                    HighFeeNumber++;
                } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                    normalFeeNumber++;
                } else if (BusiConstants.SETTLE_TYPE_GROUP_EMPTY.equals(homePage.getDiagType())) {
                    problemFeeNumber++;
                } else {
                    kongNumber++;
                }
            }
            //添加同比数据，同时加入drg部分的数量
            settleMentListOverVo.setHighCaseNumber(settleMentListOverVo.getHighCaseNumber() + HighFeeNumber);
            settleMentListOverVo.setHighCaseNumberProportion(NumberUtils.getFormatDouble(settleMentListOverVo.getHighCaseNumber() / settleMentListOverVo.getAllNumber()));
            settleMentListOverVo.setNormalCaseNumber(settleMentListOverVo.getNormalCaseNumber() + normalFeeNumber);
            settleMentListOverVo.setNormalCaseNumberProportion(NumberUtils.getFormatDouble(settleMentListOverVo.getNormalCaseNumber() / settleMentListOverVo.getAllNumber()));
            settleMentListOverVo.setProblemNumber(settleMentListOverVo.getProblemNumber() + problemFeeNumber);
            settleMentListOverVo.setProblemNumberProportion(NumberUtils.getFormatDouble(settleMentListOverVo.getProblemNumber() / settleMentListOverVo.getAllNumber()));
        }

    }

    @Override
    public void addIncomesInvokeUse(HomePageDrgLotInfo homePageDrgLotInfo, OriginGroupData originGroupData) {
        //添加Income 信息
        Long fundedIncomeAmountLong = originGroupData.getListFee().getFundedIncomeAmount();
        BigDecimal fundedIncomeAmount = NumberUtils.dealLongToDec(fundedIncomeAmountLong, 100);
        if (fundedIncomeAmount == null) {
            throw new RuntimeException("统筹费用不可为空");
        }

        List<BigDecimal> incomes = medicalFeedbackService.calculateIncomeInvokeUse(homePageDrgLotInfo.getSettleLevel(), homePageDrgLotInfo.getTotalAmount(), fundedIncomeAmount);
        homePageDrgLotInfo.setOldPoolOfIncome(incomes.get(0));
        homePageDrgLotInfo.setGroupPoolOfIncome(incomes.get(1));
        homePageDrgLotInfo.setPoolOfIncomeChange(incomes.get(2));
    }
}
