package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.*;
import com.org.dsmms.busi.common.mapper.GrouperCalcInfoMapper;
import com.org.dsmms.busi.common.service.*;
import com.org.dsmms.busi.common.vo.exc.GrouperCalcInfoExc;
import com.org.dsmms.busi.common.vo.exc.GrouperCalcInfoExcVo;
import com.org.dsmms.busi.common.vo.exc.GrouperCalcRelsExc;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 分组类型计算配置Service业务层处理
 *
 * @author Captain
 * @date 2022-11-23
 */
@Service
public class GrouperCalcInfoServiceImpl implements IGrouperCalcInfoService {
    @Autowired
    private GrouperCalcInfoMapper grouperCalcInfoMapper;
    @Autowired
    private ISettleDictService settleDictService;
    @Autowired
    private ISettleGrouperRelService settleGrouperRelService;
    @Autowired
    private IGrouperCalcRelsService grouperCalcRelsService;
    @Autowired
    private IGroupActualDiseaseService groupActualDiseaseService;
    @Value("${dsmms.profile}")
    private String profile;
    @Value("${dsmms.profileNew}")
    private String profileNew;

    /**
     * 查询分组类型计算配置
     *
     * @param grouperCalcInfoId 分组类型计算配置主键
     * @return 分组类型计算配置
     */
    @Override
    public GrouperCalcInfo selectGrouperCalcInfoByGrouperCalcInfoId(Long grouperCalcInfoId) {
        return grouperCalcInfoMapper.selectGrouperCalcInfoByGrouperCalcInfoId(grouperCalcInfoId);
    }

    /**
     * 查询分组类型计算配置列表
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 分组类型计算配置
     */
    @Override
    public List<GrouperCalcInfo> selectGrouperCalcInfoList(GrouperCalcInfo grouperCalcInfo) {
        return grouperCalcInfoMapper.selectGrouperCalcInfoList(grouperCalcInfo);
    }

    /**
     * 新增分组类型计算配置
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 结果
     */
    @Override
    public int insertGrouperCalcInfo(GrouperCalcInfo grouperCalcInfo) {
        return grouperCalcInfoMapper.insertGrouperCalcInfo(grouperCalcInfo);
    }

    /**
     * 修改分组类型计算配置
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 结果
     */
    @Override
    public int updateGrouperCalcInfo(GrouperCalcInfo grouperCalcInfo) {
        return grouperCalcInfoMapper.updateGrouperCalcInfo(grouperCalcInfo);
    }

    /**
     * 批量删除分组类型计算配置
     *
     * @param grouperCalcInfoIds 需要删除的分组类型计算配置主键
     * @return 结果
     */
    @Override
    public int deleteGrouperCalcInfoByGrouperCalcInfoIds(String grouperCalcInfoIds) {
        return grouperCalcInfoMapper.deleteGrouperCalcInfoByGrouperCalcInfoIds(Convert.toStrArray(grouperCalcInfoIds));
    }

    /**
     * 删除分组类型计算配置信息
     *
     * @param grouperCalcInfoId 分组类型计算配置主键
     * @return 结果
     */
    @Override
    public int deleteGrouperCalcInfoByGrouperCalcInfoId(Long grouperCalcInfoId) {
        return grouperCalcInfoMapper.deleteGrouperCalcInfoByGrouperCalcInfoId(grouperCalcInfoId);
    }

    @Override
    public List<GrouperCalcInfo> selectGrouperCalcInfoByGrouperDictId(Long grouperDictId) {
        List<GrouperCalcInfo> grouperCalcInfo = grouperCalcInfoMapper.selectGrouperCalcInfoByGrouperDictId(grouperDictId);
        return grouperCalcInfo;
    }

    @Override
    public GrouperCalcInfo selectGrouperCalcInfoByGrouperDictCode(String grouperDictCode) {
        GrouperCalcInfo grouperCalcInfo = new GrouperCalcInfo();
        grouperCalcInfo.setGrouperDictCode(grouperDictCode);
        List<GrouperCalcInfo> grouperCalcInfos = grouperCalcInfoMapper.selectGrouperCalcInfoList(grouperCalcInfo);
        return grouperCalcInfos.get(0);
    }

    @Override
    public List<GrouperCalcInfo> selectGroupBySettleCode(String settleCode) {
        return grouperCalcInfoMapper.selectGroupBySettleCode(settleCode);
    }

    @Override
    public GrouperCalcInfoVo selectGrouperCalcInfoListBySettleDictCode(String settleDictCode) {
        //通过结算方式Code 查询结算方式id
        SettleDict settleDict = new SettleDict();
        settleDict.setSettleCode(settleDictCode);
        List<SettleDict> settleDicts = settleDictService.selectSettleDictList(settleDict);
        //通过SettleId查询到grouperId
        Long settleDictId = settleDicts.get(0).getSettleDictId();
        SettleGrouperRel settleGrouperRel = new SettleGrouperRel();
        settleGrouperRel.setSettleDictId(settleDictId);
        List<SettleGrouperRel> settleGrouperRels = settleGrouperRelService.selectSettleGrouperRelList(settleGrouperRel);
        Long grouperDictId = settleGrouperRels.get(0).getGrouperDictId();
        //通过grouperDictId查询分组类型配置
        GrouperCalcInfo grouperCalcInfo = new GrouperCalcInfo();
        grouperCalcInfo.setGrouperDictId(grouperDictId);
        List<GrouperCalcInfo> grouperCalcInfos = grouperCalcInfoMapper.selectGrouperCalcInfoList(grouperCalcInfo);
        GrouperCalcInfoVo grouperCalcInfoVo = new GrouperCalcInfoVo();
        grouperCalcInfoVo.setSettleCode(settleDictCode);
        for (GrouperCalcInfo grouperCalcInfo1 : grouperCalcInfos) {
            GrouperCalcRels grouperCalcRels = new GrouperCalcRels();
            grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo1.getGrouperCalcInfoId());
            grouperCalcInfo1.setGrouperCalcRels(grouperCalcRelsService.selectGrouperCalcRelsList(grouperCalcRels));
            if ("high".equals(grouperCalcInfo1.getGrouperDictCode())) {
                grouperCalcInfoVo.setGrouperCalcHigh(grouperCalcInfo1);
            } else if ("low".equals(grouperCalcInfo1.getGrouperDictCode())) {
                grouperCalcInfoVo.setGrouperCalcLow(grouperCalcInfo1);
            } else if ("normal".equals(grouperCalcInfo1.getGrouperDictCode())) {
                grouperCalcInfoVo.setGrouperCalcNormal(grouperCalcInfo1);
            }
        }
        return grouperCalcInfoVo;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = RuntimeException.class)
    @Override
    public void updateGrouperCalcInfoByGrouperCalcInfoVo(GrouperCalcInfoVo grouperCalcInfoVo) {
        //通过结算方式Code 查询结算方式id
        SettleDict settleDict = new SettleDict();
        settleDict.setSettleCode(grouperCalcInfoVo.getSettleCode());
        List<SettleDict> settleDicts = settleDictService.selectSettleDictList(settleDict);
        //通过SettleId查询到grouperId
        Long settleDictId = settleDicts.get(0).getSettleDictId();
        SettleGrouperRel settleGrouperRel1 = new SettleGrouperRel();
        settleGrouperRel1.setSettleDictId(settleDictId);
        List<SettleGrouperRel> settleGrouperRels = settleGrouperRelService.selectSettleGrouperRelList(settleGrouperRel1);
        List<Long> grouperIds = settleGrouperRels.stream().map(SettleGrouperRel::getGrouperDictId).collect(Collectors.toList());
        //通过grouperId查找到grouperCalInfo
        List<GrouperCalcInfo> grouperCalcInfos1 = new ArrayList<>();
        for (Long grouperId : grouperIds) {
            grouperCalcInfos1.addAll(grouperCalcInfoMapper.selectGrouperCalcInfoByGrouperDictId(grouperId));
        }
        //为保持代码不动，重新将高、正常、低放在一起
        List<GrouperCalcInfo> grouperCalcInfos = new ArrayList<>();
        grouperCalcInfos.add(grouperCalcInfoVo.getGrouperCalcHigh());
        grouperCalcInfos.add(grouperCalcInfoVo.getGrouperCalcNormal());
        grouperCalcInfos.add(grouperCalcInfoVo.getGrouperCalcLow());
//        if (!"DIPScore".equals(grouperCalcInfoVo.getSettleCode())) {
        changeGrouperCalRelsHighSort(grouperCalcInfos);
        //}
        //校验传递过来的数据
        grouperCalcRelsService.checkGrouperCalcInfo(grouperCalcInfos, grouperCalcInfoVo.getSettleCode());
        //删除原有分组类型配置明细
        for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos1) {
            grouperCalcRelsService.deleteGrouperCalcRelsByGrouperCalInfoId(grouperCalcInfo.getGrouperCalcInfoId());
        }
        //删除原有分组类型配置
        grouperCalcInfoMapper.deleteGrouperCalcInfoByGrouperIds(grouperIds);
        //添加分组类型配置

        //高倍率排序
        for (int i = 0; i < grouperIds.size(); i++) {
            for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
                //添加分组器id
                grouperCalcInfo.setGrouperDictId(grouperIds.get(i));
                grouperCalcInfoMapper.insertGrouperCalcInfo(grouperCalcInfo);
                //添加高倍率配置
                if (grouperCalcInfo.getGrouperDictName().equals("高倍率设置")) {
                    for (GrouperCalcRels grouperCalcRels : grouperCalcInfo.getGrouperCalcRels()) {
                        grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                        grouperCalcRelsService.insertGrouperCalcRels(grouperCalcRels);
                    }
                }
                //添加正常倍率配置
                if (grouperCalcInfo.getGrouperDictName().equals("正常倍率设置")) {
                    for (GrouperCalcRels grouperCalcRels : grouperCalcInfo.getGrouperCalcRels()) {
                        grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                        grouperCalcRelsService.insertGrouperCalcRels(grouperCalcRels);
                    }
                }
                //添加低倍率配置
                if (grouperCalcInfo.getGrouperDictName().equals("低倍率设置")) {
                    for (GrouperCalcRels grouperCalcRels : grouperCalcInfo.getGrouperCalcRels()) {
                        grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                        grouperCalcRelsService.insertGrouperCalcRels(grouperCalcRels);
                    }
                }
                //添加
            }
        }

    }

    @Override
    public GrouperCalcInfoExcVo exceptRemark(GrouperCalcInfoVo grouperCalcInfoVo) {
        GrouperCalcInfoExcVo grouperCalcInfoExcVo = new GrouperCalcInfoExcVo();
        BeanUtils.copyProperties(grouperCalcInfoVo, grouperCalcInfoExcVo);
        //高倍率
        if (grouperCalcInfoVo.getGrouperCalcHigh() != null) {
            GrouperCalcInfo grouperCalcInfoHigh = grouperCalcInfoVo.getGrouperCalcHigh();
            GrouperCalcInfoExc grouperCalcInfoExcHigh = new GrouperCalcInfoExc();
            BeanUtils.copyProperties(grouperCalcInfoHigh, grouperCalcInfoExcHigh);
            List<GrouperCalcRels> grouperCalcRelss = new ArrayList<>();
            if (grouperCalcInfoHigh.getGrouperCalcRels().size() > 0) {
                grouperCalcRelss.addAll(grouperCalcInfoHigh.getGrouperCalcRels());
                grouperCalcInfoExcHigh.setGrouperCalcRels(grouperCalcRelss);
            }
            grouperCalcInfoExcVo.setGrouperCalcHigh(grouperCalcInfoHigh);
        }
        //normal
        if (grouperCalcInfoVo.getGrouperCalcNormal() != null) {
            GrouperCalcInfo grouperCalcInfoNormal = grouperCalcInfoVo.getGrouperCalcNormal();
            GrouperCalcInfoExc grouperCalcInfoExcNormal = new GrouperCalcInfoExc();
            List<GrouperCalcRels> grouperCalcRelss = new ArrayList<>();
            BeanUtils.copyProperties(grouperCalcInfoNormal, grouperCalcInfoExcNormal);
            if (grouperCalcInfoNormal.getGrouperCalcRels().size() > 0) {
                grouperCalcRelss.addAll(grouperCalcInfoNormal.getGrouperCalcRels());
                grouperCalcInfoExcNormal.setGrouperCalcRels(grouperCalcRelss);
            }
            grouperCalcInfoExcVo.setGrouperCalcNormal(grouperCalcInfoNormal);
        }
        //low
        if (grouperCalcInfoVo.getGrouperCalcLow() != null) {
            GrouperCalcInfo grouperCalcInfoLow = grouperCalcInfoVo.getGrouperCalcLow();
            GrouperCalcInfoExc grouperCalcInfoExcLow = new GrouperCalcInfoExc();
            List<GrouperCalcRels> grouperCalcRelss = new ArrayList<>();
            BeanUtils.copyProperties(grouperCalcInfoLow, grouperCalcInfoExcLow);
            if (grouperCalcInfoLow.getGrouperCalcRels().size() > 0) {
                grouperCalcRelss.addAll(grouperCalcInfoLow.getGrouperCalcRels());
                grouperCalcInfoExcLow.setGrouperCalcRels(grouperCalcRelss);
            }
            grouperCalcInfoExcVo.setGrouperCalcLow(grouperCalcInfoLow);
        }
        return grouperCalcInfoExcVo;
    }

    @Override
    @Transactional
    public void uploadGrouperCalcInfos(String url) {
        if (ShiroUtils.getIp() != null) {
            profileNew = CommonUtils.getLocation();
        }
        String urlNew = url.replace(profileNew, profile);
        List<GroupActualDisease> groupActualDiseases = new ArrayList<>();
        InputStream is = null;
        try {
            is = new FileInputStream(new File(urlNew));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        ExcelUtil<GroupActualDisease> util = new ExcelUtil<GroupActualDisease>(GroupActualDisease.class);
        try {
            groupActualDiseases = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                FileUtils.deleteFile(urlNew);
            }
        }
//获取结算方式
        List<SettleDict> settleDicts = settleDictService.selectSettleDictList(new SettleDict());

        for (GroupActualDisease groupActualDisease : groupActualDiseases) {
            //添加结算方式数据
            String settleName = groupActualDisease.getSettleName();
            if (StringUtils.isEmpty(groupActualDisease.getGroupDiseCode())) {
                throw new RuntimeException("病种编码不能为空");
            }
            if (StringUtils.isEmpty(groupActualDisease.getGroupDiseName())) {
                throw new RuntimeException("病种名称不能为空");
            }
            if (StringUtils.isEmpty(settleName)) {
                throw new RuntimeException(groupActualDisease.getGroupDiseName() + "结算方式不能为空");
            }
            for (SettleDict settleDict : settleDicts) {
                if (settleName.equals(settleDict.getSettleName())) {
                    groupActualDisease.setSettleCode(settleDict.getSettleCode());
                    groupActualDisease.setSettleDictId(settleDict.getSettleDictId());
                    break;
                }
            }
        }
        for (GroupActualDisease groupActualDisease : groupActualDiseases) {
            groupActualDiseaseService.insertGroupActualDisease(groupActualDisease);
        }
    }

    @Override
    public void uploadGrouperCalcInfos2(MultipartFile file) {
        List<GroupActualDisease> groupActualDiseases = new ArrayList<>();
        InputStream is = null;
        try {
            is = file.getInputStream();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ExcelUtil<GroupActualDisease> util = new ExcelUtil<GroupActualDisease>(GroupActualDisease.class);
        try {
            groupActualDiseases = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
            }
        }
//获取结算方式
        List<SettleDict> settleDicts = settleDictService.selectSettleDictList(new SettleDict());

        for (GroupActualDisease groupActualDisease : groupActualDiseases) {
            //添加结算方式数据
            String settleName = groupActualDisease.getSettleName();
            if (StringUtils.isEmpty(groupActualDisease.getGroupDiseCode())) {
                throw new RuntimeException("病种编码不能为空");
            }
            if (StringUtils.isEmpty(groupActualDisease.getGroupDiseName())) {
                throw new RuntimeException("病种名称不能为空");
            }
            if (StringUtils.isEmpty(settleName)) {
                throw new RuntimeException(groupActualDisease.getGroupDiseName() + "结算方式不能为空");
            }
            for (SettleDict settleDict : settleDicts) {
                if (settleName.equals(settleDict.getSettleName())) {
                    groupActualDisease.setSettleCode(settleDict.getSettleCode());
                    groupActualDisease.setSettleDictId(settleDict.getSettleDictId());
                    break;
                }
            }
        }
        for (GroupActualDisease groupActualDisease : groupActualDiseases) {
            groupActualDiseaseService.insertGroupActualDisease(groupActualDisease);
        }
    }

    /*分组排序*/
    private void changeGrouperCalRelsHighSort(List<GrouperCalcInfo> grouperCalcInfos) {
        for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
            List<GrouperCalcRels> grouperCalcRelsNew = new ArrayList<>();
            if (grouperCalcInfo.getGrouperDictName().equals("高倍率设置") || grouperCalcInfo.getGrouperDictName().equals("低倍率设置")) {
                //获取到高倍率组
                List<GrouperCalcRels> grouperCalcRels = grouperCalcInfo.getGrouperCalcRels();
                int size = grouperCalcRels.size();
                for (int m = 0; m < size; m++) {
                    double min = 10000;
                    int location = 0;
                    for (int n = 0; n < grouperCalcRels.size(); n++) {
                        double lowerNumber = judgeByGreaterThan(grouperCalcRels.get(n));
                        if (lowerNumber < min) {
                            min = lowerNumber;
                            location = n;
                        }
                    }
                    grouperCalcRels.get(location).setRelSort(Long.parseLong(String.valueOf(grouperCalcRelsNew.size() + 1)));
                    grouperCalcRelsNew.add(grouperCalcRels.get(location));
                    grouperCalcRels.remove(location);
                }
                //添加排序后结果
                grouperCalcInfo.setGrouperCalcRels(grouperCalcRelsNew);
            }
        }
    }

    private double judgeByGreaterThan(GrouperCalcRels grouperCalcRels) {
        String headCatMultRelType = grouperCalcRels.getHeadCatMultRelType();
        String tailCatMultRelType = grouperCalcRels.getTailCatMultRelType();

        if ("大于".equals(headCatMultRelType) || "大于等于".equals(headCatMultRelType)) {
            if (StringUtils.isEmpty(grouperCalcRels.getHeadCatMult())) {
                return Double.parseDouble(grouperCalcRels.getHeadCatMult());
            }
        } else if ("大于".equals(tailCatMultRelType) || "大于等于".equals(tailCatMultRelType)) {
            if (StringUtils.isEmpty(grouperCalcRels.getTailCatMult())) {
                return Double.parseDouble(grouperCalcRels.getTailCatMult());
            }
        } else {
            return 0;
        }
        return 0;
    }

}
