package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.FuncTypeDictVo;
import com.org.dsmms.busi.common.domain.LocalDiseaseDict;
import com.org.dsmms.busi.common.mapper.LocalDiseaseDictMapper;
import com.org.dsmms.busi.common.service.IFuncTypeDictService;
import com.org.dsmms.busi.common.service.ILocalDiseaseDictService;
import com.org.dsmms.busi.common.vo.exc.LocalDiseaseDictExc;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 当地分组病种字典Service业务层处理
 *
 * @author Captain
 * @date 2022-11-20
 */
@Service
public class LocalDiseaseDictServiceImpl implements ILocalDiseaseDictService {
    @Autowired
    private LocalDiseaseDictMapper localDiseaseDictMapper;
    @Autowired
    private IFuncTypeDictService funcTypeDictService;
    @Value("${dsmms.profile}")
    private String profile;
    @Value("${dsmms.profileNew}")
    private String profileNew;

    /**
     * 查询当地分组病种字典
     *
     * @param localDiseaseDictId 当地分组病种字典主键
     * @return 当地分组病种字典
     */
    @Override
    public LocalDiseaseDict selectLocalDiseaseDictByLocalDiseaseDictId(Long localDiseaseDictId) {
        return localDiseaseDictMapper.selectLocalDiseaseDictByLocalDiseaseDictId(localDiseaseDictId);
    }

    /**
     * 查询当地分组病种字典列表
     *
     * @param localDiseaseDict 当地分组病种字典
     * @return 当地分组病种字典
     */
    @Override
    public List<LocalDiseaseDict> selectLocalDiseaseDictList(LocalDiseaseDict localDiseaseDict) {
        return localDiseaseDictMapper.selectLocalDiseaseDictList(localDiseaseDict);
    }

    /**
     * 新增当地分组病种字典
     *
     * @param localDiseaseDict 当地分组病种字典
     * @return 结果
     */
    @Override
    public int insertLocalDiseaseDict(LocalDiseaseDict localDiseaseDict) {
        return localDiseaseDictMapper.insertLocalDiseaseDict(localDiseaseDict);
    }

    /**
     * 修改当地分组病种字典
     *
     * @param localDiseaseDict 当地分组病种字典
     * @return 结果
     */
    @Override
    public int updateLocalDiseaseDict(LocalDiseaseDict localDiseaseDict) {
        return localDiseaseDictMapper.updateLocalDiseaseDict(localDiseaseDict);
    }

    /**
     * 批量删除当地分组病种字典
     *
     * @param localDiseaseDictIds 需要删除的当地分组病种字典主键
     * @return 结果
     */
    @Override
    public int deleteLocalDiseaseDictByLocalDiseaseDictIds(String localDiseaseDictIds) {
        return localDiseaseDictMapper.deleteLocalDiseaseDictByLocalDiseaseDictIds(Convert.toStrArray(localDiseaseDictIds));
    }

    /**
     * 删除当地分组病种字典信息
     *
     * @param localDiseaseDictId 当地分组病种字典主键
     * @return 结果
     */
    @Override
    public int deleteLocalDiseaseDictByLocalDiseaseDictId(Long localDiseaseDictId) {
        return localDiseaseDictMapper.deleteLocalDiseaseDictByLocalDiseaseDictId(localDiseaseDictId);
    }

    @Override
    public int insertLocalDiseaseDicts(List<LocalDiseaseDict> localDiseaseDicts) {
        return localDiseaseDictMapper.insertLocalDiseaseDicts(localDiseaseDicts);
    }

    @Override
    public List<LocalDiseaseDict> selectLocalDiseaseDictListByCondition(String yearVersion, String dipDiseCode, String settleCode) {
        return localDiseaseDictMapper.selectLocalDiseaseDictListByCondition(yearVersion, dipDiseCode, settleCode);
    }

    @Override
    public List<LocalDiseaseDictExc> exceptRemark(List<LocalDiseaseDict> localDiseaseDicts) {

        List<LocalDiseaseDictExc> localDiseaseDictExcs = new ArrayList<>();
        if (localDiseaseDicts.size() > 0) {
            for (LocalDiseaseDict localDiseaseDict : localDiseaseDicts) {
                LocalDiseaseDictExc localDiseaseDictExc = new LocalDiseaseDictExc();
                BeanUtils.copyProperties(localDiseaseDict, localDiseaseDictExc);
                localDiseaseDictExcs.add(localDiseaseDictExc);
            }
        }
        return localDiseaseDictExcs;
    }

    @Override
    @Transactional
    public void uploadLocalDiseaseDict(String url) {
        if (ShiroUtils.getIp() != null) {
            profileNew = CommonUtils.getLocation();
        }
        String urlNew = url.replace(profileNew, profile);
        List<LocalDiseaseDict> LocalDiseaseDicts = new ArrayList<>();
        InputStream is = null;
        try {
            is = new FileInputStream(new File(urlNew));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        ExcelUtil<LocalDiseaseDict> util = new ExcelUtil<LocalDiseaseDict>(LocalDiseaseDict.class);
        try {
            LocalDiseaseDicts = util.importExcel(is);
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

        for (LocalDiseaseDict localDiseaseDict : LocalDiseaseDicts) {
            if ("请删除模板数据后使用".equals(localDiseaseDict.getDipDiseCode())) {
                throw new RuntimeException("请删除模板后使用");
            }
            //添加类型数据
            localDiseaseDict.setDataType(localDiseaseDict.getSettleName());
            //添加基金和结算方式code
            insertLocalDiseaseDictSettleCode(localDiseaseDict);
            //添加基金代码
            List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());
            for (FuncTypeDictVo funcTypeDictVo : funcTypeDictVos) {
                if (funcTypeDictVo.getFundTypeName().equals(localDiseaseDict.getPayMethodName())) {
                    localDiseaseDict.setPayMethodCode(funcTypeDictVo.getFundTypeCode());
                }
            }
            localDiseaseDict.setStatusCd(1000);
            //添加数据版本
        }

        //todo 导入校验打开
        judgeByNull(LocalDiseaseDicts);
        //执行批量导入
        if (LocalDiseaseDicts.size() > 0) {
            insertLocalDiseaseDicts(LocalDiseaseDicts);
        }
    }

    @Override
    public LocalDiseaseDict selectLocalDiseaseDictByDataType(String dipDiseCode, String settleName, String status) {
        LocalDiseaseDict localDiseaseDict = new LocalDiseaseDict();
        localDiseaseDict.setDataType(settleName);
        localDiseaseDict.setStatusCd(Integer.valueOf(status));
        //处理dip结果数据(:后为空添加0)
        if (BusiConstants.SETTLE_CODE_DIPS_NAME.equals(settleName)) {
            String[] splits = dipDiseCode.split(":");
            if (splits.length == 1) {
                dipDiseCode = dipDiseCode + "0";
            }
        }
        localDiseaseDict.setDipDiseCode(dipDiseCode);
        List<LocalDiseaseDict> localDiseaseDicts = selectLocalDiseaseDictList(localDiseaseDict);
        if (localDiseaseDicts.size() == 0) {
            return null;
            //  throw new RuntimeException(dipDiseCode + "[" + settleName + "]" + "未找到");
        }
        return localDiseaseDicts.get(0);
    }

    @Override
    public LocalDiseaseDict selectLocalDiseaseDictByDataType2(String dipDiseCode, String funcTypeDictCode, String funcTypeDictName, String settleCode, String settleName, String status) {
        LocalDiseaseDict localDiseaseDict = new LocalDiseaseDict();
        if (StringUtils.isNotEmpty(funcTypeDictCode)) {
            localDiseaseDict.setPayMethodCode(funcTypeDictCode);
        }
        if (StringUtils.isNotEmpty(funcTypeDictName)) {
            localDiseaseDict.setPayMethodCode(funcTypeDictName);
        }
        if (StringUtils.isNotEmpty(settleCode)) {
            localDiseaseDict.setSettleCode(settleCode);
        }
        if (StringUtils.isNotEmpty(settleName)) {
            localDiseaseDict.setSettleName(settleName);
            localDiseaseDict.setDataType(settleName);
        }
        localDiseaseDict.setStatusCd(Integer.valueOf(status));
        //处理dip结果数据(:后为空添加0)
        if (BusiConstants.SETTLE_CODE_DIPS_NAME.equals(settleName)) {
            String[] splits = dipDiseCode.split(":");
            if (splits.length == 1) {
                dipDiseCode = dipDiseCode + "0";
            }
        }
        localDiseaseDict.setDipDiseCode(dipDiseCode);
        List<LocalDiseaseDict> localDiseaseDicts = selectLocalDiseaseDictList(localDiseaseDict);
        if (localDiseaseDicts.size() == 0) {
            throw new RuntimeException("[" + dipDiseCode + "]" + "[" + settleName + "]" + "[" + funcTypeDictName + "]" + "未找到");
        }
        return localDiseaseDicts.get(0);
    }

    @Override
    public void uploadLocalDiseaseDict2(MultipartFile file) {

        List<LocalDiseaseDict> LocalDiseaseDicts = new ArrayList<>();
        InputStream is = null;
        try {
            is = file.getInputStream();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ExcelUtil<LocalDiseaseDict> util = new ExcelUtil<LocalDiseaseDict>(LocalDiseaseDict.class);
        try {
            LocalDiseaseDicts = util.importExcel(is);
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

        for (LocalDiseaseDict localDiseaseDict : LocalDiseaseDicts) {
            if ("请删除模板数据后使用".equals(localDiseaseDict.getDipDiseCode())) {
                throw new RuntimeException("请删除模板后使用");
            }
            //添加类型数据
            localDiseaseDict.setDataType(localDiseaseDict.getSettleName());
            //添加基金和结算方式code
            insertLocalDiseaseDictSettleCode(localDiseaseDict);
            //添加基金代码
            List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());
            for (FuncTypeDictVo funcTypeDictVo : funcTypeDictVos) {
                if (funcTypeDictVo.getFundTypeName().equals(localDiseaseDict.getPayMethodName())) {
                    localDiseaseDict.setPayMethodCode(funcTypeDictVo.getFundTypeCode());
                }
            }
            localDiseaseDict.setStatusCd(1000);
            //添加数据版本
        }

        //todo 导入校验打开
        judgeByNull(LocalDiseaseDicts);
        //执行批量导入
        if (LocalDiseaseDicts.size() > 0) {
            insertLocalDiseaseDicts(LocalDiseaseDicts);
        }
    }

    private void judgeByNull(List<LocalDiseaseDict> localDiseaseDicts) {
        List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());

        for (LocalDiseaseDict localDiseaseDict : localDiseaseDicts) {
//            if (StringUtils.isEmpty(localDiseaseDict.getSerialNo())) {
//                throw new RuntimeException("序号为空");
//            }
            if (StringUtils.isEmpty(localDiseaseDict.getYearVersion())) {
                throw new RuntimeException("年度为空");
            }
            if (StringUtils.isEmpty(localDiseaseDict.getPayMethodName())) {
                throw new RuntimeException("基金类型为空");
            }
            //添加基金代码
            for (FuncTypeDictVo funcTypeDictVo : funcTypeDictVos) {
                if (funcTypeDictVo.getFundTypeName().equals(localDiseaseDict.getPayMethodName())) {
                    localDiseaseDict.setPayMethodCode(funcTypeDictVo.getFundTypeCode());
                }
            }
            if (StringUtils.isEmpty(localDiseaseDict.getPayMethodCode())) {
                throw new RuntimeException("未找到[" + localDiseaseDict.getPayMethodName() + "]基金类型");
            }
            if (StringUtils.isEmpty(localDiseaseDict.getSettleName())) {
                throw new RuntimeException("结算方式为空");
            }
            //添加结算方式code
            this.insertLocalDiseaseDictSettleCode(localDiseaseDict);

            if (StringUtils.isEmpty(localDiseaseDict.getDataVersion())) {
                throw new RuntimeException("版本为空");
            }
            if (StringUtils.isEmpty(localDiseaseDict.getDzTypeName())) {
                throw new RuntimeException("病种类型为空");
            }
            String dataType = localDiseaseDict.getDataType();
            if ("DIP分值法".equals(dataType)) {
                if (StringUtils.isEmpty(String.valueOf(localDiseaseDict.getCalcWeight()))) {
                    throw new RuntimeException("病种分值为空或不为数字类型");
                }
            }
            if ("DRG点数法".equals(dataType))
                if (StringUtils.isEmpty(String.valueOf(localDiseaseDict.getBasisPoint()))) {
                    throw new RuntimeException("基准点数为空或不为数字类型");
                }
            if ("DRG权重法".equals(dataType)) {
                if (StringUtils.isEmpty(String.valueOf(localDiseaseDict.getDzWeight()))) {
                    throw new RuntimeException("病种权重为空或不为数字类型");
                }
            }
            if (StringUtils.isEmpty(localDiseaseDict.getDipDiseCode())) {
                throw new RuntimeException("入组编码为空");
            }
            if (StringUtils.isEmpty(localDiseaseDict.getDipDiseName())) {
                throw new RuntimeException("入组名称为空");
            }
            if (StringUtils.isEmpty(String.valueOf(localDiseaseDict.getPayLevel()))) {
                throw new RuntimeException("支付标准为空或者不为数字类型");
            }
            if (StringUtils.isEmpty(String.valueOf(localDiseaseDict.getDiffRatio()))) {
                throw new RuntimeException("差异调整系数为空或者不为数字类型");
            }
            if (StringUtils.isEmpty(String.valueOf(localDiseaseDict.getTopRateLevel()))) {
                throw new RuntimeException("高倍率线为空或者不为数字类型");
            }
            if (StringUtils.isEmpty(String.valueOf(localDiseaseDict.getBottomRateLevel()))) {
                throw new RuntimeException("低倍率线为空或者不为数字类型");
            }
            if (StringUtils.isEmpty(String.valueOf(localDiseaseDict.getHospDayAv()))) {
                throw new RuntimeException("平均住院日或者不为数字类型");
            }
            if (StringUtils.isEmpty(localDiseaseDict.getRiskLevelName())) {
                throw new RuntimeException("风险等级为空");
            }

        }
    }

    private void insertLocalDiseaseDictSettleCode(LocalDiseaseDict localDiseaseDict) {
        String settleName = localDiseaseDict.getSettleName();
        if (BusiConstants.SETTLE_CODE_DIPS_NAME.equals(settleName)) {
            localDiseaseDict.setSettleCode(BusiConstants.SETTLE_CODE_DIPS);
        } else if (BusiConstants.SETTLE_CODE_DRGW_NAME.equals(settleName)) {
            localDiseaseDict.setSettleCode(BusiConstants.SETTLE_CODE_DRGW);
        } else if (BusiConstants.SETTLE_CODE_DRGC_NAME.equals(settleName)) {
            localDiseaseDict.setSettleCode(BusiConstants.SETTLE_CODE_DRGC);
        } else {
            throw new RuntimeException("未找到[" + localDiseaseDict.getSettleName() + "]结算方式");
        }

    }

}
