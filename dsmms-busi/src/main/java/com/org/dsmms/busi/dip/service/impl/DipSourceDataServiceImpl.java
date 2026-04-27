package com.org.dsmms.busi.dip.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.dip.mapper.DipSourceDataMapper;
import com.org.dsmms.busi.dip.domain.DipSourceData;
import com.org.dsmms.busi.dip.service.IDipSourceDataService;
import com.org.dsmms.common.core.text.Convert;

import javax.annotation.Resource;

/**
 * DIP分组案例数据Service业务层处理
 *
 * @author Captain
 * @date 2022-11-11
 */
@Service
public class DipSourceDataServiceImpl implements IDipSourceDataService {
    @Resource
    private DipSourceDataMapper dipSourceDataMapper;

    /**
     * 查询DIP分组案例数据
     *
     * @param dipSourceDataId DIP分组案例数据主键
     * @return DIP分组案例数据
     */
    @Override
    public DipSourceData selectDipSourceDataByDipSourceDataId(Long dipSourceDataId) {
        return dipSourceDataMapper.selectDipSourceDataByDipSourceDataId(dipSourceDataId);
    }

    /**
     * 查询DIP分组案例数据列表
     *
     * @param dipSourceData DIP分组案例数据
     * @return DIP分组案例数据
     */
    @Override
    public List<DipSourceData> selectDipSourceDataList(DipSourceData dipSourceData) {
        return dipSourceDataMapper.selectDipSourceDataList(dipSourceData);
    }

    /**
     * 新增DIP分组案例数据
     *
     * @param dipSourceData DIP分组案例数据
     * @return 结果
     */
    @Override
    public int insertDipSourceData(DipSourceData dipSourceData) {
        return dipSourceDataMapper.insertDipSourceData(dipSourceData);
    }

    /**
     * 修改DIP分组案例数据
     *
     * @param dipSourceData DIP分组案例数据
     * @return 结果
     */
    @Override
    public int updateDipSourceData(DipSourceData dipSourceData) {
        return dipSourceDataMapper.updateDipSourceData(dipSourceData);
    }

    /**
     * 批量删除DIP分组案例数据
     *
     * @param dipSourceDataIds 需要删除的DIP分组案例数据主键
     * @return 结果
     */
    @Override
    public int deleteDipSourceDataByDipSourceDataIds(String dipSourceDataIds) {
        return dipSourceDataMapper.deleteDipSourceDataByDipSourceDataIds(Convert.toStrArray(dipSourceDataIds));
    }

    /**
     * 删除DIP分组案例数据信息
     *
     * @param dipSourceDataId DIP分组案例数据主键
     * @return 结果
     */
    @Override
    public int deleteDipSourceDataByDipSourceDataId(Long dipSourceDataId) {
        return dipSourceDataMapper.deleteDipSourceDataByDipSourceDataId(dipSourceDataId);
    }

    @Override
    public String selectDipSourceDataBySerialNo(String serialNo, HomePageDipLotInfo homePageDipLotInfo) {
        DipSourceData dipSourceData = dipSourceDataMapper.selectBySerialNo(serialNo);
        //添加dip结果诊断和手术信息
        homePageDipLotInfo.setDiagCode(dipSourceData.getMainDiagCode());
        homePageDipLotInfo.setOperCode(dipSourceData.getOperCode1());
        homePageDipLotInfo.setPatientName(dipSourceData.getPatientName());
        homePageDipLotInfo.setPatientGender(dipSourceData.getPatientGender());
        //判断当前病人是否存在
        //取出病人的主治编码
        String mainDiagCode = dipSourceData.getMainDiagCode();
        if (StringUtils.isEmpty(mainDiagCode)) {
            return BusiConstants.SETTLE_TYPE_GROUP_NULL;
        }
        //截取主诊编码诊断亚目
        String mainDiagCodeSub = (mainDiagCode.contains(".") ? mainDiagCode.substring(0, 5) : mainDiagCode.substring(0, 4));
        //取出该病历所有的手术编码
        List<String> operationCodes = Stream.of(dipSourceData.getOperCode1(),
                dipSourceData.getOperCode2(),
                dipSourceData.getOperCode3(),
                dipSourceData.getOperCode4(),
                dipSourceData.getOperCode5(),
                dipSourceData.getOperCode6(),
                dipSourceData.getOperCode7(),
                dipSourceData.getOperCode8(),
                dipSourceData.getOperCode9(),
                dipSourceData.getOperCode10(),
                dipSourceData.getOperCode11(),
                dipSourceData.getOperCode12(),
                dipSourceData.getOperCode13()
        ).filter(StringUtils::isNotEmpty).filter(StringUtils::isNotNull).collect(Collectors.toList());
        //合并关键信息
        String patientInformationCode = mainDiagCodeSub;
        for (String operationCode : operationCodes) {
            patientInformationCode = patientInformationCode + "+" + operationCode;
        }
        return patientInformationCode;
    }


}
