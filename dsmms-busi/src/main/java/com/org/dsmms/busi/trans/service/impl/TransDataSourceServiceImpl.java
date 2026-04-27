package com.org.dsmms.busi.trans.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.attr.domain.AttrValue;
import com.org.dsmms.busi.attr.mapper.AttrValueMapper;
import com.org.dsmms.busi.common.domain.SysJobBusi;
import com.org.dsmms.busi.common.service.ISysJobBusiService;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.homepage.mapper.*;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisesService;
import com.org.dsmms.busi.homepage.service.IListFeesService;
import com.org.dsmms.busi.homepage.service.IMdedrecordsIcuService;
import com.org.dsmms.busi.homepage.service.IQueryMedicalService;
import com.org.dsmms.busi.kc.domain.*;
import com.org.dsmms.busi.kc.mapper.Kc21Mapper;
import com.org.dsmms.busi.kc.mapper.Kc22Mapper;
import com.org.dsmms.busi.kc.mapper.Kc24Mapper;
import com.org.dsmms.busi.kc.service.*;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.mapper.MdedrecordsInfoMapper;
import com.org.dsmms.busi.settl.mapper.PatientInfoMapper;
import com.org.dsmms.busi.trans.ExcelColName;
import com.org.dsmms.busi.trans.domain.*;
import com.org.dsmms.busi.trans.mapper.*;
import com.org.dsmms.busi.trans.service.ITransDataSourceService;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.common.core.domain.BaseEntity;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.system.service.ISysDeptService;
import io.swagger.models.auth.In;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import sun.nio.cs.FastCharsetProvider;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.*;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * 导入数据预处理主Service业务层处理
 *
 * @author Captain
 * @date 2023-01-01
 */
@Service
public class TransDataSourceServiceImpl implements ITransDataSourceService {
    @Autowired
    private TransDataSourceMapper transDataSourceMapper;

    @Autowired
    private TransDataSourceExtendStMapper traDataSouExtStDao;

    @Autowired
    private TransDataSourceExtendMapper traDataSouExtDao;
    @Autowired
    private TransDataSourceExtendHisMapper traDataSouExtHisDao;

    @Autowired
    private TransDataSourceExtendRdMapper transDataSourceExtendRdMapper;

    @Autowired
    private TransDataSourceExtendNdMapper transDataSourceExtendNdMapper;

    @Autowired
    private TransDataSourceHisMapper transDataSourceHisDao;

    @Autowired
    private AttrValueMapper attrValueDao;

    @Autowired
    private PatientInfoMapper patientInfoDao;

    @Autowired
    private MedicalHomePageMapper medicalHomePageDao;

    @Autowired
    private HomepageDiagnosisExtendMapper homepageDiagnosisExtendDao;

    @Autowired
    private ListFeeMapper listFeeDao;

    @Autowired
    private ListFeeExtMapper listFeeExtDao;

    @Autowired
    private ListOperationDetailMapper listOperationDetailDao;

    @Autowired
    private ListOperationMapper listOperationDao;

    @Autowired
    private MdedrecordsBabyInfoMapper babyInfoDao;

    @Autowired
    private MdedrecordsBrainInjuryMapper brainInjuryDao;

    @Autowired
    private MdedrecordsDischargeMapper dischargeDao;

    @Autowired
    private MdedrecordsNursingDayMapper nursingDayDao;

    @Autowired
    private MdedrecordsVentMapper ventDao;

    @Autowired
    private MedIaaaDxDictMapper medDxDictDao;
    @Autowired
    private MedIaaaOperDictMapper medOperDictDao;
    @Autowired
    private MedrecordQualityMapper medrecordQualityDao;
    @Autowired
    private MdedrecordsInfoMapper mdedrecordsInfoDao;
    @Autowired
    private HomepageDiagnosisMapper homepageDiagnosisDao;
    @Autowired
    private MedrecordDoctorInfoMapper medrecordDoctorInfoDao;
    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    private MedrecordInhospInfoMapper medrecordInhospInfoDao;
    @Autowired
    private Kc21Mapper kc21Dao;
    @Autowired
    private Kc22Mapper kc22Dao;
    @Autowired
    private Kc24Mapper kc24Dao;
    @Autowired
    private ListFeeAttrMapper listFeeAttrDao;
    @Autowired
    private MedicalHomePageAttrMapper medicalHomePageAttrDao;
    @Autowired
    private ISysJobBusiService sysJobBusiService;
    @Autowired
    private MdedrecordsIcuMapper icuDao;
    @Autowired
    private MdedrecordsBooldMapper booldDao;
    @Autowired
    private IListFeesService listFeesService;
    @Autowired
    private IHomepageDiagnosisesService homepageDiagnosisesService;
    @Autowired
    private IQueryMedicalService queryMedicalService;
    @Autowired
    private IN041MainService n041MainService;
    @Autowired
    private IN041DiagService n041DiagService;
    @Autowired
    private IN041OperationService n041OperationService;
    @Autowired
    private IN041FeeService n041FeeService;
    @Autowired
    private IN041IcuService n041IcuService;
    @Autowired
    private IKc22N041Service kc22N041Service;


    /**
     * 查询导入数据预处理主
     *
     * @param transDataSourceId 导入数据预处理主主键
     * @return 导入数据预处理主
     */
    @Override
    public TransDataSource selectTransDataSourceByTransDataSourceId(Long transDataSourceId) {
        return transDataSourceMapper.selectTransDataSourceByTransDataSourceId(transDataSourceId);
    }

    /**
     * 查询导入数据预处理主列表
     *
     * @param transDataSource 导入数据预处理主
     * @return 导入数据预处理主
     */
    @Override
    public List<TransDataSource> selectTransDataSourceList(TransDataSource transDataSource) {
        return transDataSourceMapper.selectTransDataSourceList(transDataSource);
    }

    /**
     * 新增导入数据预处理主
     *
     * @param transDataSource 导入数据预处理主
     * @return 结果
     */
    @Override
    public int insertTransDataSource(TransDataSource transDataSource) {
        return transDataSourceMapper.insertTransDataSource(transDataSource);
    }

    /**
     * 修改导入数据预处理主
     *
     * @param transDataSource 导入数据预处理主
     * @return 结果
     */
    @Override
    public int updateTransDataSource(TransDataSource transDataSource) {
        return transDataSourceMapper.updateTransDataSource(transDataSource);
    }

    /**
     * 批量删除导入数据预处理主
     *
     * @param transDataSourceIds 需要删除的导入数据预处理主主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceByTransDataSourceIds(String transDataSourceIds) {
        return transDataSourceMapper.deleteTransDataSourceByTransDataSourceIds(Convert.toStrArray(transDataSourceIds));
    }

    /**
     * 删除导入数据预处理主信息
     *
     * @param transDataSourceId 导入数据预处理主主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceByTransDataSourceId(Long transDataSourceId) {
        return transDataSourceMapper.deleteTransDataSourceByTransDataSourceId(transDataSourceId);
    }

    @Override
    public int insertMulitTransDataSource(Map<String, List<Map<String, String>>> dataListMap) {
        // 1、生成批次号，日期+序号
        Long transStaskId = getTransDataSourceSerialNo();
        // 2、分类复制数据
        List<Map<String, String>> settleMaps = dataListMap.get("settleMaps");
        List<TransDataSource> settles = new ArrayList<>(settleMaps.size() + 10);
        this.copyTransDataSource(settleMaps, settles, transStaskId);
        List<Map<String, String>> diagMaps = dataListMap.get("diagMaps");
        List<TransDataSourceExtend> settleExtends = new ArrayList<>(diagMaps.size() + 10);
        this.copyTransDataSourceExtend(diagMaps, settleExtends, transStaskId);
        List<Map<String, String>> operMaps = dataListMap.get("operMaps");
        List<TransDataSourceExtendSt> settleExtendSts = new ArrayList<>(operMaps.size() + 10);
        this.copyTransDataSourceExtendSt(operMaps, settleExtendSts, transStaskId);
        List<Map<String, String>> feeItemMaps = dataListMap.get("feeItemMaps");
        List<TransDataSourceExtendNd> settleExtendNds = new ArrayList<>(feeItemMaps.size() + 10);
        this.copyTransDataSourceExtendNd(feeItemMaps, settleExtendNds, transStaskId);
        List<Map<String, String>> feePlanMaps = dataListMap.get("feePlanMaps");
        List<TransDataSourceExtendRd> settleExtendRds = new ArrayList<>(feePlanMaps.size() + 10);
        this.copyTransDataSourceExtendRd(feePlanMaps, settleExtendRds, transStaskId);
        // 3、保存数据
        for (TransDataSource soure : settles) {
            //清单总数据
            transDataSourceMapper.insertTransDataSource(soure);
        }

        for (TransDataSourceExtend sourceExtend : settleExtends) {
            //诊断
            traDataSouExtDao.insertTransDataSourceExtend(sourceExtend);
        }

        for (TransDataSourceExtendSt sourceExtendSt : settleExtendSts) {
            //手术
            traDataSouExtStDao.insertTransDataSourceExtendSt(sourceExtendSt);
        }

        for (TransDataSourceExtendNd sourceExtendNd : settleExtendNds) {
            //ITEMINFO（收费项目信息）
            transDataSourceExtendNdMapper.insertTransDataSourceExtendNd(sourceExtendNd);
        }

        for (TransDataSourceExtendRd sourceExtendRd : settleExtendRds) {
            //费用（统筹结算）
            transDataSourceExtendRdMapper.insertTransDataSourceExtendRd(sourceExtendRd);
        }
        return 1;
    }

    private void copyTransDataSourceExtend(List<Map<String, String>> settleMaps, List<TransDataSourceExtend> settles, Long transStaskId) {
        for (Map<String, String> settle : settleMaps) {
            TransDataSourceExtend transDataSource = new TransDataSourceExtend();
            copyTransDataSourceCommon(settle, transDataSource, transStaskId);
            settles.add(transDataSource);
        }
    }

    private void copyTransDataSourceExtendHomepageUse(List<Map<String, String>> homepageMaps, List<TransDataSourceExtend> settles, Long transStaskId) {
        for (Map<String, String> homepage : homepageMaps) {
            //拆分数据
            if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO.equals(homepage.get("dataType"))) {
                //单独处理西医诊断部分
                Map<String, String> homepageDiagZY = new HashMap<>();
                homepageDiagZY.put("fileRowId", homepage.get("fileRowId"));
                homepageDiagZY.put("dataType", homepage.get("dataType"));
                homepageDiagZY.put("col1", homepage.get("col1"));
                homepageDiagZY.put("col2", homepage.get("col42"));
                homepageDiagZY.put("col3", homepage.get("col43"));
                homepageDiagZY.put("col6", "A10000");
                homepageDiagZY.put("col7", "门（急）诊西医诊断");
                TransDataSourceExtend transDataSourceZY = new TransDataSourceExtend();
                copyTransDataSourceCommon(homepageDiagZY, transDataSourceZY, transStaskId);
                settles.add(transDataSourceZY);
                for (int i = 44; i < 98; i += 3) {
                    Map<String, String> homepageDiag = new HashMap<>();
                    homepageDiag.put("fileRowId", homepage.get("fileRowId"));
                    homepageDiag.put("dataType", homepage.get("dataType"));
                    homepageDiag.put("col1", homepage.get("col1"));
                    homepageDiag.put("col2", homepage.get("col" + i));
                    homepageDiag.put("col3", homepage.get("col" + (i + 1)));
                    homepageDiag.put("col4", homepage.get("col" + (i + 2)));
                    if (StringUtils.isNotEmpty(homepage.get("col" + (i + 2)))) {
                        homepageDiag.put("col5", getConfigAttrValue(20220111l, homepage.get("col" + (i + 2))));
                    }
                    //设置主诊断标识
                    if (i == 44) {
                        homepageDiag.put("col8", "1");
                    } else {
                        homepageDiag.put("col8", "0");
                    }
                    //单独处理多余列
                    if (i == 47) {
                        homepageDiag.put("col3", homepage.get("col" + (i + 2)));
                        homepageDiag.put("col4", homepage.get("col" + (i + 3)));
                        if (StringUtils.isNotEmpty(homepage.get("col" + (i + 3)))) {
                            homepageDiag.put("col5", getConfigAttrValue(20220111l, homepage.get("col" + (i + 3))));
                        }
                        i++;
                    }
                    if (StringUtils.isNotEmpty(homepageDiag.put("col2", homepage.get("col" + i)))) {
                        TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                        copyTransDataSourceCommon(homepageDiag, transDataSource, transStaskId);
                        settles.add(transDataSource);
                    }
                }
            } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO.equals(homepage.get("dataType"))) {
                for (int i = 115; i < 192; i += 11) {
                    Map<String, String> homepageOper = new HashMap<>();
                    homepageOper.put("fileRowId", homepage.get("fileRowId"));
                    homepageOper.put("dataType", homepage.get("dataType"));
                    homepageOper.put("col1", homepage.get("col1"));
                    homepageOper.put("col2", homepage.get("col" + i));
                    homepageOper.put("col3", homepage.get("col" + (i + 1)));
                    homepageOper.put("col4", homepage.get("col" + (i + 2)));
                    homepageOper.put("col5", homepage.get("col" + (i + 3)));
                    homepageOper.put("col6", homepage.get("col" + (i + 4)));
                    homepageOper.put("col7", homepage.get("col" + (i + 5)));
                    homepageOper.put("col8", homepage.get("col" + (i + 6)));
                    homepageOper.put("col9", homepage.get("col" + (i + 7)));
                    homepageOper.put("col10", homepage.get("col" + (i + 8)));
                    homepageOper.put("col11", homepage.get("col" + (i + 9)));
                    homepageOper.put("col12", homepage.get("col" + (i + 10)));
                    if (i == 115) {
                        homepageOper.put("col13", "1");
                    } else {
                        homepageOper.put("col13", "0");
                    }
                    if (StringUtils.isNotEmpty(homepageOper.put("col2", homepage.get("col" + i)))) {
                        TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                        copyTransDataSourceCommon(homepageOper, transDataSource, transStaskId);
                        settles.add(transDataSource);
                    }
                }
            } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO.equals(homepage.get("dataType"))) {
                for (int i = 203; i <= 247; i++) {
                    Map<String, String> homepageFee = new HashMap<>();
                    homepageFee.put("fileRowId", homepage.get("fileRowId"));
                    homepageFee.put("dataType", homepage.get("dataType"));
                    homepageFee.put("col1", homepage.get("col1"));
                    homepageFee.put("col2", homepage.get("col" + i));
                    if (i == 205 || i == 206 || i == 208 || i == 210 || i == 213 || i == 218 || i == 225 || i == 227 || i == 228 || i == 231 || i == 232 || i == 235 || i == 236 || i == 242 || i == 246) {
                        continue;
                    }
                    this.dealHomepageFee(homepageFee, i);
                    TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                    copyTransDataSourceCommon(homepageFee, transDataSource, transStaskId);
                    settles.add(transDataSource);
                }
            } else {
                //其他类型未处理
            }
        }
    }

    private void dealHomepageFee(Map<String, String> homepageFee, int i) {
        switch (i) {
            case 203: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_69);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_69);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_79);
                break;
            }
            case 204: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_99);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_99);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_99);
                break;
            }
            case 207: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_59);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_59);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
                break;
            }
            case 209: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_58);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_58);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
                break;
            }
            case 211: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_57);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_57);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
                break;
            }
            case 212: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_56);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_56);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
                break;
            }
            case 214: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_54);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_54);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
                break;
            }
            case 215: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_53);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_53);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
                break;
            }
            case 216: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_52);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_52);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
                break;
            }
            case 217: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_51);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_51);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
                break;
            }
            case 219: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_49);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_49);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 220: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_48);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_48);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 221: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_47);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_47);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 222: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_46);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_46);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 223: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_45);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_45);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 224: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_44);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_44);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_44);
                break;
            }
            case 226: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_42);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_42);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_42);
                break;
            }
            case 229: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_37);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_37);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_37);
                break;
            }
            case 230: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_36);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_36);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_37);
                break;
            }
            case 231: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_36);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_36);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_37);
                break;
            }
            case 233: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_39);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_39);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_39);
                break;
            }
            case 234: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_38);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_38);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_39);
                break;
            }
            case 237: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_34);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_34);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 238: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_33);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_33);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 239: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_32);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_32);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 240: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_31);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_31);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 241: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_30);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_30);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 243: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_29);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_29);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_29);
                break;
            }
            case 244: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_28);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_28);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_29);
                break;
            }
            case 245: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_27);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_27);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_29);
                break;
            }
            case 247: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_24);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_24);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_24);
            }
        }
    }

    private void copyTransDataSourceExtendSt
            (List<Map<String, String>> settleMaps, List<TransDataSourceExtendSt> settles, Long transStaskId) {
        for (Map<String, String> settle : settleMaps) {
            TransDataSourceExtendSt transDataSource = new TransDataSourceExtendSt();
            copyTransDataSourceCommon(settle, transDataSource, transStaskId);
            settles.add(transDataSource);
        }
    }

    private void copyTransDataSourceExtendNd
            (List<Map<String, String>> settleMaps, List<TransDataSourceExtendNd> settles, Long transStaskId) {
        for (Map<String, String> settle : settleMaps) {
            TransDataSourceExtendNd transDataSource = new TransDataSourceExtendNd();
            copyTransDataSourceCommon(settle, transDataSource, transStaskId);
            settles.add(transDataSource);
        }
    }

    private void copyTransDataSourceExtendRd
            (List<Map<String, String>> settleMaps, List<TransDataSourceExtendRd> settles, Long transStaskId) {
        for (Map<String, String> settle : settleMaps) {
            TransDataSourceExtendRd transDataSource = new TransDataSourceExtendRd();
            copyTransDataSourceCommon(settle, transDataSource, transStaskId);
            settles.add(transDataSource);
        }
    }

    private void copyTransDataSourceCommon(Map<String, String> settle, TransDataSourceCommon settleCom, Long
            transStaskId) {
        String col1 = settle.get("col1");
        String fileRowId = settle.get("fileRowId");
        settleCom.setTransTaskId(transStaskId);
        String pattern = "^([1-9]\\d*)|(0)$";
        if (Pattern.matches(pattern, col1)) {
            settleCom.setDataKeyId(Long.valueOf(col1));
        } else {
            // TODO 后续考虑是否需要存在(暂时关闭)
            // settleCom.setDataKeyId(DateUtils.getNowDate().getTime());
            settleCom.setDataKeyId(Long.parseLong(col1.substring(3, 10)));
        }
        settleCom.setFileRowId(Integer.valueOf(fileRowId));
        settleCom.setCOL1(col1);
        settleCom.setDataType(settle.get("dataType"));
        if (settle.get("col2") != null) {
            settleCom.setCOL2(settle.get("col2"));
        }
        if (settle.get("col3") != null) {
            settleCom.setCOL3(settle.get("col3"));
        }
        if (settle.get("col4") != null) {
            settleCom.setCOL4(settle.get("col4"));
        }
        if (settle.get("col5") != null) {
            settleCom.setCOL5(settle.get("col5"));
        }
        if (settle.get("col6") != null) {
            settleCom.setCOL6(settle.get("col6"));
        }
        if (settle.get("col7") != null) {
            settleCom.setCOL7(settle.get("col7"));
        }
        if (settle.get("col8") != null) {
            settleCom.setCOL8(settle.get("col8"));
        }
        if (settle.get("col9") != null) {
            settleCom.setCOL9(settle.get("col9"));
        }
        if (settle.get("col10") != null) {
            settleCom.setCOL10(settle.get("col10"));
        }
        if (settle.get("col11") != null) {
            settleCom.setCOL11(settle.get("col11"));
        }
        if (settle.get("col12") != null) {
            settleCom.setCOL12(settle.get("col12"));
        }
        if (settle.get("col13") != null) {
            settleCom.setCOL13(settle.get("col13"));
        }
        if (settle.get("col14") != null) {
            settleCom.setCOL14(settle.get("col14"));
        }
        if (settle.get("col15") != null) {
            settleCom.setCOL15(settle.get("col15"));
        }
        if (settle.get("col16") != null) {
            settleCom.setCOL16(settle.get("col16"));
        }
        if (settle.get("col17") != null) {
            settleCom.setCOL17(settle.get("col17"));
        }
        if (settle.get("col18") != null) {
            settleCom.setCOL18(settle.get("col18"));
        }
        if (settle.get("col19") != null) {
            settleCom.setCOL19(settle.get("col19"));
        }
        if (settle.get("col20") != null) {
            settleCom.setCOL20(settle.get("col20"));
        }
        Date now = new Date();
        settleCom.setCreateDate(now);
        settleCom.setUpdateDate(now);
        settleCom.setStatusDate(now);
        settleCom.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        settleCom.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
        settleCom.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
    }

    /**
     * @description:去除通用添加部分，只保留身份识别部分
     * @Param : settle
     * @Param : settleCom
     * @Param : transStaskId
     * @Date: 2023/4/23 14:20
     * @Return: void
     */
    private void copyTransDataSourceCommonHomepageUse(Map<String, String> settle, TransDataSourceCommon
            settleCom, Long transStaskId) {
        String col1 = settle.get("col1");
        String fileRowId = settle.get("fileRowId");
        settleCom.setTransTaskId(transStaskId);
        String pattern = "^([1-9]\\d*)|(0)$";
        if (Pattern.matches(pattern, col1)) {
            settleCom.setDataKeyId(Long.valueOf(col1));
        } else {
            // TODO 后续考虑是否需要存在
            settleCom.setDataKeyId(DateUtils.getNowDate().getTime());
        }
        settleCom.setFileRowId(Integer.valueOf(fileRowId));
        settleCom.setCOL1(col1);
        settleCom.setDataType(settle.get("dataType"));
        Date now = new Date();
        settleCom.setCreateDate(now);
        settleCom.setUpdateDate(now);
        settleCom.setStatusDate(now);
        settleCom.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        settleCom.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
        settleCom.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
    }

    private void copyTransDataSource(List<Map<String, String>> settleMaps, List<TransDataSource> settles, Long transStaskId) {
        for (Map<String, String> settle : settleMaps) {
            TransDataSource transDataSource = new TransDataSource();
            settles.add(transDataSource);
            copyTransDataSourceCommon(settle, transDataSource, transStaskId);
            if (settle.get("col21") != null) {
                transDataSource.setCOL21(settle.get("col21"));
            }
            if (settle.get("col22") != null) {
                transDataSource.setCOL22(settle.get("col22"));
            }
            if (settle.get("col23") != null) {
                transDataSource.setCOL23(settle.get("col23"));
            }
            if (settle.get("col24") != null) {
                transDataSource.setCOL24(settle.get("col24"));
            }
            if (settle.get("col25") != null) {
                transDataSource.setCOL25(settle.get("col25"));
            }
            if (settle.get("col26") != null) {
                transDataSource.setCOL26(settle.get("col26"));
            }
            if (settle.get("col27") != null) {
                transDataSource.setCOL27(settle.get("col27"));
            }
            if (settle.get("col28") != null) {
                transDataSource.setCOL28(settle.get("col28"));
            }
            if (settle.get("col29") != null) {
                transDataSource.setCOL29(settle.get("col29"));
            }
            if (settle.get("col30") != null) {
                transDataSource.setCOL30(settle.get("col30"));
            }
            if (settle.get("col31") != null) {
                transDataSource.setCOL31(settle.get("col31"));
            }
            if (settle.get("col32") != null) {
                transDataSource.setCOL32(settle.get("col32"));
            }
            if (settle.get("col33") != null) {
                transDataSource.setCOL33(settle.get("col33"));
            }
            if (settle.get("col34") != null) {
                transDataSource.setCOL34(settle.get("col34"));
            }
            if (settle.get("col35") != null) {
                transDataSource.setCOL35(settle.get("col35"));
            }
            if (settle.get("col36") != null) {
                transDataSource.setCOL36(settle.get("col36"));
            }
            if (settle.get("col37") != null) {
                transDataSource.setCOL37(settle.get("col37"));
            }
            if (settle.get("col38") != null) {
                transDataSource.setCOL38(settle.get("col38"));
            }
            if (settle.get("col39") != null) {
                transDataSource.setCOL39(settle.get("col39"));
            }
            if (settle.get("col40") != null) {
                transDataSource.setCOL40(settle.get("col40"));
            }
            if (settle.get("col41") != null) {
                transDataSource.setCOL41(settle.get("col41"));
            }
            if (settle.get("col42") != null) {
                transDataSource.setCOL42(settle.get("col42"));
            }
            if (settle.get("col43") != null) {
                transDataSource.setCOL43(settle.get("col43"));
            }
            if (settle.get("col44") != null) {
                transDataSource.setCOL44(settle.get("col44"));
            }
            if (settle.get("col45") != null) {
                transDataSource.setCOL45(settle.get("col45"));
            }
            if (settle.get("col46") != null) {
                transDataSource.setCOL46(settle.get("col46"));
            }
            if (settle.get("col47") != null) {
                transDataSource.setCOL47(settle.get("col47"));
            }
            if (settle.get("col48") != null) {
                transDataSource.setCOL48(settle.get("col48"));
            }
            if (settle.get("col49") != null) {
                transDataSource.setCOL49(settle.get("col49"));
            }
            if (settle.get("col50") != null) {
                transDataSource.setCOL50(settle.get("col50"));
            }
            if (settle.get("col51") != null) {
                transDataSource.setCOL51(settle.get("col51"));
            }
            if (settle.get("col52") != null) {
                transDataSource.setCOL52(settle.get("col52"));
            }
            if (settle.get("col53") != null) {
                transDataSource.setCOL53(settle.get("col53"));
            }
            if (settle.get("col54") != null) {
                transDataSource.setCOL54(settle.get("col54"));
            }
            if (settle.get("col55") != null) {
                transDataSource.setCOL55(settle.get("col55"));
            }
            if (settle.get("col56") != null) {
                transDataSource.setCOL56(settle.get("col56"));
            }
            if (settle.get("col57") != null) {
                transDataSource.setCOL57(settle.get("col57"));
            }
            if (settle.get("col58") != null) {
                transDataSource.setCOL58(settle.get("col58"));
            }
            if (settle.get("col59") != null) {
                transDataSource.setCOL59(settle.get("col59"));
            }
            if (settle.get("col60") != null) {
                transDataSource.setCOL60(settle.get("col60"));
            }
            if (settle.get("col61") != null) {
                transDataSource.setCOL61(settle.get("col61"));
            }
            if (settle.get("col62") != null) {
                transDataSource.setCOL62(settle.get("col62"));
            }
            if (settle.get("col63") != null) {
                transDataSource.setCOL63(settle.get("col63"));
            }
            if (settle.get("col64") != null) {
                transDataSource.setCOL64(settle.get("col64"));
            }
            if (settle.get("col65") != null) {
                transDataSource.setCOL65(settle.get("col65"));
            }
            if (settle.get("col66") != null) {
                transDataSource.setCOL66(settle.get("col66"));
            }
            if (settle.get("col67") != null) {
                transDataSource.setCOL67(settle.get("col67"));
            }
            if (settle.get("col68") != null) {
                transDataSource.setCOL68(settle.get("col68"));
            }
            if (settle.get("col69") != null) {
                transDataSource.setCOL69(settle.get("col69"));
            }
            if (settle.get("col70") != null) {
                transDataSource.setCOL70(settle.get("col70"));
            }
            if (settle.get("col71") != null) {
                transDataSource.setCOL71(settle.get("col71"));
            }
            if (settle.get("col72") != null) {
                transDataSource.setCOL72(settle.get("col72"));
            }
            if (settle.get("col73") != null) {
                transDataSource.setCOL73(settle.get("col73"));
            }
            if (settle.get("col74") != null) {
                transDataSource.setCOL74(settle.get("col74"));
            }
            if (settle.get("col75") != null) {
                transDataSource.setCOL75(settle.get("col75"));
            }
            if (settle.get("col76") != null) {
                transDataSource.setCOL76(settle.get("col76"));
            }
            if (settle.get("col77") != null) {
                transDataSource.setCOL77(settle.get("col77"));
            }
            if (settle.get("col78") != null) {
                transDataSource.setCOL78(settle.get("col78"));
            }
            if (settle.get("col79") != null) {
                transDataSource.setCOL79(settle.get("col79"));
            }
            if (settle.get("col80") != null) {
                transDataSource.setCOL80(settle.get("col80"));
            }
            if (settle.get("col81") != null) {
                transDataSource.setCOL81(settle.get("col81"));
            }
            if (settle.get("col82") != null) {
                transDataSource.setCOL82(settle.get("col82"));
            }
            if (settle.get("col83") != null) {
                transDataSource.setCOL83(settle.get("col83"));
            }
            if (settle.get("col84") != null) {
                transDataSource.setCOL84(settle.get("col84"));
            }
            if (settle.get("col85") != null) {
                transDataSource.setCOL85(settle.get("col85"));
            }
            if (settle.get("col86") != null) {
                transDataSource.setCOL86(settle.get("col86"));
            }
            if (settle.get("col87") != null) {
                transDataSource.setCOL87(settle.get("col87"));
            }
            if (settle.get("col88") != null) {
                transDataSource.setCOL88(settle.get("col88"));
            }
            if (settle.get("col89") != null) {
                transDataSource.setCOL89(settle.get("col89"));
            }
            if (settle.get("col90") != null) {
                transDataSource.setCOL90(settle.get("col90"));
            }
            if (settle.get("col91") != null) {
                transDataSource.setCOL91(settle.get("col91"));
            }
            if (settle.get("col92") != null) {
                transDataSource.setCOL92(settle.get("col92"));
            }
            if (settle.get("col93") != null) {
                transDataSource.setCOL93(settle.get("col93"));
            }
            if (settle.get("col94") != null) {
                transDataSource.setCOL94(settle.get("col94"));
            }
            if (settle.get("col95") != null) {
                transDataSource.setCOL95(settle.get("col95"));
            }
            if (settle.get("col96") != null) {
                transDataSource.setCOL96(settle.get("col96"));
            }
            if (settle.get("col97") != null) {
                transDataSource.setCOL97(settle.get("col97"));
            }
            if (settle.get("col98") != null) {
                transDataSource.setCOL98(settle.get("col98"));
            }
            if (settle.get("col99") != null) {
                transDataSource.setCOL99(settle.get("col99"));
            }
        }
    }

    private void copyTransDataSourceHomepageUse(List<Map<String, String>> homepageMaps, List<TransDataSource> homepages, Long transStaskId) {
        // homepage 0-41 97-114 191-202
        for (Map<String, String> settle : homepageMaps) {
            TransDataSource transDataSource = new TransDataSource();
            homepages.add(transDataSource);
            copyTransDataSourceCommon(settle, transDataSource, transStaskId);
            if (settle.get("col21") != null) {
                transDataSource.setCOL21(settle.get("col21"));
            }
            if (settle.get("col22") != null) {
                transDataSource.setCOL22(settle.get("col22"));
            }
            if (settle.get("col23") != null) {
                transDataSource.setCOL23(settle.get("col23"));
            }
            if (settle.get("col24") != null) {
                transDataSource.setCOL24(settle.get("col24"));
            }
            if (settle.get("col25") != null) {
                transDataSource.setCOL25(settle.get("col25"));
            }
            if (settle.get("col26") != null) {
                transDataSource.setCOL26(settle.get("col26"));
            }
            if (settle.get("col27") != null) {
                transDataSource.setCOL27(settle.get("col27"));
            }
            if (settle.get("col28") != null) {
                transDataSource.setCOL28(settle.get("col28"));
            }
            if (settle.get("col29") != null) {
                transDataSource.setCOL29(settle.get("col29"));
            }
            if (settle.get("col30") != null) {
                transDataSource.setCOL30(settle.get("col30"));
            }
            if (settle.get("col31") != null) {
                transDataSource.setCOL31(settle.get("col31"));
            }
            if (settle.get("col32") != null) {
                transDataSource.setCOL32(settle.get("col32"));
            }
            if (settle.get("col33") != null) {
                transDataSource.setCOL33(settle.get("col33"));
            }
            if (settle.get("col34") != null) {
                transDataSource.setCOL34(settle.get("col34"));
            }
            if (settle.get("col35") != null) {
                transDataSource.setCOL35(settle.get("col35"));
            }
            if (settle.get("col36") != null) {
                transDataSource.setCOL36(settle.get("col36"));
            }
            if (settle.get("col37") != null) {
                transDataSource.setCOL37(settle.get("col37"));
            }
            if (settle.get("col38") != null) {
                transDataSource.setCOL38(settle.get("col38"));
            }
            if (settle.get("col39") != null) {
                transDataSource.setCOL39(settle.get("col39"));
            }
            if (settle.get("col40") != null) {
                transDataSource.setCOL40(settle.get("col40"));
            }
            if (settle.get("col41") != null) {
                transDataSource.setCOL41(settle.get("col41"));
            }
            // homepage 0-41 92-114 190-202
            // homepage 0-41 97-114 190-202
            if (settle.get("col98") != null) {
                transDataSource.setCOL42(settle.get("col98"));
            }
            if (settle.get("col99") != null) {
                transDataSource.setCOL43(settle.get("col99"));
            }
            if (settle.get("col100") != null) {
                transDataSource.setCOL44(settle.get("col100"));
            }
            if (settle.get("col101") != null) {
                transDataSource.setCOL45(settle.get("col101"));
            }
            if (settle.get("col102") != null) {
                transDataSource.setCOL46(settle.get("col102"));
            }
            if (settle.get("col103") != null) {
                transDataSource.setCOL47(settle.get("col103"));
            }
            if (settle.get("col104") != null) {
                transDataSource.setCOL48(settle.get("col104"));
            }
            if (settle.get("col105") != null) {
                transDataSource.setCOL49(settle.get("col105"));
            }
            if (settle.get("col106") != null) {
                transDataSource.setCOL50(settle.get("col106"));
            }
            if (settle.get("col107") != null) {
                transDataSource.setCOL51(settle.get("col107"));
            }
            if (settle.get("col108") != null) {
                transDataSource.setCOL52(settle.get("col108"));
            }
            if (settle.get("col109") != null) {
                transDataSource.setCOL53(settle.get("col109"));
            }
            if (settle.get("col110") != null) {
                transDataSource.setCOL54(settle.get("col110"));
            }
            if (settle.get("col111") != null) {
                transDataSource.setCOL55(settle.get("col111"));
            }
            if (settle.get("col112") != null) {
                transDataSource.setCOL56(settle.get("col112"));
            }
            if (settle.get("col113") != null) {
                transDataSource.setCOL57(settle.get("col113"));
            }
            if (settle.get("col114") != null) {
                transDataSource.setCOL58(settle.get("col114"));
            }
            // homepage 0-41 97-114 191-202
            if (settle.get("col192") != null) {
                transDataSource.setCOL59(settle.get("col192"));
            }
            if (settle.get("col193") != null) {
                transDataSource.setCOL60(settle.get("col193"));
            }
            if (settle.get("col194") != null) {
                transDataSource.setCOL61(settle.get("col194"));
            }
            if (settle.get("col195") != null) {
                transDataSource.setCOL62(settle.get("col195"));
            }
            if (settle.get("col196") != null) {
                transDataSource.setCOL63(settle.get("col196"));
            }
            if (settle.get("col197") != null) {
                transDataSource.setCOL64(settle.get("col197"));
            }
            if (settle.get("col198") != null) {
                transDataSource.setCOL65(settle.get("col198"));
            }
            if (settle.get("col199") != null) {
                transDataSource.setCOL66(settle.get("col199"));
            }
            if (settle.get("col200") != null) {
                transDataSource.setCOL67(settle.get("col200"));
            }
            if (settle.get("col201") != null) {
                transDataSource.setCOL68(settle.get("col201"));
            }
            if (settle.get("col202") != null) {
                transDataSource.setCOL69(settle.get("col202"));
            }
            if (settle.get("col203") != null) {
                transDataSource.setCOL70(settle.get("col203"));
            }
            // homepage 0-41 92-114 190-202(错误补充)
            // homepage 0-41 97-114 190-202
            if (settle.get("col93") != null) {
                transDataSource.setCOL71(settle.get("col93"));
            }
            if (settle.get("col94") != null) {
                transDataSource.setCOL72(settle.get("col94"));
            }
            if (settle.get("col95") != null) {
                transDataSource.setCOL73(settle.get("col95"));
            }
            if (settle.get("col96") != null) {
                transDataSource.setCOL74(settle.get("col96"));
            }
            if (settle.get("col97") != null) {
                transDataSource.setCOL75(settle.get("col97"));
            }
            if (settle.get("col76") != null) {
                transDataSource.setCOL76(settle.get("col76"));
            }
            if (settle.get("col77") != null) {
                transDataSource.setCOL77(settle.get("col77"));
            }
            if (settle.get("col78") != null) {
                transDataSource.setCOL78(settle.get("col78"));
            }
            if (settle.get("col79") != null) {
                transDataSource.setCOL79(settle.get("col79"));
            }
            if (settle.get("col80") != null) {
                transDataSource.setCOL80(settle.get("col80"));
            }
            if (settle.get("col81") != null) {
                transDataSource.setCOL81(settle.get("col81"));
            }
            if (settle.get("col82") != null) {
                transDataSource.setCOL82(settle.get("col82"));
            }
            if (settle.get("col83") != null) {
                transDataSource.setCOL83(settle.get("col83"));
            }
            if (settle.get("col84") != null) {
                transDataSource.setCOL84(settle.get("col84"));
            }
            if (settle.get("col85") != null) {
                transDataSource.setCOL85(settle.get("col85"));
            }
            if (settle.get("col86") != null) {
                transDataSource.setCOL86(settle.get("col86"));
            }
            if (settle.get("col87") != null) {
                transDataSource.setCOL87(settle.get("col87"));
            }
            if (settle.get("col88") != null) {
                transDataSource.setCOL88(settle.get("col88"));
            }
            if (settle.get("col89") != null) {
                transDataSource.setCOL89(settle.get("col89"));
            }
            if (settle.get("col90") != null) {
                transDataSource.setCOL90(settle.get("col90"));
            }
            if (settle.get("col91") != null) {
                transDataSource.setCOL91(settle.get("col91"));
            }
            if (settle.get("col92") != null) {
                transDataSource.setCOL92(settle.get("col92"));
            }
            if (settle.get("col93") != null) {
                transDataSource.setCOL93(settle.get("col93"));
            }
            if (settle.get("col94") != null) {
                transDataSource.setCOL94(settle.get("col94"));
            }
            if (settle.get("col95") != null) {
                transDataSource.setCOL95(settle.get("col95"));
            }
            if (settle.get("col96") != null) {
                transDataSource.setCOL96(settle.get("col96"));
            }
            if (settle.get("col97") != null) {
                transDataSource.setCOL97(settle.get("col97"));
            }
            if (settle.get("col98") != null) {
                transDataSource.setCOL98(settle.get("col98"));
            }
            if (settle.get("col99") != null) {
                transDataSource.setCOL99(settle.get("col99"));
            }

        }
    }

    private Long getTransDataSourceSerialNo() {
        String s = DateUtils.dateTimeNow(DateUtils.YYYYMMDD);
        int mulitSerialNo = transDataSourceMapper.getMulitSerialNo();
        mulitSerialNo++;
        String transStaskIdStr = s + mulitSerialNo;
        return Long.valueOf(transStaskIdStr);
    }

    @Override
    public int insertMulitTransDataSourceSingleExtend(Map<String, List<Map<String, String>>> dataListMap) {
        // 1、生成批次号，日期+序号
        Long transStaskId = getTransDataSourceSerialNo();
        // 2、分类复制数据
        List<Map<String, String>> settleMaps = dataListMap.get("settleMaps");
        List<TransDataSource> settles = new ArrayList<>(settleMaps.size() + 10);
        this.copyTransDataSource(settleMaps, settles, transStaskId);
        List<Map<String, String>> extendMaps = dataListMap.get("extendMaps");
        int settleExtendList = extendMaps.size() + 10;
        List<TransDataSourceExtend> settleExtends = new ArrayList<>(settleExtendList);
        this.copyTransDataSourceExtend(extendMaps, settleExtends, transStaskId);
        //校验科室是否允许导入28/29/30
        Set<String> deptCodes = new HashSet<>();
        for (TransDataSource checkDept : settles) {
            deptCodes.add(checkDept.getCOL28());
            deptCodes.add(checkDept.getCOL29());
            deptCodes.add(checkDept.getCOL30());
        }
        //todo 暂时关闭
        dealDeptExists(deptCodes);
        //   3、保存数据
        for (TransDataSource soure : settles) {
            transDataSourceMapper.insertTransDataSource(soure);
        }
        //逐条导入
//        for (TransDataSourceExtend sourceExtend : settleExtends) {
//            traDataSouExtDao.insertTransDataSourceExtend(sourceExtend);
//        }
        //逐万导入
        for (int i = 0; i < settleExtends.size(); i += 10000) {
            List<TransDataSourceExtend> settleExtends1 = new ArrayList<>();
            if (settleExtends.size() > i + 10000) {
                for (int z = 0; z < 10000; z++) {
                    settleExtends1.add(settleExtends.get(i + z));
                }
            } else {
                for (int z = 0; z < settleExtends.size() - i; z++) {
                    settleExtends1.add(settleExtends.get(i + z));
                }
            }
            traDataSouExtDao.insertTransDataSourceExtends(settleExtends1);
        }
        return 1;
    }

    @Override
    public int insertMulitTransDataSourceSingleExtendHomepageUse
            (Map<String, List<Map<String, String>>> dataListMap) {
        // 1、生成批次号，日期+序号
        Long transStaskId = getTransDataSourceSerialNo();
        // 2、分类复制数据
        List<Map<String, String>> homepageMaps = dataListMap.get("homepageMaps");
        List<TransDataSource> homepages = new ArrayList<>(homepageMaps.size() + 10);
        this.copyTransDataSourceHomepageUse(homepageMaps, homepages, transStaskId);
        List<Map<String, String>> extendMaps = dataListMap.get("extendMaps");
        int homepageExtendList = extendMaps.size() + 10;
        List<TransDataSourceExtend> homepageExtends = new ArrayList<>(homepageExtendList);
        this.copyTransDataSourceExtendHomepageUse(extendMaps, homepageExtends, transStaskId);
        //   3、保存数据
        for (TransDataSource soure : homepages) {
            transDataSourceMapper.insertTransDataSource(soure);
        }
        //逐条导入
//        for (TransDataSourceExtend sourceExtend : settleExtends) {
//            traDataSouExtDao.insertTransDataSourceExtend(sourceExtend);
//        }
        //逐万导入
        for (int i = 0; i < homepageExtends.size(); i += 10000) {
            List<TransDataSourceExtend> settleExtends1 = new ArrayList<>();
            if (homepageExtends.size() > i + 10000) {
                for (int z = 0; z < 10000; z++) {
                    settleExtends1.add(homepageExtends.get(i + z));
                }
            } else {
                for (int z = 0; z < homepageExtends.size() - i; z++) {
                    settleExtends1.add(homepageExtends.get(i + z));
                }
            }
            traDataSouExtDao.insertTransDataSourceExtends(settleExtends1);
        }
        return 1;
    }

    //页面功能  批量导入列表用
    private void copyTransDataSourceHomepageListUse(List<Map<String, String>> homepageMaps, List<TransDataSource> homepages, Long transStaskId) {
        for (Map<String, String> settle : homepageMaps) {
            TransDataSource transDataSource = new TransDataSource();
            homepages.add(transDataSource);
            //copyTransDataSourceCommon(settle, transDataSource, transStaskId);

            String col9 = settle.get("col9");
            String fileRowId = settle.get("fileRowId");
            transDataSource.setTransTaskId(transStaskId);
            String pattern = "^([1-9]\\d*)|(0)$";
            if (Pattern.matches(pattern, col9)) {
                transDataSource.setDataKeyId(Long.valueOf(col9));
            } else {
                // TODO 后续考虑是否需要存在(暂时关闭)
                // transDataSource.setDataKeyId(DateUtils.getNowDate().getTime());
                transDataSource.setDataKeyId(Long.parseLong(col9.substring(3, 10)));
            }
            transDataSource.setFileRowId(Integer.valueOf(fileRowId));
            String col1 = settle.get("col1");
            transDataSource.setCOL1(col1);
            transDataSource.setDataType(settle.get("dataType"));
            Date now = new Date();
            transDataSource.setCreateDate(now);
            transDataSource.setUpdateDate(now);
            transDataSource.setStatusDate(now);
            transDataSource.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            transDataSource.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            transDataSource.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            ExcelColName[] values = ExcelColName.values();
            for (ExcelColName excel : values) {
                if (StringUtils.isNotEmpty(excel.getColLocation())) {
                    String value = settle.get(excel.getColLocation());
                    if (value != null) {
                        setTranName(transDataSource, excel.getTranLocation(), value);
                    }
                }
            }
        }
    }

    //TransDataSource指定位置添加数据
    private void setTranName(TransDataSource transDataSource, String tranLocation, String value) {
        switch (tranLocation) {
            case "col1": {
                transDataSource.setCOL1(value);
                break;
            }
            case "col2": {
                transDataSource.setCOL2(value);
                break;
            }
            case "col3": {
                transDataSource.setCOL3(value);
                break;
            }
            case "col4": {
                transDataSource.setCOL4(value);
                break;
            }
            case "col5": {
                transDataSource.setCOL5(value);
                break;
            }
            case "col6": {
                transDataSource.setCOL6(value);
                break;
            }
            case "col7": {
                transDataSource.setCOL7(value);
                break;
            }
            case "col8": {
                transDataSource.setCOL8(value);
                break;
            }
            case "col9": {
                transDataSource.setCOL9(value);
                break;
            }
            case "col10": {
                transDataSource.setCOL10(value);
                break;
            }
            case "col11": {
                transDataSource.setCOL11(value);
                break;
            }
            case "col12": {
                transDataSource.setCOL12(value);
                break;
            }
            case "col13": {
                transDataSource.setCOL13(value);
                break;
            }
            case "col14": {
                transDataSource.setCOL14(value);
                break;
            }
            case "col15": {
                transDataSource.setCOL15(value);
                break;
            }
            case "col16": {
                transDataSource.setCOL16(value);
                break;
            }
            case "col17": {
                transDataSource.setCOL17(value);
                break;
            }
            case "col18": {
                transDataSource.setCOL18(value);
                break;
            }
            case "col19": {
                transDataSource.setCOL19(value);
                break;
            }
            case "col20": {
                transDataSource.setCOL20(value);
                break;
            }
            case "col21": {
                transDataSource.setCOL21(value);
                break;
            }
            case "col22": {
                transDataSource.setCOL22(value);
                break;
            }
            case "col23": {
                transDataSource.setCOL23(value);
                break;
            }
            case "col24": {
                transDataSource.setCOL24(value);
                break;
            }
            case "col25": {
                transDataSource.setCOL25(value);
                break;
            }
            case "col26": {
                transDataSource.setCOL26(value);
                break;
            }
            case "col27": {
                transDataSource.setCOL27(value);
                break;
            }
            case "col28": {
                transDataSource.setCOL28(value);
                break;
            }
            case "col29": {
                transDataSource.setCOL29(value);
                break;
            }
            case "col30": {
                transDataSource.setCOL30(value);
                break;
            }
            case "col31": {
                transDataSource.setCOL31(value);
                break;
            }
            case "col32": {
                transDataSource.setCOL32(value);
                break;
            }
            case "col33": {
                transDataSource.setCOL33(value);
                break;
            }
            case "col34": {
                transDataSource.setCOL34(value);
                break;
            }
            case "col35": {
                transDataSource.setCOL35(value);
                break;
            }
            case "col36": {
                transDataSource.setCOL36(value);
                break;
            }
            case "col37": {
                transDataSource.setCOL37(value);
                break;
            }
            case "col38": {
                transDataSource.setCOL38(value);
                break;
            }
            case "col39": {
                transDataSource.setCOL39(value);
                break;
            }
            case "col40": {
                transDataSource.setCOL40(value);
                break;
            }
            case "col41": {
                transDataSource.setCOL41(value);
                break;
            }
            case "col42": {
                transDataSource.setCOL42(value);
                break;
            }
            case "col43": {
                transDataSource.setCOL43(value);
                break;
            }
            case "col44": {
                transDataSource.setCOL44(value);
                break;
            }
            case "col45": {
                transDataSource.setCOL45(value);
                break;
            }
            case "col46": {
                transDataSource.setCOL46(value);
                break;
            }
            case "col47": {
                transDataSource.setCOL47(value);
                break;
            }
            case "col48": {
                transDataSource.setCOL48(value);
                break;
            }
            case "col49": {
                transDataSource.setCOL49(value);
                break;
            }
            case "col50": {
                transDataSource.setCOL50(value);
                break;
            }
            case "col51": {
                transDataSource.setCOL51(value);
                break;
            }
            case "col52": {
                transDataSource.setCOL52(value);
                break;
            }
            case "col53": {
                transDataSource.setCOL53(value);
                break;
            }
            case "col54": {
                transDataSource.setCOL54(value);
                break;
            }
            case "col55": {
                transDataSource.setCOL55(value);
                break;
            }
            case "col56": {
                transDataSource.setCOL56(value);
                break;
            }
            case "col57": {
                transDataSource.setCOL57(value);
                break;
            }
            case "col58": {
                transDataSource.setCOL58(value);
                break;
            }
            case "col59": {
                transDataSource.setCOL59(value);
                break;
            }
            case "col60": {
                transDataSource.setCOL60(value);
                break;
            }
            case "col61": {
                transDataSource.setCOL61(value);
                break;
            }
            case "col62": {
                transDataSource.setCOL62(value);
                break;
            }
            case "col63": {
                transDataSource.setCOL63(value);
                break;
            }
            case "col64": {
                transDataSource.setCOL64(value);
                break;
            }
            case "col65": {
                transDataSource.setCOL65(value);
                break;
            }
            case "col66": {
                transDataSource.setCOL66(value);
                break;
            }
            case "col67": {
                transDataSource.setCOL67(value);
                break;
            }
            case "col68": {
                transDataSource.setCOL68(value);
                break;
            }
            case "col69": {
                transDataSource.setCOL69(value);
                break;
            }
            case "col70": {
                transDataSource.setCOL70(value);
                break;
            }
            case "col71": {
                transDataSource.setCOL71(value);
                break;
            }
            case "col72": {
                transDataSource.setCOL72(value);
                break;
            }
            case "col73": {
                transDataSource.setCOL73(value);
                break;
            }
            case "col74": {
                transDataSource.setCOL74(value);
                break;
            }
            case "col75": {
                transDataSource.setCOL75(value);
                break;
            }
            case "col76": {
                transDataSource.setCOL76(value);
                break;
            }
            case "col77": {
                transDataSource.setCOL77(value);
                break;
            }
            case "col78": {
                transDataSource.setCOL78(value);
                break;
            }
            case "col79": {
                transDataSource.setCOL79(value);
                break;
            }
            case "col80": {
                transDataSource.setCOL80(value);
                break;
            }
            case "col81": {
                transDataSource.setCOL81(value);
                break;
            }
            case "col82": {
                transDataSource.setCOL82(value);
                break;
            }
            case "col83": {
                transDataSource.setCOL83(value);
                break;
            }
            case "col84": {
                transDataSource.setCOL84(value);
                break;
            }
            case "col85": {
                transDataSource.setCOL85(value);
                break;
            }
            case "col86": {
                transDataSource.setCOL86(value);
                break;
            }
            case "col87": {
                transDataSource.setCOL87(value);
                break;
            }
            case "col88": {
                transDataSource.setCOL88(value);
                break;
            }
            case "col89": {
                transDataSource.setCOL89(value);
                break;
            }
            case "col90": {
                transDataSource.setCOL90(value);
                break;
            }
            case "col91": {
                transDataSource.setCOL91(value);
                break;
            }
            case "col92": {
                transDataSource.setCOL92(value);
                break;
            }
            case "col93": {
                transDataSource.setCOL93(value);
                break;
            }
            case "col94": {
                transDataSource.setCOL94(value);
                break;
            }
            case "col95": {
                transDataSource.setCOL95(value);
                break;
            }
            case "col96": {
                transDataSource.setCOL96(value);
                break;
            }
            case "col97": {
                transDataSource.setCOL97(value);
                break;
            }
            case "col98": {
                transDataSource.setCOL98(value);
                break;
            }
            case "col99": {
                transDataSource.setCOL99(value);
                break;
            }
            default: {

            }
        }
    }

    @Override
    public Map<String, String> transDataToHomePageSingleHomepageUse(TransDataSource source, String transType) {
        String resultCode = "0";
        String resuleMsg = "处理成功";
        Map<String, String> resultMap = new HashMap<>();
        MedicalHomePage homePage = null;
        try {
            if (BusiConstants.TRANS_TYPE_1000.equalsIgnoreCase(transType)) {
                homePage = this.copyTransDataToHomePage1000HomepageUse(source);
                this.copyTransDataToHomePageExt1000HomepageUse(source, homePage);
            }
        } catch (Exception e) {
            e.printStackTrace();
            resultCode = "0001";
            resuleMsg = "处理失败";
        }
        resultMap.put("resultCode", resultCode);
        resultMap.put("resuleMsg", resuleMsg);
        return resultMap;
    }

    private void copyTransDataToHomePageExt1000HomepageUse(TransDataSource source, MedicalHomePage homePage) {
        Long transTaskId = source.getTransTaskId();
        Long dataKeyId = source.getDataKeyId();
        TransDataSourceExtend qrySourceExtend = new TransDataSourceExtend();
        qrySourceExtend.setTransTaskId(transTaskId);
        qrySourceExtend.setDataKeyId(dataKeyId);
        List<TransDataSourceExtend> traDataSouExts = traDataSouExtDao.selectTransDataSourceExtendList(qrySourceExtend);
        for (TransDataSourceExtend traDataSouExt : traDataSouExts) {
            this.copyTransDataExtendSign1000HomepageUse(traDataSouExt, homePage);
        }
    }

    private void copyTransDataExtendSign1000HomepageUse(TransDataSourceExtend transExt, MedicalHomePage homePage) {
        String dataType = transExt.getDataType();
        if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO.equalsIgnoreCase(dataType)) {
            this.copyTransDataExtendToDiagSign1000HomepageUse(transExt);
        } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO.equalsIgnoreCase(dataType)) {
            this.copyTransDataExtendToOperSign1000HomepageUse(transExt);
        } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO.equalsIgnoreCase(dataType)) {
            //this.copyTransDataExtendToFeeItemSign1000HomepageUse(transExt);
            this.copyTransDataExtendToFeesItemSign1000HomepageUse(transExt);
        } else {

        }
    }

    /*使用新费用模型*/
    private void copyTransDataExtendToFeesItemSign1000HomepageUse(TransDataSourceExtend transExt) {
        ListFees fees = new ListFees();
        String admissionNo = transExt.getCOL1();
        fees.setAdmissionNo(admissionNo);
        fees.setPtype(transExt.getCOL5());
        fees.setFeeType(transExt.getCOL3());
        fees.setItemId(transExt.getCOL3());
        fees.setItemName(transExt.getCOL4());
        String col2 = transExt.getCOL2();
        if (StringUtils.checkAllNumber(col2)) {
            fees.setCosts(new BigDecimal(col2));
        }
        //修改medicalHomepage中的费用
        if (fees.getFeeType().equals(BusiConstants.LIST_FEE_FEETYPE_10010001)) {
            MedicalHomePage medicalHomePage = new MedicalHomePage();
            medicalHomePage.setAdmissionNo(fees.getAdmissionNo());
            medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
            List<MedicalHomePage> homePages = medicalHomePageDao.selectMedicalHomePageDRGDIPList(medicalHomePage);
            if (!ListUtil.isListEmpty(homePages)) {
                MedicalHomePage medicalHomePage1 = homePages.get(0);
                medicalHomePage1.setTotalAmount(new BigDecimal(col2));
                medicalHomePageDao.updateMedicalHomePage(medicalHomePage1);
            }

        }
        this.copyEntity(fees);
        listFeesService.insertListFees(fees);
    }

    private void copyTransDataExtendToFeeItemSign1000HomepageUse(TransDataSourceExtend transExt) {
        ListFee fee = new ListFee();
        String admissionNo = transExt.getCOL1();
        fee.setAdmissionNo(admissionNo);
        fee.setPTYPE(transExt.getCOL5());
        fee.setFEETYPE(transExt.getCOL3());
        fee.setItemId(transExt.getCOL3());
        fee.setItemName(transExt.getCOL4());
        String col2 = transExt.getCOL2();
        if (StringUtils.checkAllNumber(col2)) {
            fee.setCosts(new BigDecimal(col2));
        }
        //修改medicalHomepage中的费用
        if (fee.getFEETYPE().equals(BusiConstants.LIST_FEE_FEETYPE_69)) {
            MedicalHomePage medicalHomePage = new MedicalHomePage();
            medicalHomePage.setAdmissionNo(fee.getAdmissionNo());
            medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
            List<MedicalHomePage> homePages = medicalHomePageDao.selectMedicalHomePageDRGDIPList(medicalHomePage);
            if (!ListUtil.isListEmpty(homePages)) {
                MedicalHomePage medicalHomePage1 = homePages.get(0);
                medicalHomePage1.setTotalAmount(new BigDecimal(col2));
                medicalHomePageDao.updateMedicalHomePage(medicalHomePage1);
            }

        }
        this.copyEntity(fee);
        listFeeDao.insertListFee(fee);
        ListFeeExt feeExt = new ListFeeExt();
        feeExt.setListFeeId(fee.getListFeeId());
        feeExt.setAdmissionNo(admissionNo);
        this.copyEntity(feeExt);
        listFeeExtDao.insertListFeeExt(feeExt);
    }

    private void copyTransDataExtendToOperSign1000HomepageUse(TransDataSourceExtend transExt) {
        //手术信息位置
        ListOperation oper = new ListOperation();
        oper.setAdmissionNo(transExt.getCOL1());
        //手术时间
        String col3 = transExt.getCOL3();
        if (StringUtils.isNotEmpty(col3)) {
            String col3New = this.getDateNew(col3);
            Date date = DateUtils.parseDate(col3New);
            oper.setOperationDate(date);
        }
        //术者医生姓名
        oper.setOperationDoctorName(transExt.getCOL6());
        //I助
        oper.setFirstOperdoctorname(transExt.getCOL7());
        //II助
        oper.setSecondOperdoctorname(transExt.getCOL8());
        //麻醉方式
        oper.setAnaesthesiaType(transExt.getCOL11());
        //麻醉师
        oper.setAnesthesiologistName(transExt.getCOL12());
        oper.setOperationRecordNo(String.valueOf(transExt.getFileRowId()));
        this.copyEntity(oper);
        listOperationDao.insertListOperation(oper);
        ListOperationDetail operDet = new ListOperationDetail();
        operDet.setAdmissionNo(transExt.getCOL1());
        operDet.setOperationName(transExt.getCOL5());
        //切口等级
        operDet.setOperationIncisionClass(transExt.getCOL9());
        operDet.setOperationLevel(transExt.getCOL4());
        operDet.setOperationHealClass(transExt.getCOL10());
        operDet.setOperationCode(transExt.getCOL2());
        operDet.setIsMajorIden(transExt.getCOL13());
        operDet.setOperationNo(String.valueOf(transExt.getFileRowId()));
        if (oper != null) {
            operDet.setListOperationId(oper.getListOperationId());
        }
        this.copyEntity(operDet);
        listOperationDetailDao.insertListOperationDetail(operDet);
    }

    private void copyTransDataExtendToDiagSign1000HomepageUse(TransDataSourceExtend transExt) {
        HomepageDiagnosises extend = new HomepageDiagnosises();
        extend.setAdmissionNo(transExt.getCOL1());
        extend.setDiagnosisName(transExt.getCOL2());
        extend.setDiagnosisCode(transExt.getCOL3());
        extend.setAdmCondType(transExt.getCOL4());
        extend.setAdmCondName(transExt.getCOL5());
        extend.setDiagnosisType(transExt.getCOL6());
        extend.setDiagnosisTypeName(transExt.getCOL7());
        extend.setMaindiagFlag(transExt.getCOL8());
        extend.setDiagnosisSort(Long.valueOf(transExt.getFileRowId()));
        if (BusiConstants.DIAGNOSIS_TYPE_A10000.equals(transExt.getCOL6()) || BusiConstants.DIAGNOSIS_TYPE_A11000.equals(transExt.getCOL6())) {
            extend.setDiagField(BusiConstants.DIAG_FIELD_1000);
        } else {
            extend.setDiagField(BusiConstants.DIAG_FIELD_2000);
        }
        extend.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        this.copyEntity(extend);
        homepageDiagnosisesService.insertHomepageDiagnosises(extend);
    }

    private MedicalHomePage copyTransDataToHomePage1000HomepageUse(TransDataSource source) {
        //获取病案号
        String admissionNo = source.getCOL8();
        MedicalHomePage home = new MedicalHomePage();
        home.setAdmissionNo(admissionNo);
        home.setStatusCd(2000);
        PatientInfo patient = new PatientInfo();
        MdedrecordsBabyInfo babyInfo = new MdedrecordsBabyInfo();
        babyInfo.setAdmissionNo(admissionNo);
        MdedrecordsBrainInjury brainInjury = new MdedrecordsBrainInjury();
        brainInjury.setAdmissionNo(admissionNo);
        MdedrecordsDischarge discharge = new MdedrecordsDischarge();
        discharge.setAdmissionNo(admissionNo);
//        MdedrecordsNursingDay nursingDay = new MdedrecordsNursingDay();
//        nursingDay.setAdmissionNo(admissionNo);
//        MdedrecordsVent vent = new MdedrecordsVent();
//        vent.setAdmissionNo(admissionNo);
        MedrecordInhospInfo medrecordInhospInfo = new MedrecordInhospInfo();
        medrecordInhospInfo.setAdmissionNo(admissionNo);
        HomepageDiagnosis homepageDiagnosis = new HomepageDiagnosis();
        homepageDiagnosis.setAdmissionNo(admissionNo);
        List<MedrecordDoctorInfo> medrecordDoctorInfos = new ArrayList<>();

        MedrecordQuality medrecordQuality = new MedrecordQuality();
        medrecordQuality.setAdmissionNo(admissionNo);

        // List<HomepageDiagnosisExtend> diagExts = new ArrayList<>();
        // List<ListFee> fees = new ArrayList<>();

        // home.setMedicalRecordId();
        // 机构名称
        String col2 = source.getCOL2();
        if (StringUtils.isNotEmpty(col2)) {
            home.setHospitalName(col2);
        }
        //姓名
        String col3 = source.getCOL3();
        if (StringUtils.isNotEmpty(col3)) {
            home.setPatientName(col3);
            patient.setName(col3);
        }
//性别
        home.setPatientGender(source.getCOL4());
        patient.setGender(source.getCOL4());
        //出生日期
        String col5 = source.getCOL5();
        if (StringUtils.isNotEmpty(col5)) {
            String col5New = this.getDateNew(col5);
            Date date = DateUtils.parseDate(col5New);
            home.setPatientBirthday(date);
            patient.setDateOfBirth(date);
        }
        // 入院时间
        String col6 = source.getCOL6();
        if (StringUtils.isNotEmpty(col6)) {
            Date date = DateUtils.parseDate(col6);
            home.setAdmissionDate(date);
        }
        //主要诊断
        String col7 = source.getCOL7();
        if (StringUtils.isNotEmpty(col7)) {
            home.setDischargeDiseaseId(col7);
            home.setDischargeDiseaseName(getDiagNameByCode(col7));
        }
        //病案号
        String col8 = source.getCOL8();
        if (StringUtils.isNotEmpty(col8)) {
        }
        // 医保支付方式
        String col9 = source.getCOL9();
        if (StringUtils.isNotEmpty(col9)) {
            patient.setHiPaymtd(col9);
        }
        // 现住址
        String col10 = source.getCOL10();
        if (StringUtils.isNotEmpty(col10)) {
            patient.setCurrentAddress(col10);
        }
        //健康卡号
        String col11 = source.getCOL11();
        if (StringUtils.isNotEmpty(col11)) {
            patient.setHealthCardNo(col11);
        }
        // 住院次数
        String col12 = source.getCOL12();
        if (StringUtils.isNotEmpty(col12)) {
            patient.setInHospTimes(Long.parseLong(col12));
        }
        // 年龄
        String col13 = source.getCOL13();
        if (StringUtils.isNotEmpty(col13)) {
            patient.setAge(col13);
        }
        //国籍
        String col14 = source.getCOL14();
        if (StringUtils.isNotEmpty(col14)) {
            patient.setNationality(col14);
        }
        // （年龄不足1周岁）年龄)
        String col15 = source.getCOL15();
        if (StringUtils.isNotEmpty(col15)) {
            patient.setAgeDays(col15);
            babyInfo.setAgeDay(Long.parseLong(col15));
        }
        //新生儿出生体重
        String col16 = source.getCOL16();
        if (StringUtils.isNotEmpty(col16)) {
            home.setNewbornWeight(Long.parseLong(col16));
            babyInfo.setNwbBirWt(Long.parseLong(col16));
        }
        //新生儿入院体重
        String col17 = source.getCOL17();
        if (StringUtils.isNotEmpty(col17)) {
            Long l = Long.valueOf(col17);
            babyInfo.setNwbAdmWt(l);
        }
        //出生地
        String col18 = source.getCOL18();
        if (StringUtils.isNotEmpty(col18)) {
            patient.setBirthAddr(col18);
        }
        //户籍
        String col19 = source.getCOL19();
        if (StringUtils.isNotEmpty(col19)) {
            //分开省市
            String[] strs = col19.split("省");
            if (strs.length >= 2) {
                patient.setResidenceProvince(strs[0]);
                patient.setResidenceCity(strs[1]);
            } else {
                patient.setResidenceProvince(col19);
            }
        }
        //民族
        String col20 = source.getCOL20();
        if (StringUtils.isNotEmpty(col20)) {
            patient.setEthnicity(col20);
        }
        //职业
        String col21 = source.getCOL21();
        if (StringUtils.isNotEmpty(col21)) {
            patient.setOccupationCode(col21);
            patient.setOccupationName(getConfigAttrValue(2022014l, col21));
        }
        //职业代码 和职业重复不处理
        String col22 = source.getCOL22();
        if (StringUtils.isNotEmpty(col22)) {
//            Date date = DateUtils.parseDate(col22);
//            home.setOperatingDate(date);
        }

        //婚姻
        String col23 = source.getCOL23();
        if (StringUtils.isNotEmpty(col23)) {
            home.setMARRIAGE(col23);
            patient.setMaritalStatus(col23);
        }
        //邮编
        String col24 = source.getCOL24();
        if (StringUtils.isNotEmpty(col24)) {
            patient.setResidencePostCode(col24);
        }
        //邮编和上面的邮编放在了不同位置
        String col25 = source.getCOL25();
        if (StringUtils.isNotEmpty(col25)) {
            patient.setPostCode(col24);
        }
        //单位电话
        String col26 = source.getCOL26();
        if (StringUtils.isNotEmpty(col26)) {
            patient.setWorkUnitPhone(col26);
        }
        //邮编和以上不同
        String col27 = source.getCOL27();
        if (StringUtils.isNotEmpty(col27)) {
            patient.setWorkUnitPostCode(col27);
        }
        //联系人姓名
        String col28 = source.getCOL28();
        if (StringUtils.isNotEmpty(col28)) {
            patient.setContactPerson1(col28);
        }
        //关系
        String col29 = source.getCOL29();
        if (StringUtils.isNotEmpty(col29)) {
            patient.setContactPersonRel1(col29);
        }
        //入院途径
        String col30 = source.getCOL30();
        if (StringUtils.isNotEmpty(col30)) {
            medrecordInhospInfo.setInHospChannel(col30);
        }
        //入院时间_时
        String col31 = source.getCOL31();
        if (StringUtils.isNotEmpty(col31)) {
            String col6New = this.getDateNew(col31);
            home.setAdmissionDate(DateUtils.parseDate(col6New + " " + col31 + ":00:00"));
        }


        //32入院科别
        //todo 入院科室名称未导入
        String col32 = source.getCOL32();
        if (StringUtils.isNotEmpty(col32)) {
            home.setImdeptCode(col32);
            String deptName = getDeptNameByCode(col32);
            if (StringUtils.isNotEmpty(deptName)) {
                home.setImdeptCode("A" + col32);
                home.setImdeptName(deptName);
            }
        }
        //33入院病房
        String col33 = source.getCOL33();
        if (StringUtils.isNotEmpty(col33)) {
            medrecordInhospInfo.setRyhospRoom(col33);
        }
        //转科科别
        String col34 = source.getCOL34();
        if (StringUtils.isNotEmpty(col34)) {
            home.setTransferdeptCode(col34);
            String deptName = getDeptNameByCode(col34);
            if (StringUtils.isNotEmpty(deptName)) {
                home.setImdeptCode("A" + col34);
                home.setTransferdeptName(deptName);
            }
        }
        //出院时间部分与出院时间_时合并存储，35、36废弃
        //出院时间
        String col35 = source.getCOL35();
        if (StringUtils.isNotEmpty(col35)) {
            String col35New = this.getDateNew(col35);
            home.setDischargeDate(DateUtils.parseDate(col35New));
        }
        //重复出院时间，不做处理
        String col36 = source.getCOL36();
        if (StringUtils.isNotEmpty(col36)) {
            //
        }

        //出院时间_时
        String col37 = source.getCOL37();
        if (StringUtils.isNotEmpty(col37)) {
            String col37New = this.getDateNew(col37);
            home.setDischargeDate(DateUtils.parseDate(col37New + " " + col37 + ":00:00"));
        }

        //出院科别
        //todo 此处未添加出院科室名称
        String col38 = source.getCOL38();
        if (StringUtils.isNotEmpty(col38)) {
            home.setDeptCode(col38);
            String deptName = getDeptNameByCode(col38);
            if (StringUtils.isNotEmpty(deptName)) {
                home.setTransferdeptCode("A" + col38);
                home.setTransferdeptName(deptName);
            }
        }

        //出院病房
        String col39 = source.getCOL39();
        if (StringUtils.isNotEmpty(col39)) {
            medrecordInhospInfo.setCyhospRoom(col39);
        }

        //实际住院天数
        String col40 = source.getCOL40();
        if (StringUtils.isNotEmpty(col40)) {
            medrecordInhospInfo.setActualzyday(Long.parseLong(col40));
        }


        //41住院天数
        String col41 = source.getCOL41();
        if (StringUtils.isNotEmpty(col41)) {
            home.setHospitalTime(Integer.parseInt(col41));
        }

        // 错误补充92-97
        //中毒外部原因
        String col71 = source.getCOL71();
        if (StringUtils.isNotEmpty(col71)) {
            homepageDiagnosis.setDamageName(col71);
        }
        //H23(损伤中毒原因疾病编码)
        String col72 = source.getCOL72();
        if (StringUtils.isNotEmpty(col72)) {
            homepageDiagnosis.setDamageCode(col72);
        }
        //BLZD(病理诊断)
        String col73 = source.getCOL73();
        if (StringUtils.isNotEmpty(col73)) {
            homepageDiagnosis.setPathologyDiagName(col73);
        }
        //JBMM(病理疾病编码)
        String col74 = source.getCOL74();
        if (StringUtils.isNotEmpty(col74)) {
            homepageDiagnosis.setPathologyDiagCode(col74);
        }
        //BLH(病理号)
        String col75 = source.getCOL75();
        if (StringUtils.isNotEmpty(col75)) {
            homepageDiagnosis.setPathologyNo(col75);
        }
        //        97-114
//        对应41-59
        //YWGM(药物过敏)
        String col42 = source.getCOL42();
        if (StringUtils.isNotEmpty(col42)) {
            home.setIsDrugAllergy(col42);
        }
        //GMYW(过敏药物)
        // todo 未添加过敏药物编码
        String col43 = source.getCOL43();
        if (StringUtils.isNotEmpty(col43)) {
            home.setAllergyDrugName(col43);
        }
        //SWHZSJ(死亡患者尸检标志)
        String col44 = source.getCOL44();
        if (StringUtils.isNotEmpty(col44)) {
            homepageDiagnosis.setAutopsy(col44);
        }
        //XX(血型)
        String col45 = source.getCOL45();
        if (StringUtils.isNotEmpty(col45)) {
            patient.setAboBloodType(col45);
            //patient.setAboBloodType(getConfigAttrValue(20220114l, col45));
        }
        //RH(Rh)
        String col46 = source.getCOL46();
        if (StringUtils.isNotEmpty(col46)) {
            patient.setRhBloodType(col46);
            //patient.setRhBloodType(getConfigAttrValue(20220115l, col46));
        }
        //KZR(科主任)
        //未引入医生编码
        String col47 = source.getCOL47();
        if (StringUtils.isNotEmpty(col47)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("KZR");
            mdedrecordsDoctorInfo.setDoctorName(col47);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }

//ZRYS(主任（副主任）医师)
        String col48 = source.getCOL48();
        if (StringUtils.isNotEmpty(col48)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("ZRYS");
            mdedrecordsDoctorInfo.setDoctorName(col48);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }
        //ZZYS(主治医师)
        String col49 = source.getCOL49();
        if (StringUtils.isNotEmpty(col49)) {
            //添加主治医师为主诊医师
            home.setDoctorName(col49);
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("ZZYS");
            mdedrecordsDoctorInfo.setDoctorName(col49);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }

        //ZYYS(住院医师)
        String col50 = source.getCOL50();
        if (StringUtils.isNotEmpty(col50)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("ZYYS");
            mdedrecordsDoctorInfo.setDoctorName(col50);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }
        //ZRHS(责任护士)
        String col51 = source.getCOL51();
        if (StringUtils.isNotEmpty(col51)) {
            home.setRespNursName(col51);
        }
        //JXYS(进修医师)
        String col52 = source.getCOL52();
        if (StringUtils.isNotEmpty(col52)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("JXYS");
            mdedrecordsDoctorInfo.setDoctorName(col52);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }
        //SXYS(实习医师)
        String col53 = source.getCOL53();
        if (StringUtils.isNotEmpty(col53)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("SXYS");
            mdedrecordsDoctorInfo.setDoctorName(col53);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }
        //BMY(编码员)
        String col54 = source.getCOL54();
        if (StringUtils.isNotEmpty(col54)) {
            home.setCreateStaff(col54);
        }
        //BAZL(病案质量)
        String col55 = source.getCOL55();
        if (StringUtils.isNotEmpty(col55)) {
            medrecordQuality.setMdedrecordsQualCode(col55);
            medrecordQuality.setMdedrecordsQualName(getConfigAttrValue(2022015l, col55));
        }
        //ZKYS(质控医师)
        String col56 = source.getCOL56();
        if (StringUtils.isNotEmpty(col56)) {
            medrecordQuality.setQualDoctorName(col56);
        }
        //ZKHS(质控护士)
        String col57 = source.getCOL57();
        if (StringUtils.isNotEmpty(col57)) {
            medrecordQuality.setQualNurseName(col57);
        }
        //ZKRQ(质控日期)
        String col58 = source.getCOL58();
        if (StringUtils.isNotEmpty(col58)) {
            Date date = DateUtils.parseDate(col58);
            medrecordQuality.setQualDoctorTime(date);
        }

        //192-202
        //59-69
        //离院方式
        String col59 = source.getCOL59();
        if (StringUtils.isNotEmpty(col59)) {
            home.setLeaveHospitalType(col59);
        }
//YZZY_YLJG(医嘱转院，拟接收医疗机构名称)
        String col60 = source.getCOL60();
        if (StringUtils.isNotEmpty(col60)) {
            discharge.setTownsJgmc(col60);
        }
        //WSY_YLJG(医嘱转社区卫生服务机构/乡镇卫生院，拟接收医疗机构名称)
        String col61 = source.getCOL61();
        if (StringUtils.isNotEmpty(col61)) {
            discharge.setWsyJgmc(col61);
        }
        //SFZZYJH(是否有出院31天内再入院计划)
        String col62 = source.getCOL62();
        if (StringUtils.isNotEmpty(col62)) {
            discharge.setDscgDaysRinpFlag(col62);
        }

        //MD(目的(出院31天内再入院计划))
        String col63 = source.getCOL63();
        if (StringUtils.isNotEmpty(col63)) {
            discharge.setRinpPup(col63);
        }
        /**颅脑损伤患者昏迷 mdedrecords_brain_injury*/
        String col64 = source.getCOL64();
        String col65 = source.getCOL65();
        String col66 = source.getCOL66();
        String col67 = source.getCOL67();
        String col68 = source.getCOL68();
        String col69 = source.getCOL69();
        if (StringUtils.isNotEmpty(col64) || StringUtils.isNotEmpty(col65) || StringUtils.isNotEmpty(col66)
                || StringUtils.isNotEmpty(col67) || StringUtils.isNotEmpty(col68) || StringUtils.isNotEmpty(col69)) {
            if (StringUtils.checkAllNumber(col64)) {
                brainInjury.setBrainInjuryBDay(Long.valueOf(col64));
            }
            if (StringUtils.checkAllNumber(col65)) {
                brainInjury.setBrainInjuryBHour(Long.valueOf(col65));
            }
            if (StringUtils.checkAllNumber(col66)) {
                brainInjury.setBrainInjuryBMin(Long.valueOf(col66));
            }
            if (StringUtils.checkAllNumber(col67)) {
                brainInjury.setBrainInjuryDDay(Long.valueOf(col67));
            }
            if (StringUtils.checkAllNumber(col68)) {
                brainInjury.setBrainInjuryDHour(Long.valueOf(col68));
            }
            if (StringUtils.checkAllNumber(col69)) {
                brainInjury.setBrainInjuryDMin(Long.valueOf(col69));
            }
        }
        //住院流水号
        String col76 = source.getCOL76();
        if (StringUtils.isNotEmpty(col76)) {
            home.setHospitalizedNo(col76);
        }
        //定点医疗机构代码
        String col77 = source.getCOL77();
        if (StringUtils.isNotEmpty(col77)) {
            //未处理
        }
        //定点医疗机构名称
        String col78 = source.getCOL78();
        if (StringUtils.isNotEmpty(col78)) {
            //未处理
        }
        //组织结构代码
        String col79 = source.getCOL79();
        if (StringUtils.isNotEmpty(col79)) {
            home.setHospitalId(col79);
        }
        //年龄（月）
        String col80 = source.getCOL80();
        if (StringUtils.isNotEmpty(col80)) {
            //未处理
        }
        //身份证号
        String col81 = source.getCOL81();
        if (StringUtils.isNotEmpty(col81)) {
            home.setPatientIdno(col81);
        }
        //电话(本人电话)
        String col82 = source.getCOL82();
        if (StringUtils.isNotEmpty(col82)) {
            patient.setPhoneNo(col82);
        }
        //电话（联系人1电话）
        String col83 = source.getCOL83();
        if (StringUtils.isNotEmpty(col83)) {
            patient.setContactPhoneNo1(col83);
        }
        //户口地址
        String col84 = source.getCOL84();
        if (StringUtils.isNotEmpty(col84)) {
            //未处理
            //分开省市
            String[] strs = col84.split("省");
            if (strs.length >= 2) {
                patient.setResidenceProvince(strs[0]);
                if (StringUtils.isNotEmpty(strs[1])) {
                    String[] strs1 = strs[1].split("市");
                    if (strs1.length >= 2) {
                        patient.setResidenceCity(strs1[0]);
                        patient.setResidenceCity(strs1[1]);
                    } else {
                        patient.setResidenceCity(strs[0]);
                    }
                }
            } else {
                patient.setResidenceProvince(col84);
            }
        }
        //工作单位及地址
        String col85 = source.getCOL85();
        if (StringUtils.isNotEmpty(col85)) {
            patient.setWorkUnitName(col85);
        }
        //地址
        //工作单位及地址
        String col86 = source.getCOL86();
        if (StringUtils.isNotEmpty(col86)) {
            patient.setWorkUnitAddr(col86);
        }
        this.copyEntity(patient);
        patientInfoDao.insertPatientInfo(patient);
        PatientInfo updatePatient = new PatientInfo();
        updatePatient.setPatientId(String.valueOf(patient.getPatientInfoId()));
        updatePatient.setPatientInfoId(patient.getPatientInfoId());
        patientInfoDao.updatePatientInfo(updatePatient);
        home.setMedicalRecordId(admissionNo);
        home.setPatientId(String.valueOf(patient.getPatientInfoId()));
        this.copyEntity(home);
        medicalHomePageDao.insertMedicalHomePage(home);
        queryMedicalService.addQueryMedical(home);

        babyInfo.setMedicalHomePageId(home.getMedicalHomePageId());
        babyInfo.setMdedrecordsInfoId(home.getMedicalHomePageId());
        this.copyEntity(babyInfo);
        babyInfoDao.insertMdedrecordsBabyInfo(babyInfo);

        brainInjury.setMedicalHomePageId(home.getMedicalHomePageId());
        brainInjury.setMdedrecordsInfoId(home.getMedicalHomePageId());
        this.copyEntity(brainInjury);
        brainInjuryDao.insertMdedrecordsBrainInjury(brainInjury);

        discharge.setMedicalHomePageId(home.getMedicalHomePageId());
        discharge.setMdedrecordsInfoId(home.getMedicalHomePageId());
        this.copyEntity(discharge);
        dischargeDao.insertMdedrecordsDischarge(discharge);

        medrecordInhospInfo.setMedicalHomePageId(home.getMedicalHomePageId());
        //medrecordInhospInfo.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(medrecordInhospInfo);
        medrecordInhospInfoDao.insertMedrecordInhospInfo(medrecordInhospInfo);

        //homepageDiagnosis.setMedicalHomePageId(home.getMedicalHomePageId());
        //homepageDiagnosis.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(homepageDiagnosis);
        homepageDiagnosisDao.insertHomepageDiagnosis(homepageDiagnosis);

        for (MedrecordDoctorInfo medrecordDoctorInfo : medrecordDoctorInfos) {
            medrecordDoctorInfo.setMedicalHomePageId(home.getMedicalHomePageId());
            this.copyEntity(medrecordDoctorInfo);
            medrecordDoctorInfoDao.insertMedrecordDoctorInfo(medrecordDoctorInfo);
        }

        medrecordQuality.setMedicalHomePageId(home.getMedicalHomePageId());
        //medrecordQuality.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(medrecordQuality);
        medrecordQualityDao.insertMedrecordQuality(medrecordQuality);

        return home;
    }

    //不能识别为日期的格式替换为日期
    private String getDateNew(String date) {
        char[] chars = date.toCharArray();
        String dateNew = "";
        if (date.length() == 8) {
            dateNew = new String("" + chars[0] + chars[1] + chars[2] + chars[3] + "-" + chars[4] + chars[5] + "-" + chars[6] + chars[7]);
        } else {
            dateNew = date;
        }
        return dateNew;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Map<String, String> transDataToHomePageHomepageUse(TransDataSource transDataSource, String transType) {
        /**
         * 1、校验参数
         * 2、根据参数查询符合条件的数据
         * 3、循环处理，对于单条数据进行处理
         * 4、处理完成数据进行修改状态
         * 5、返回处理结果
         */
        String resultCode = "0";
        String resuleMsg = "处理成功";
        Map<String, String> resultMap = new HashMap<>();
        //1、校验参数
        Long transTaskId = transDataSource.getTransTaskId();
        if (transTaskId == null) {
            // 返回错误
            resultCode = "0001";
            resuleMsg = "参数transTaskId必须填写，请确认！";
            resultMap.put("resultCode", resultCode);
            resultMap.put("resuleMsg", resuleMsg);
            return resultMap;
        }
        // TODO 其他参数待确认
        //2、根据参数查询符合条件的数据
        transDataSource.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<TransDataSource> transDataSources = selectTransDataSourceList(transDataSource);
        if (ListUtil.isListEmpty(transDataSources)) {
            resultCode = "0002";
            resuleMsg = "根据条件没有查询到等待转换的数据参数，请确认！";
            resultMap.put("resultCode", resultCode);
            resultMap.put("resuleMsg", resuleMsg);
            return resultMap;
        }
        List<TransDataSource> successData = new ArrayList<>();
        //3、循环处理，对于单条数据进行处理

        for (TransDataSource source : transDataSources) {
            Map<String, String> transMap = this.transDataToHomePageSingleHomepageUse(source, BusiConstants.TRANS_TYPE_1000);
            String result = transMap.get("resultCode");
            if ("0".equalsIgnoreCase(result)) {
                successData.add(source);
            }
        }
        //  4、处理完成数据进行修改状态
        for (TransDataSource source : transDataSources) {
            this.dealTransDataStatusSingle(source);
        }
        //5、返回处理结果
        resultMap.put("resultCode", resultCode);
        resultMap.put("resuleMsg", resuleMsg);
        return resultMap;
    }

    /*循环转化tranData数据到kc表里*/
    private Map<String, String> transDataToHomePageSingleKcUse(TransDataSource source, TransDataSourceExtendNd transNd, String transType) {
        String resultCode = "0";
        String resuleMsg = "处理成功";
        Map<String, String> resultMap = new HashMap<>();
        MedicalHomePage homePage = null;
        try {
            if (BusiConstants.TRANS_TYPE_1000.equalsIgnoreCase(transType)) {
                homePage = this.copyTransDataToHomePage1000KcUse(source, transNd);
                //  homePage = this.copyTransDataToHomePage1000HomepageUse(source);
                this.copyTransDataToHomePageExt1000KcUse(source, homePage);
                //  this.copyTransDataToHomePageExt1000HomepageUse(source, homePage);
            }
        } catch (Exception e) {
            e.printStackTrace();
            resultCode = "0001";
            resuleMsg = "处理失败";
        }
        resultMap.put("resultCode", resultCode);
        resultMap.put("resuleMsg", resuleMsg);
        return resultMap;
    }

    /*kc表转化为MedicalHomepage其他表*/
    private void copyTransDataToHomePageExt1000KcUse(TransDataSource source, MedicalHomePage homePage) {
        Long transTaskId = source.getTransTaskId();
        Long dataKeyId = source.getDataKeyId();
        TransDataSourceExtend qrySourceExtend = new TransDataSourceExtend();
        qrySourceExtend.setTransTaskId(transTaskId);
        qrySourceExtend.setDataKeyId(dataKeyId);
        List<TransDataSourceExtend> traDataSouExts = traDataSouExtDao.selectTransDataSourceExtendList(qrySourceExtend);
        for (TransDataSourceExtend traDataSouExt : traDataSouExts) {
            //  this.copyTransDataExtendSign1000HomepageUse(traDataSouExt, homePage);
            this.copyTransDataExtendSign1000KcUse(traDataSouExt, homePage);
        }
    }

    /*kc用转化诊断、手术、费用表*/
    private void copyTransDataExtendSign1000KcUse(TransDataSourceExtend transExt, MedicalHomePage homePage) {
        String dataType = transExt.getDataType();
        if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO.equalsIgnoreCase(dataType)) {
            this.copyTransDataExtendToDiagSign1000KcUse(transExt);
        } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO.equalsIgnoreCase(dataType)) {
            this.copyTransDataExtendToOperSign1000KcUse(transExt);
        } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO.equalsIgnoreCase(dataType)) {
            // this.copyTransDataExtendToFeeItemSign1000KcUse(transExt);
            this.copyTransDataExtendToFeesItemSign1000KcUse(transExt);
        } else {

        }
    }

    /*使用新费用模型转换费用数据*/
    private void copyTransDataExtendToFeesItemSign1000KcUse(TransDataSourceExtend transExt) {
        ListFees fees = new ListFees();
        String admissionNo = transExt.getCOL1();
        fees.setAdmissionNo(admissionNo);
        fees.setPtype(transExt.getCOL5());
        fees.setFeeType(transExt.getCOL3());
        fees.setItemId(transExt.getCOL3());
        fees.setItemName(transExt.getCOL4());
        String col2 = transExt.getCOL2();
        if (StringUtils.checkAllNumber(col2)) {
            fees.setCosts(new BigDecimal(col2));
        }
        if (StringUtils.isNotEmpty(transExt.getCOL6())) {
            fees.setItemClaaSumfee(new BigDecimal(transExt.getCOL6()));
            fees.setItemClaaAmt(new BigDecimal(transExt.getCOL6()));
        }
        if (StringUtils.isNotEmpty(transExt.getCOL7())) {
            fees.setItemClabAmt(new BigDecimal(transExt.getCOL7()));
        }
        if (StringUtils.isNotEmpty(transExt.getCOL8())) {
            fees.setItemFulamtOwnpayAmt(new BigDecimal(transExt.getCOL8()));
            fees.setItemOwnpayAmt(new BigDecimal(transExt.getCOL8()));
        }
        if (StringUtils.isNotEmpty(transExt.getCOL9())) {
            fees.setItemOthAmt(new BigDecimal(transExt.getCOL9()));
        }
        fees.setAdmissionNo(admissionNo);
        //修改medicalHomepage中的费用
        if (fees.getFeeType().equals(BusiConstants.LIST_FEE_FEETYPE_10010001)) {
            MedicalHomePage medicalHomePage = new MedicalHomePage();
            medicalHomePage.setAdmissionNo(fees.getAdmissionNo());
            medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
            List<MedicalHomePage> homePages = medicalHomePageDao.selectMedicalHomePageDRGDIPList(medicalHomePage);
            if (!ListUtil.isListEmpty(homePages)) {
                MedicalHomePage medicalHomePage1 = homePages.get(0);
                medicalHomePage1.setTotalAmount(new BigDecimal(col2));
                medicalHomePageDao.updateMedicalHomePage(medicalHomePage1);
            }

        }
        CommonUtils.copyEntity(fees);
        listFeesService.insertListFees(fees);
    }

    /*kc用转化费用数据*/
    private void copyTransDataExtendToFeeItemSign1000KcUse(TransDataSourceExtend transExt) {
        ListFee fee = new ListFee();
        String admissionNo = transExt.getCOL1();
        fee.setAdmissionNo(admissionNo);
        fee.setPTYPE(transExt.getCOL5());
        fee.setFEETYPE(transExt.getCOL3());
        fee.setItemId(transExt.getCOL3());
        fee.setItemName(transExt.getCOL4());
        String col2 = transExt.getCOL2();
        if (StringUtils.checkAllNumber(col2)) {
            fee.setCosts(new BigDecimal(col2));
        }
        //修改medicalHomepage中的费用
        if (fee.getFEETYPE().equals(BusiConstants.LIST_FEE_FEETYPE_69)) {
            MedicalHomePage medicalHomePage = new MedicalHomePage();
            medicalHomePage.setAdmissionNo(fee.getAdmissionNo());
            medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
            List<MedicalHomePage> homePages = medicalHomePageDao.selectMedicalHomePageDRGDIPList(medicalHomePage);
            if (!ListUtil.isListEmpty(homePages)) {
                MedicalHomePage medicalHomePage1 = homePages.get(0);
                medicalHomePage1.setTotalAmount(new BigDecimal(col2));
                medicalHomePageDao.updateMedicalHomePage(medicalHomePage1);
            }

        }
        this.copyEntity(fee);
        listFeeDao.insertListFee(fee);
        ListFeeExt feeExt = new ListFeeExt();
        feeExt.setListFeeId(fee.getListFeeId());
        if (StringUtils.isNotEmpty(transExt.getCOL6())) {
            feeExt.setItemClaaSumfee(new BigDecimal(transExt.getCOL6()));
            feeExt.setItemClaaAmt(new BigDecimal(transExt.getCOL6()));
        }
        if (StringUtils.isNotEmpty(transExt.getCOL7())) {
            feeExt.setItemClabAmt(new BigDecimal(transExt.getCOL7()));
        }
        if (StringUtils.isNotEmpty(transExt.getCOL8())) {
            feeExt.setItemFulamtOwnpayAmt(new BigDecimal(transExt.getCOL8()));
            feeExt.setItemOwnpayAmt(new BigDecimal(transExt.getCOL8()));
        }
        if (StringUtils.isNotEmpty(transExt.getCOL9())) {
            feeExt.setItemOthAmt(new BigDecimal(transExt.getCOL9()));
        }
        feeExt.setAdmissionNo(admissionNo);
        this.copyEntity(feeExt);
        listFeeExtDao.insertListFeeExt(feeExt);
    }

    /*kc用转化手术数据*/
    private void copyTransDataExtendToOperSign1000KcUse(TransDataSourceExtend transExt) {

        //手术信息位置
        ListOperation oper = new ListOperation();
        oper.setAdmissionNo(transExt.getCOL1());
        //手术时间
        String col4 = transExt.getCOL4();
        if (StringUtils.isNotEmpty(col4)) {
//            String col3New = this.getDateNew(col4);
            Date date = DateUtils.parseDate(col4);
            oper.setOperationDate(date);
        }
        //术者医生姓名
        oper.setOperationDoctorName(transExt.getCOL6());
        //术者医师代码
        oper.setOperationDoctorCode(transExt.getCOL7());
//        //II助
//        oper.setSecondOperdoctorname(transExt.getCOL8());
        //麻醉方式
        oper.setAnaesthesiaType(transExt.getCOL5());
        //麻醉师
        oper.setAnesthesiologistName(transExt.getCOL8());
        oper.setAnesthesiologistCode(transExt.getCOL9());
        oper.setOperationRecordNo(String.valueOf(transExt.getFileRowId()));
        this.copyEntity(oper);
        listOperationDao.insertListOperation(oper);
        ListOperationDetail operDet = new ListOperationDetail();
        operDet.setAdmissionNo(transExt.getCOL1());
//        operDet.setOperationName(transExt.getCOL5());
//        //切口等级
//        operDet.setOperationIncisionClass(transExt.getCOL9());
//        operDet.setOperationLevel(transExt.getCOL4());
//        operDet.setOperationHealClass(transExt.getCOL10());
        //手术编码
        operDet.setOperationCode(transExt.getCOL3());
        //手术名称
        operDet.setOperationName(transExt.getCOL2());
        operDet.setIsMajorIden(transExt.getCOL10());
        if (StringUtils.isNotEmpty(transExt.getCOL11())) {
            operDet.setOperField(transExt.getCOL11());
        }
        operDet.setOperationNo(String.valueOf(transExt.getFileRowId()));
        if (oper != null) {
            operDet.setListOperationId(oper.getListOperationId());
        }
        this.copyEntity(operDet);
        listOperationDetailDao.insertListOperationDetail(operDet);
    }

    /*kc用转化诊断数据*/
    private void copyTransDataExtendToDiagSign1000KcUse(TransDataSourceExtend transExt) {

        HomepageDiagnosises extend = new HomepageDiagnosises();
        extend.setAdmissionNo(transExt.getCOL1());
        extend.setDiagnosisName(transExt.getCOL2());
        extend.setDiagnosisCode(transExt.getCOL3());
        extend.setAdmCondType(transExt.getCOL4());
        extend.setAdmCondName(transExt.getCOL5());
        extend.setDiagnosisType(transExt.getCOL6());
        extend.setDiagnosisTypeName(transExt.getCOL7());
        extend.setMaindiagFlag(transExt.getCOL8());
        extend.setDiagnosisSort(Long.valueOf(transExt.getFileRowId()));
        if (BusiConstants.DIAGNOSIS_TYPE_A10000.equals(transExt.getCOL6()) || BusiConstants.DIAGNOSIS_TYPE_A11000.equals(transExt.getCOL6())) {
            extend.setDiagField(BusiConstants.DIAG_FIELD_1000);
        } else {
            extend.setDiagField(BusiConstants.DIAG_FIELD_2000);
        }
        extend.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        this.copyEntity(extend);
        homepageDiagnosisesService.insertHomepageDiagnosises(extend);
    }

    /*kc表转化为medicalHomepage主表*/
    private MedicalHomePage copyTransDataToHomePage1000KcUse(TransDataSource source, TransDataSourceExtendNd transNd) {
        //获取病案号
        String admissionNo = source.getCOL5();
        MedicalHomePage home = new MedicalHomePage();
        home.setAdmissionNo(admissionNo);
        home.setStatusCd(4000);
        PatientInfo patient = new PatientInfo();
        MdedrecordsBabyInfo babyInfo = new MdedrecordsBabyInfo();
        babyInfo.setAdmissionNo(admissionNo);
        MdedrecordsIcu icu = new MdedrecordsIcu();
        icu.setAdmissionNo(admissionNo);
        MdedrecordsBoold boold = new MdedrecordsBoold();
        boold.setAdmissionNo(admissionNo);
        MdedrecordsBrainInjury brainInjury = new MdedrecordsBrainInjury();
        brainInjury.setAdmissionNo(admissionNo);
        MdedrecordsDischarge discharge = new MdedrecordsDischarge();
        discharge.setAdmissionNo(admissionNo);
        MdedrecordsNursingDay nursingDay = new MdedrecordsNursingDay();
        nursingDay.setAdmissionNo(admissionNo);
        MdedrecordsVent vent = new MdedrecordsVent();
        vent.setAdmissionNo(admissionNo);
        MedrecordInhospInfo medrecordInhospInfo = new MedrecordInhospInfo();
        medrecordInhospInfo.setAdmissionNo(admissionNo);
        HomepageDiagnosis homepageDiagnosis = new HomepageDiagnosis();
        homepageDiagnosis.setAdmissionNo(admissionNo);
        List<MedrecordDoctorInfo> medrecordDoctorInfos = new ArrayList<>();

        MedrecordQuality medrecordQuality = new MedrecordQuality();
        medrecordQuality.setAdmissionNo(admissionNo);

        // List<HomepageDiagnosisExtend> diagExts = new ArrayList<>();
        // List<ListFee> fees = new ArrayList<>();
        // home.setMedicalRecordId();
        // 机构名称
        String col1 = source.getCOL1();
        if (StringUtils.isNotEmpty(col1)) {
            home.setHospitalName(col1);
        }
        // 机构名称
        String col2 = source.getCOL2();
        if (StringUtils.isNotEmpty(col2)) {
            home.setHospitalId(col2);
        }
        //医保结算等级
        String col3 = source.getCOL3();
        if (StringUtils.isNotEmpty(col3)) {
            patient.setHiSetlLv(col3);
        }
        //医保编号
        String col4 = source.getCOL4();
        if (StringUtils.isNotEmpty(col4)) {
            patient.setInsuranceNo(col4);
        }
//        //病案号
        String col5 = source.getCOL5();
        if (StringUtils.isNotEmpty(col5)) {

        }
        //申报时间
        String col6 = source.getCOL6();
        if (StringUtils.isNotEmpty(col6)) {
            Date date = DateUtils.parseDate(col6);
            home.setIsUploadDate(date);
        }
        //姓名
        String col7 = source.getCOL7();
        if (StringUtils.isNotEmpty(col7)) {
            patient.setName(col7);
        }
        //性别
        String col8 = source.getCOL8();
        if (StringUtils.isNotEmpty(col8)) {
            home.setPatientGender(col8);
        }
        //出生日期
        String col9 = source.getCOL9();
        if (StringUtils.isNotEmpty(col9)) {
            String col9New = this.getDateNew(col9);
            Date date = DateUtils.parseDate(col9New);
            home.setPatientBirthday(date);
            patient.setDateOfBirth(date);
        }
        //年龄
        String col10 = source.getCOL10();
        if (StringUtils.isNotEmpty(col10)) {
            patient.setAge(col10);
        }
        //年龄不足一周岁年龄
        String col11 = source.getCOL11();
        if (StringUtils.isNotEmpty(col11)) {
            patient.setAgeDays(col11);
            babyInfo.setAgeDay(Long.parseLong(col11));
        }
        //国籍
        String col12 = source.getCOL12();
        if (StringUtils.isNotEmpty(col12)) {
            patient.setNationality(col12);
        }
        //民族
        String col13 = source.getCOL13();
        if (StringUtils.isNotEmpty(col13)) {
            patient.setEthnicity(col13);
        }
        //患者证件类别
        String col14 = source.getCOL14();
        if (StringUtils.isNotEmpty(col14)) {
            patient.setCertificateType(col14);
        }
        //职业
        String col15 = source.getCOL15();
        if (StringUtils.isNotEmpty(col15)) {
            patient.setOccupationCode(col15);
            patient.setOccupationName(getConfigAttrValue(2022014L, col15));
        }
        //现住址-省
        String address = "";
        String col16 = source.getCOL16();
        if (StringUtils.isNotEmpty(col16)) {
            String value = getConfigAttrValue(20220119L, col16);
            address = address + value;
        }
        //现住址-市
        String col17 = source.getCOL17();
        if (StringUtils.isNotEmpty(col17)) {
            String value = getConfigAttrValue(20220119L, col17);
            address = address + value;
        }
        //现住址-县
        String col18 = source.getCOL18();
        if (StringUtils.isNotEmpty(col18)) {
            String value = getConfigAttrValue(20220119L, col18);
            address = address + value;
        }
        //现住址-门牌号
        String col19 = source.getCOL19();
        if (StringUtils.isNotEmpty(col19)) {
            address = address + col19;
            patient.setCurrentAddress(address);
        }
        //工作单位名称
        String col20 = source.getCOL20();
        if (StringUtils.isNotEmpty(col20)) {
            patient.setWorkUnitName(col20);
            patient.setEthnicity(col20);
        }
        //工作单位地址
        String col21 = source.getCOL21();
        if (StringUtils.isNotEmpty(col21)) {
            patient.setWorkUnitAddr(col21);
        }
        //单位电话
        String col22 = source.getCOL22();
        if (StringUtils.isNotEmpty(col22)) {
            patient.setWorkUnitPhone(col22);
        }

        //工作单位邮编
        String col23 = source.getCOL23();
        if (StringUtils.isNotEmpty(col23)) {
            patient.setWorkUnitPostCode(col23);
        }
        //联系人姓名
        String col24 = source.getCOL24();
        if (StringUtils.isNotEmpty(col24)) {
            patient.setContactPerson1(col24);
        }
        String contactAddress = "";
        //联系人-省
        String col25 = source.getCOL25();
        if (StringUtils.isNotEmpty(col25)) {
            contactAddress = contactAddress + col25;
        }
        //联系人地址-市
        String col26 = source.getCOL26();
        if (StringUtils.isNotEmpty(col26)) {
            contactAddress = contactAddress + col26;
        }
        //联系人地址-县
        String col27 = source.getCOL27();
        if (StringUtils.isNotEmpty(col27)) {
            contactAddress = contactAddress + col27;
        }
        //联系人地址-门牌号
        String col28 = source.getCOL28();
        if (StringUtils.isNotEmpty(col28)) {
            contactAddress = contactAddress + col28;
            patient.setContactCurrentAddress1(contactAddress);
        }
        //联系人电话
        String col29 = source.getCOL29();
        if (StringUtils.isNotEmpty(col29)) {
            patient.setContactPhoneNo1(col29);
        }
        //医保类型
        String col30 = source.getCOL30();
        if (StringUtils.isNotEmpty(col30)) {
            patient.setInsuranceType(col30);
        }
        //特殊人员类型
        String col31 = source.getCOL31();
        if (StringUtils.isNotEmpty(col31)) {
            patient.setSpPsnType(col31);
        }

        //参保地
        String col32 = source.getCOL32();
        if (StringUtils.isNotEmpty(col32)) {
            home.setAreaId(col32);
        }
        //新生儿入院类型
        String col33 = source.getCOL33();
        if (StringUtils.isNotEmpty(col33)) {
            babyInfo.setNwbAdmType(col33);
        }
        //新生儿出生体重
        String col34 = source.getCOL34();
        if (StringUtils.isNotEmpty(col34)) {
            babyInfo.setNwbBirWt(Long.parseLong(col34));
            home.setNewbornWeight(Long.parseLong(col34));
        }
        //新生儿入院体重
        String col35 = source.getCOL35();
        if (StringUtils.isNotEmpty(col35)) {
            babyInfo.setInHospWeight(Long.parseLong(col35));
            babyInfo.setNwbAdmWt(Long.parseLong(col35));
        }
        /*第一部分结束*/
        //住院医疗类型
        String col36 = source.getCOL36();
        if (StringUtils.isNotEmpty(col36)) {
            home.setIptMedType(col36);
        }

        //入院途径
        String col37 = source.getCOL37();
        if (StringUtils.isNotEmpty(col37)) {
            home.setClaimTypeId(col37);
        }

        //治疗类别
        String col38 = source.getCOL38();
        if (StringUtils.isNotEmpty(col38)) {
            home.setTrtType(col38);
        }

        //入院时间
        String col39 = source.getCOL39();
        if (StringUtils.isNotEmpty(col39)) {
            Date date = DateUtils.parseDate(col39);
            home.setAdmissionDate(date);
        }

        //入院科别名称
        String col40 = source.getCOL40();
        if (StringUtils.isNotEmpty(col40)) {
            home.setImdeptName(col40);
        }

        //入院科别代码
        String col41 = source.getCOL41();
        if (StringUtils.isNotEmpty(col41)) {
            home.setImdeptCode(col41);
        }
        //转科科别名称
        String col42 = source.getCOL42();
        if (StringUtils.isNotEmpty(col42)) {
            home.setTransferdeptName(col42);
        }
        //转科科别代码
        String col43 = source.getCOL43();
        if (StringUtils.isNotEmpty(col43)) {
            home.setTransferdeptCode(col43);
        }

        //出院时间
        String col44 = source.getCOL44();
        if (StringUtils.isNotEmpty(col44)) {
            Date date = DateUtils.parseDate(col44);
            home.setAdmissionDate(date);
        }
//出院科别名称
        String col45 = source.getCOL45();
        if (StringUtils.isNotEmpty(col45)) {
            home.setDeptName(col45);
        }
        //出院科别代码
        String col46 = source.getCOL46();
        if (StringUtils.isNotEmpty(col46)) {
            home.setDeptName(col46);
        }
        //实际住院天数
        String col47 = source.getCOL47();
        if (StringUtils.isNotEmpty(col47)) {
            home.setHospitalTime(Integer.parseInt(col47));
        }

        /*第三部分 99-123*/
        String col48 = source.getCOL48();
        if (StringUtils.isNotEmpty(col48)) {
        }
        String col49 = source.getCOL49();
        if (StringUtils.isNotEmpty(col49)) {
        }
        String col50 = source.getCOL50();
        if (StringUtils.isNotEmpty(col50)) {
        }
        String col51 = source.getCOL51();
        if (StringUtils.isNotEmpty(col51)) {
        }
        String col52 = source.getCOL52();
        if (StringUtils.isNotEmpty(col52)) {
        }
        String col53 = source.getCOL53();
        if (StringUtils.isNotEmpty(col53)) {
        }
        String col54 = source.getCOL54();
        if (StringUtils.isNotEmpty(col54)) {
        }
        String col55 = source.getCOL55();
        if (StringUtils.isNotEmpty(col55)) {
        }
        String col56 = source.getCOL56();
        if (StringUtils.isNotEmpty(col56)) {
        }
        String col57 = source.getCOL57();
        if (StringUtils.isNotEmpty(col57)) {
        }
        String col58 = source.getCOL58();
        if (StringUtils.isNotEmpty(col58)) {
        }
        String col59 = source.getCOL59();
        if (StringUtils.isNotEmpty(col59)) {
        }
        String col60 = source.getCOL60();
        if (StringUtils.isNotEmpty(col60)) {
        }
        String col61 = source.getCOL61();
        if (StringUtils.isNotEmpty(col61)) {
        }
        String col62 = source.getCOL62();
        if (StringUtils.isNotEmpty(col62)) {
        }
        String col63 = source.getCOL63();
        if (StringUtils.isNotEmpty(col63)) {
        }
        String col64 = source.getCOL64();
        if (StringUtils.isNotEmpty(col64)) {
        }
        String col65 = source.getCOL65();
        if (StringUtils.isNotEmpty(col65)) {
        }
        String col66 = source.getCOL66();
        if (StringUtils.isNotEmpty(col66)) {
        }
        String col67 = source.getCOL67();
        if (StringUtils.isNotEmpty(col67)) {
        }
        String col68 = source.getCOL68();
        if (StringUtils.isNotEmpty(col68)) {
        }
        String col69 = source.getCOL69();
        if (StringUtils.isNotEmpty(col69)) {
        }
        String col70 = source.getCOL70();
        if (StringUtils.isNotEmpty(col70)) {
        }
        String col71 = source.getCOL71();
        if (StringUtils.isNotEmpty(col71)) {
        }
        /* 第四部分203-233
         */
        //呼吸机使用天数
        String col72 = source.getCOL72();
        if (StringUtils.isNotEmpty(col72)) {
            vent.setVentUsedDays(Integer.parseInt(col72));
        }
        //呼吸机使用小时
        String col73 = source.getCOL73();
        if (StringUtils.isNotEmpty(col73)) {
            vent.setVentUsedHCnt(Integer.parseInt(col73));
        }
        //呼吸机使用分钟
        String col74 = source.getCOL74();
        if (StringUtils.isNotEmpty(col74)) {
            vent.setVentUsedMCnt(Integer.parseInt(col73));
        }
        //颅脑损伤患者昏迷时间(入院前)-天
        String col75 = source.getCOL75();
        if (StringUtils.isNotEmpty(col75)) {
            brainInjury.setBrainInjuryBDay(Long.parseLong(col75));
        }
        //颅脑损伤患者昏迷时间(入院前)-分钟
        String col76 = source.getCOL76();
        if (StringUtils.isNotEmpty(col76)) {
            brainInjury.setBrainInjuryBMin(Long.parseLong(col76));
        }
        //颅脑损伤患者昏迷时间(入院后)-天
        String col77 = source.getCOL77();
        if (StringUtils.isNotEmpty(col77)) {
            brainInjury.setBrainInjuryDDay(Long.parseLong(col77));
        }
        //颅脑损伤患者昏迷时间(入院后)-小时
        String col78 = source.getCOL78();
        if (StringUtils.isNotEmpty(col78)) {
            brainInjury.setBrainInjuryDHour(Long.parseLong(col78));
        }
        //颅脑损伤患者昏迷时间(入院后)-分钟
        String col79 = source.getCOL79();
        if (StringUtils.isNotEmpty(col79)) {
            brainInjury.setBrainInjuryDMin(Long.parseLong(col79));
        }
        //ICU病房类型
        String col80 = source.getCOL80();
        if (StringUtils.isNotEmpty(col80)) {
            icu.setIcuType(col80);
        }
        //ICU病房类型
        String col81 = source.getCOL81();
        if (StringUtils.isNotEmpty(col81)) {

        }
        //ICU病房类型
        String col82 = source.getCOL82();
        if (StringUtils.isNotEmpty(col82)) {
        }
        //输血品种
        String col83 = source.getCOL83();
        if (StringUtils.isNotEmpty(col83)) {
            boold.setTransfuseType(col83);
        }
        //输血量
        String col84 = source.getCOL84();
        if (StringUtils.isNotEmpty(col84)) {
            boold.setTransfuseNumbers(col84);
        }
        //输血计量单位
        String col85 = source.getCOL85();
        if (StringUtils.isNotEmpty(col85)) {
            discharge.setWsyJgmc(col85);
        }
        //特级护理天数
        String col86 = source.getCOL86();
        if (StringUtils.isNotEmpty(col86)) {
            nursingDay.setGradeSDay(col86);
        }
        //一级护理天数
        String col87 = source.getCOL87();
        if (StringUtils.isNotEmpty(col87)) {
            nursingDay.setGradeADay(col87);
        }
        //二级护理天数
        String col88 = source.getCOL88();
        if (StringUtils.isNotEmpty(col88)) {
            nursingDay.setGradeBDay(col88);
        }
        //三级护理天数
        String col89 = source.getCOL89();
        if (StringUtils.isNotEmpty(col89)) {
            nursingDay.setGradeCDay(col89);
        }
        //离院方式
        String col90 = source.getCOL90();
        if (StringUtils.isNotEmpty(col90)) {
            home.setLeaveHospitalType(col90);
            discharge.setDscgWay(col90);
        }
        //拟接收机构名称
        String col91 = source.getCOL91();
        if (StringUtils.isNotEmpty(col91)) {
            discharge.setAcpOptinsName(col91);
        }
        //拟接收机构代码
        String col92 = source.getCOL92();
        if (StringUtils.isNotEmpty(col92)) {
            discharge.setAcpOptinsCode(col92);
        }
        //是否有出院31天内再入院计划
        String col93 = source.getCOL93();
        if (StringUtils.isNotEmpty(col93)) {
            discharge.setDscgDaysRinpFlag(col93);
        }
        //目的(出院31天内再入院计划)
        String col94 = source.getCOL94();
        if (StringUtils.isNotEmpty(col94)) {
            discharge.setRinpPup(col94);
        }
        //主诊医师姓名
        String col95 = source.getCOL95();
        if (StringUtils.isNotEmpty(col95)) {
            home.setDoctorName(col95);
        }
        //主诊医师代码
        String col96 = source.getCOL96();
        if (StringUtils.isNotEmpty(col96)) {
            home.setDoctorCode(col96);
        }
        //业务流水号
        String col97 = source.getCOL97();
        if (StringUtils.isNotEmpty(col97)) {
            home.setTradeNo(col97);
        }
        //票据代码
        String col98 = source.getCOL98();
        if (StringUtils.isNotEmpty(col98)) {
            home.setBillCode(col98);
        }
        //票据号码
        String col99 = source.getCOL99();
        if (StringUtils.isNotEmpty(col99)) {
            home.setBillNo(col99);
        }
        //结算期间-开始时间
        String colNd1 = transNd.getCOL1();
        if (StringUtils.isNotEmpty(colNd1)) {
            Date date = DateUtils.parseDate(colNd1);
            home.setBillDate(date);
            home.setSetlBegndAte(date);
        }
        //结算期间-结束时间
        String colNd2 = transNd.getCOL2();
        if (StringUtils.isNotEmpty(colNd2)) {
            Date date = DateUtils.parseDate(colNd2);
            home.setSetlEndDate(date);
        }
        /*第五部分319-334*/
        //医保支付方式
        String colNd3 = transNd.getCOL3();
        if (StringUtils.isNotEmpty(colNd3)) {
            patient.setHiPaymtd(colNd3);
        }
        //医疗机构填报部门
        String colNd4 = transNd.getCOL4();
        if (StringUtils.isNotEmpty(colNd4)) {
        }
        //医疗机构填报人
        String colNd5 = transNd.getCOL5();
        if (StringUtils.isNotEmpty(colNd5)) {
        }
        //医保机构
        String colNd6 = transNd.getCOL6();
        if (StringUtils.isNotEmpty(colNd6)) {
            home.setHsorgName(colNd6);
        }
        //医保机构经办人
        String colNd7 = transNd.getCOL7();
        if (StringUtils.isNotEmpty(colNd7)) {
            home.setHsorgOpterName(colNd7);
        }
        //有效状态
        String colNd8 = transNd.getCOL8();
        if (StringUtils.isNotEmpty(colNd8)) {
            home.setIsValid(colNd8);
        }
        //上传时间
        String colNd9 = transNd.getCOL9();
        if (StringUtils.isNotEmpty(colNd9)) {
        }
        //就诊记录号
        String colNd10 = transNd.getCOL10();
        if (StringUtils.isNotEmpty(colNd10)) {
        }
        //上传状态
        String colNd11 = transNd.getCOL11();
        if (StringUtils.isNotEmpty(colNd11)) {
        }
        //数据状态
        String colNd12 = transNd.getCOL12();
        if (StringUtils.isNotEmpty(colNd12)) {
        }
        //批次号 id
        String colNd13 = transNd.getCOL13();
        if (StringUtils.isNotEmpty(colNd13)) {
        }
        //医院生成时间
        String colNd14 = transNd.getCOL14();
        if (StringUtils.isNotEmpty(colNd14)) {
        }
        //医疗服务机构编码
        String colNd15 = transNd.getCOL15();
        if (StringUtils.isNotEmpty(colNd15)) {
        }
        //入院科别名称
        String colNd16 = transNd.getCOL16();
        if (StringUtils.isNotEmpty(colNd16)) {
        }
        //医院出院科室名称
        String colNd17 = transNd.getCOL17();
        if (StringUtils.isNotEmpty(colNd17)) {
        }

        this.copyEntity(patient);
        patientInfoDao.insertPatientInfo(patient);
        PatientInfo updatePatient = new PatientInfo();
        updatePatient.setPatientId(String.valueOf(patient.getPatientInfoId()));
        updatePatient.setPatientInfoId(patient.getPatientInfoId());
        patientInfoDao.updatePatientInfo(updatePatient);
        home.setMedicalRecordId(admissionNo);
        home.setPatientId(String.valueOf(patient.getPatientInfoId()));
        this.copyEntity(home);
        medicalHomePageDao.insertMedicalHomePage(home);
        queryMedicalService.addQueryMedical(home);

        babyInfo.setMedicalHomePageId(home.getMedicalHomePageId());
        babyInfo.setMdedrecordsInfoId(home.getMedicalHomePageId());
        this.copyEntity(babyInfo);
        babyInfoDao.insertMdedrecordsBabyInfo(babyInfo);

        brainInjury.setMedicalHomePageId(home.getMedicalHomePageId());
        brainInjury.setMdedrecordsInfoId(home.getMedicalHomePageId());
        this.copyEntity(brainInjury);
        brainInjuryDao.insertMdedrecordsBrainInjury(brainInjury);

        discharge.setMedicalHomePageId(home.getMedicalHomePageId());
        discharge.setMdedrecordsInfoId(home.getMedicalHomePageId());
        this.copyEntity(discharge);
        dischargeDao.insertMdedrecordsDischarge(discharge);

        medrecordInhospInfo.setMedicalHomePageId(home.getMedicalHomePageId());
        //medrecordInhospInfo.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(medrecordInhospInfo);
        medrecordInhospInfoDao.insertMedrecordInhospInfo(medrecordInhospInfo);

        //homepageDiagnosis.setMedicalHomePageId(home.getMedicalHomePageId());
        //homepageDiagnosis.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(homepageDiagnosis);
        homepageDiagnosisDao.insertHomepageDiagnosis(homepageDiagnosis);

        nursingDay.setMedicalHomePageId(home.getMedicalHomePageId());
        nursingDay.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(nursingDay);
        nursingDayDao.insertMdedrecordsNursingDay(nursingDay);

        vent.setMedicalHomePageId(home.getMedicalHomePageId());
        vent.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(vent);
        ventDao.insertMdedrecordsVent(vent);

        boold.setMedicalHomePageId(home.getMedicalHomePageId());
        boold.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(boold);
        booldDao.insertMdedrecordsBoold(boold);
        icu.setMedicalHomePageId(home.getMedicalHomePageId());
        icu.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(icu);
        icuDao.insertMdedrecordsIcu(icu);

//        for (MedrecordDoctorInfo medrecordDoctorInfo : medrecordDoctorInfos) {
//            medrecordDoctorInfo.setMedicalHomePageId(home.getMedicalHomePageId());
//            this.copyEntity(medrecordDoctorInfo);
//            medrecordDoctorInfoDao.insertMedrecordDoctorInfo(medrecordDoctorInfo);
//        }
//
//        medrecordQuality.setMedicalHomePageId(home.getMedicalHomePageId());
//        //medrecordQuality.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
//        this.copyEntity(medrecordQuality);
//        medrecordQualityDao.insertMedrecordQuality(medrecordQuality);

        return home;
    }

    /*批量导入前校验科室是否已经创建 */
    public void dealDeptExists(Set<String> deptCodes) {
        List<SysDept> sysDepts = sysDeptService.selectDeptList(new SysDept());
        List<String> dbSysDepts = sysDepts.stream().map(SysDept::getDeptCode).collect(Collectors.toList());
        List<String> notDept = new ArrayList<>();
        for (String deptCode : deptCodes) {
            if (!dbSysDepts.contains(deptCode)) {
                notDept.add(deptCode);
            }
        }
        if (!notDept.isEmpty()) {
            StringBuilder msg = new StringBuilder();
            for (String s : notDept) {
                msg.append("【" + s + "】");
            }

            throw new RuntimeException(msg + "科室未创建,请创建后添加");
        }
    }

    @Override
    @Transactional
    public int insertMulitTransDataSourceSingleExtendKcUse(Map<String, List<Map<String, String>>> dataListMap) {
        // 1、生成批次号，日期+序号
        Long transStaskId = getTransDataSourceSerialNo();
        // 2、分类复制数据
        List<Map<String, String>> homepageMaps = dataListMap.get("homepageMaps");
        List<TransDataSource> homepages = new ArrayList<>(homepageMaps.size() + 10);
        List<TransDataSourceExtendNd> homepageNds = new ArrayList<>(homepageMaps.size() + 10);
        // this.copyTransDataSourceHomepageUse(homepageMaps, homepages, transStaskId);
        this.copyTransDataSourceKcUse(homepageMaps, homepages, homepageNds, transStaskId);
        List<Map<String, String>> extendMaps = dataListMap.get("extendMaps");
        int homepageExtendList = extendMaps.size() + 10;
        List<TransDataSourceExtend> homepageExtends = new ArrayList<>(homepageExtendList);
        //this.copyTransDataSourceExtendHomepageUse(extendMaps, homepageExtends, transStaskId);
        this.copyTransDataSourceExtendKcUse(extendMaps, homepageExtends, transStaskId);
        //   3、保存数据
        for (TransDataSource soure : homepages) {
            transDataSourceMapper.insertTransDataSource(soure);
        }
        //保存超过99列的数据
        for (TransDataSourceExtendNd extendNd : homepageNds) {
            transDataSourceExtendNdMapper.insertTransDataSourceExtendNd(extendNd);
        }
        //逐条导入
//        for (TransDataSourceExtend sourceExtend : settleExtends) {
//            traDataSouExtDao.insertTransDataSourceExtend(sourceExtend);
//        }
        //逐万导入
        for (int i = 0; i < homepageExtends.size(); i += 10000) {
            List<TransDataSourceExtend> settleExtends1 = new ArrayList<>();
            if (homepageExtends.size() > i + 10000) {
                for (int z = 0; z < 10000; z++) {
                    settleExtends1.add(homepageExtends.get(i + z));
                }
            } else {
                for (int z = 0; z < homepageExtends.size() - i; z++) {
                    settleExtends1.add(homepageExtends.get(i + z));
                }
            }
            traDataSouExtDao.insertTransDataSourceExtends(settleExtends1);
        }
        return 1;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public Map<String, String> transDataToHomePageKcUse(TransDataSource transDataSource, String transType) {
        /**
         * 1、校验参数
         * 2、根据参数查询符合条件的数据
         * 3、循环处理，对于单条数据进行处理
         * 4、处理完成数据进行修改状态
         * 5、返回处理结果
         */
        String resultCode = "0";
        String resuleMsg = "处理成功";
        Map<String, String> resultMap = new HashMap<>();
        //1、校验参数
        Long transTaskId = transDataSource.getTransTaskId();
        if (transTaskId == null) {
            // 返回错误
            resultCode = "0001";
            resuleMsg = "参数transTaskId必须填写，请确认！";
            resultMap.put("resultCode", resultCode);
            resultMap.put("resuleMsg", resuleMsg);
            return resultMap;
        }
        // TODO 其他参数待确认
        //2、根据参数查询符合条件的数据
        transDataSource.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<TransDataSource> transDataSources = selectTransDataSourceList(transDataSource);
        //查询多出99列的数据
        TransDataSourceExtendNd queryNd = new TransDataSourceExtendNd();
        queryNd.setTransTaskId(transTaskId);
        queryNd.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<TransDataSourceExtendNd> transDataSourceExtendNds = transDataSourceExtendNdMapper.selectTransDataSourceExtendNdList(queryNd);
        if (ListUtil.isListEmpty(transDataSources)) {
            resultCode = "0002";
            resuleMsg = "根据条件没有查询到等待转换的数据参数，请确认！";
            resultMap.put("resultCode", resultCode);
            resultMap.put("resuleMsg", resuleMsg);
            return resultMap;
        }
        List<TransDataSource> successData = new ArrayList<>();
        //3、循环处理，对于单条数据进行处理

        for (TransDataSource source : transDataSources) {
            TransDataSourceExtendNd transDataSourceExtendNd = this.ndIsExists(source, transDataSourceExtendNds);
            Map<String, String> transMap = this.transDataToHomePageSingleKcUse(source, transDataSourceExtendNd, BusiConstants.TRANS_TYPE_1000);
            String result = transMap.get("resultCode");
            if ("0".equalsIgnoreCase(result)) {
                successData.add(source);
            }
        }
        //  4、处理完成数据进行修改状态
        for (TransDataSource source : transDataSources) {
            this.dealTransDataStatusSingle(source);
        }
        //5、返回处理结果
        resultMap.put("resultCode", resultCode);
        resultMap.put("resuleMsg", resuleMsg);
        return resultMap;
    }

    @Override
    @Transactional(rollbackFor = RuntimeException.class, propagation = Propagation.REQUIRES_NEW)
    public int addTransN401DataSingle(Long id) {
        //通过就诊流水号获取主表
        N041Main n041Main = n041MainService.selectN041MainByAaz217(id);
        //获取关键数据
        //病案号
        String bah = n041Main.getBah();
        //病理号
        String blh = n041Main.getBlh();
        //住院号
        String zyh = n041Main.getZyh();
        //健康卡号
        String jkkh = n041Main.getJkkh();
        //就诊记录号
        String admissionNo = n041Main.getAaz217();
        //姓名
        String xm = n041Main.getXm();
        //科室部分
        String cykb = n041Main.getCykb();

        MedicalHomePage homePage = new MedicalHomePage();
        PatientInfo patient = new PatientInfo();
        homePage.setAdmissionNo(admissionNo);
        homePage.setPatientName(xm);
        homePage.setMedicalRecordId(bah);
        homePage.setHospitalizedNo(zyh);
        homePage.setPathologyCode(blh);
        homePage.setDeptCode(cykb);
        patient.setCertificateType("1");
        patient.setHealthCardNo(jkkh);
        patient.setName(xm);
        this.copyN401Main(homePage, patient, n041Main, admissionNo, bah);
        //获取诊断信息
        List<N041Diag> n041Diags = n041DiagService.selectN041DiagByAaz217(id);
        this.copyN401DiagToDiag(n041Diags);
        //获取手术信息
        List<N041Operation> n041Opers = n041OperationService.selectN041OperationByAaz217(id);
        this.copyN401OperToOper(n041Opers);
        //获取费用信息
        List<N041Fee> n041Fees = n041FeeService.selectN041FeeByAaz217(id);
        this.copyN401FeeToFee(n041Fees);
        //获取icu信息
        List<N041Icu> n041Icus = n041IcuService.selectN041IcuByAaz217(id);
        this.copyN401IcuToIcu(n041Icus);
        //费用项目信息
        List<Kc22N041> kc22N041s = kc22N041Service.selectKc22N041ByAaz217(id);
        this.copykc22N041sToKc22N041(kc22N041s);

        return 0;
    }

    /*转化KC22N401到模型*/
    private void copykc22N041sToKc22N041(List<Kc22N041> kc22N041s) {
        //todo 费用项暂时格式
    }

    /*转化N401Icu到模型*/
    private void copyN401IcuToIcu(List<N041Icu> n041Icus) {
        if (!ListUtil.isListEmpty(n041Icus)) {
            for (N041Icu n041Icu : n041Icus) {
                String aaz217 = n041Icu.getAaz217();
                MdedrecordsIcu mdedrecordsIcu = new MdedrecordsIcu();
                mdedrecordsIcu.setAdmissionNo(aaz217);
                mdedrecordsIcu.setAAZ217(aaz217);
                mdedrecordsIcu.setIcuType(n041Icu.getIcuWordType());
                mdedrecordsIcu.setIcuJrsj(n041Icu.getIcuJrsj());
                mdedrecordsIcu.setIcuZcsj(n041Icu.getIcuZcsj());
                mdedrecordsIcu.setIcuHjxs(DateUtils.getHourPoor(n041Icu.getIcuZcsj(), n041Icu.getIcuJrsj()));
                CommonUtils.copyEntity(mdedrecordsIcu);
                icuDao.insertMdedrecordsIcu(mdedrecordsIcu);
            }
        }
    }


    /*转化N401Fee到模型*/
    private void copyN401FeeToFee(List<N041Fee> n041Fees) {
        //手术信息位置
        if (!ListUtil.isListEmpty(n041Fees)) {
            for (N041Fee n041Fee : n041Fees) {
                ListFees fees = new ListFees();
                String admissionNo = n041Fee.getAaz217();
                fees.setAdmissionNo(admissionNo);
                String itemType = this.getN041ItemType(n041Fee.getFeeType());
                fees.setItemTypeId(itemType);
                if (StringUtils.isNotEmpty(itemType)) {
                    fees.setFeeType(itemType.substring(0, 6));
                    fees.setPtype(itemType.charAt(0) + "00000");
                }
                fees.setItemName(n041Fee.getFeeName());
                fees.setCosts(n041Fee.getFeeAmount());
                fees.setItemOwnpayAmt(n041Fee.getZfje());
                //修改medicalHomepage中的费用
                if ("15".equals(fees.getFeeType())) {
                    MedicalHomePage medicalHomePage = new MedicalHomePage();
                    medicalHomePage.setAdmissionNo(fees.getAdmissionNo());
                    medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
                    List<MedicalHomePage> homePages = medicalHomePageDao.selectMedicalHomePageDRGDIPList(medicalHomePage);
                    if (!ListUtil.isListEmpty(homePages)) {
                        MedicalHomePage medicalHomePage1 = homePages.get(0);
                        medicalHomePage1.setTotalAmount(n041Fee.getFeeAmount());
                        medicalHomePageDao.updateMedicalHomePage(medicalHomePage1);
                    }

                }
                CommonUtils.copyEntity(fees);
                listFeesService.insertListFees(fees);
            }
        }
    }

    /*转换n041FeeType为系统type*/
    private String getN041ItemType(Long itemType) {
        String type = "";
        if (itemType != null) {
            type = String.valueOf(itemType);
        }
        switch (type) {
            case "1":
                return BusiConstants.LIST_FEE_TYPE_10010002.get(3);
            case "2":
                return BusiConstants.LIST_FEE_TYPE_10020001.get(2);
            case "3":
                return BusiConstants.LIST_FEE_TYPE_10020004.get(2);
            case "4":
                return BusiConstants.LIST_FEE_TYPE_10020005.get(2);
            case "5":
                return BusiConstants.LIST_FEE_TYPE_10020006.get(2);
            case "6":
                return BusiConstants.LIST_FEE_TYPE_10030001.get(2);
            case "7":
                return BusiConstants.LIST_FEE_TYPE_10030002.get(2);
            case "8":
                return BusiConstants.LIST_FEE_TYPE_20060003.get(2);
            case "9":
                return BusiConstants.LIST_FEE_TYPE_20060004.get(2);
            case "10":
                return BusiConstants.LIST_FEE_TYPE_10110001.get(2);
            case "11":
                return BusiConstants.LIST_FEE_TYPE_10110002.get(2);
            case "12":
                return BusiConstants.LIST_FEE_TYPE_10110003.get(2);
            case "13":
                return BusiConstants.LIST_FEE_TYPE_10110004.get(2);
            case "14":
                return BusiConstants.LIST_FEE_TYPE_10110005.get(2);
            case "15":
                return BusiConstants.LIST_FEE_TYPE_10010001.get(2);
            case "16":
                return BusiConstants.LIST_FEE_TYPE_10040001.get(2);
            case "17":
                return BusiConstants.LIST_FEE_TYPE_10050002.get(2);
            case "18":
                return BusiConstants.LIST_FEE_TYPE_10060001.get(2);
            case "19":
                return BusiConstants.LIST_FEE_TYPE_10060002.get(2);
            case "20":
                return BusiConstants.LIST_FEE_TYPE_10070001.get(2);
            case "21":
                return BusiConstants.LIST_FEE_TYPE_10070003.get(2);
            case "22":
                return BusiConstants.LIST_FEE_TYPE_10080001.get(2);
            case "23":
                return BusiConstants.LIST_FEE_TYPE_10080002.get(2);
            case "24":
                return BusiConstants.LIST_FEE_TYPE_10080003.get(2);
            case "25":
                return BusiConstants.LIST_FEE_TYPE_10080004.get(2);
            case "26":
                return BusiConstants.LIST_FEE_TYPE_10080005.get(2);
            case "27":
                return BusiConstants.LIST_FEE_TYPE_10090001.get(2);
            case "28":
                return BusiConstants.LIST_FEE_TYPE_10090002.get(2);
            case "29":
                return BusiConstants.LIST_FEE_TYPE_10090003.get(2);
            case "30":
                return BusiConstants.LIST_FEE_TYPE_10100001.get(2);
           default:
                return "";
        }
    }

    /*转化N401Oper到模型*/
    private void copyN401OperToOper(List<N041Operation> n041Opers) {

        //手术信息位置
        if (!ListUtil.isListEmpty(n041Opers)) {
            for (N041Operation n041Operation : n041Opers) {
                ListOperation oper = new ListOperation();
                oper.setAdmissionNo(n041Operation.getAaz217());
                //手术时间
                oper.setOperationDate(n041Operation.getOperationDate());
                //术者医生姓名
                oper.setOperationDoctorName(n041Operation.getOperationDocName());
                //一二助手
                oper.setFirstOperdoctorname(n041Operation.getDocAssistantOne());
                oper.setSecondOperdoctorname(n041Operation.getDocAssistantTwo());
                //术者医师代码
                oper.setOperationDoctorCode(n041Operation.getOperationDocCode());
                //麻醉方式
                oper.setAnaesthesiaType(n041Operation.getNarcosisKindCode());
                //麻醉师
                oper.setAnesthesiologistName(n041Operation.getNarcosisDocCode());
                oper.setAnesthesiologistCode(n041Operation.getNarcosisDocName());
                //麻醉起止时间
                oper.setAnaesthesiaStartDate(n041Operation.getNarcosisStartTime());
                oper.setAnaesthesiaEndDate(n041Operation.getNarcosisEndTime());
                //手术起止时间
                oper.setOperationDate(n041Operation.getOperationStartTime());
                // todo 手术结束时间未记录
                oper.setOperationFinishDate(n041Operation.getOperationEndTime());
                oper.setOperationRecordNo(String.valueOf(n041Operation.getOperationNo()));
                this.copyEntity(oper);
                listOperationDao.insertListOperation(oper);
                ListOperationDetail operDet = new ListOperationDetail();
                operDet.setAdmissionNo(n041Operation.getAaz217());
                operDet.setOperationIncisionClass(n041Operation.getIncisionGrade());
                operDet.setOperationHealClass(n041Operation.getIncisionHealType());
                //手术类别
                operDet.setOperationLevel(n041Operation.getOperationLevel());
                //手术编码
                operDet.setOperationCode(n041Operation.getOperationCode());
                //手术名称
                operDet.setOperationName(n041Operation.getOperationName());
                if (n041Operation.getOperationNo() != null) {
                    operDet.setOperationNo(String.valueOf(n041Operation.getOperationNo()));
                    if (0 == n041Operation.getOperationNo()) {
                        operDet.setIsMajorIden("1");
                    } else {
                    }
                }
                if (oper != null) {
                    operDet.setListOperationId(oper.getListOperationId());
                }
                this.copyEntity(operDet);
                listOperationDetailDao.insertListOperationDetail(operDet);
            }
        }
    }

    /*转化N401Diag到模型*/
    private void copyN401DiagToDiag(List<N041Diag> n041Diags) {
        HomepageDiagnosises extend = new HomepageDiagnosises();
        if (!ListUtil.isListEmpty(n041Diags)) {
            for (N041Diag n041Diag : n041Diags) {
                extend.setAdmissionNo(n041Diag.getAaz217());
                extend.setDiagnosisName(n041Diag.getDiagName());
                extend.setDiagnosisCode(n041Diag.getDiagCode());
                extend.setDiagnosisType(String.valueOf(n041Diag.getDiagKind()));
                extend.setDiagnosisSort(n041Diag.getDiagNo());
                extend.setImdeptStateCode(String.valueOf(n041Diag.getRybq()));
                if (0 == n041Diag.getDiagNo()) {
                    extend.setMaindiagFlag("1");
                }
                extend.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                this.copyEntity(extend);
                homepageDiagnosisesService.insertHomepageDiagnosises(extend);
            }
        }
    }

    /*转化401主表*/
    private void copyN401Main(MedicalHomePage homePage, PatientInfo patient, N041Main n041Main, String
            admissionNo, String medicalRecordId) {
        //定义新生儿
        MdedrecordsBabyInfo babyInfo = new MdedrecordsBabyInfo();
        babyInfo.setAdmissionNo(admissionNo);
        MedrecordInhospInfo inhospInfo = new MedrecordInhospInfo();
        inhospInfo.setAdmissionNo(admissionNo);
        inhospInfo.setMedicalRecordId(medicalRecordId);
        HomepageDiagnosis homepageDiagnosis = new HomepageDiagnosis();
        homepageDiagnosis.setAdmissionNo(admissionNo);
        MdedrecordsBrainInjury brainInjury = new MdedrecordsBrainInjury();
        brainInjury.setAdmissionNo(admissionNo);
        MdedrecordsDischarge discharge = new MdedrecordsDischarge();
        discharge.setAdmissionNo(admissionNo);
        MdedrecordsNursingDay nursingDay = new MdedrecordsNursingDay();
        nursingDay.setAdmissionNo(admissionNo);
        MdedrecordsVent vent = new MdedrecordsVent();
        vent.setAdmissionNo(admissionNo);
        MdedrecordsBoold mdedrecordsBoold = new MdedrecordsBoold();
        mdedrecordsBoold.setAdmissionNo(admissionNo);
        MedrecordInhospInfo medrecordInhospInfo = new MedrecordInhospInfo();
        medrecordInhospInfo.setAdmissionNo(admissionNo);
        List<MedrecordDoctorInfo> medrecordDoctorInfos = new ArrayList<>();

        MedrecordQuality medrecordQuality = new MedrecordQuality();
        medrecordQuality.setAdmissionNo(admissionNo);
        //homepage部分
        //患者id
        homePage.setPatientId(n041Main.getPatSn());
        homePage.setHospitalLevel("");
        homePage.setPatientGender(n041Main.getXb());
        homePage.setAdmissionDate(n041Main.getRysj());
        homePage.setImdeptCode(getDeptCodeByName(n041Main.getRykb()));
        homePage.setImdeptName(n041Main.getRykb());
        homePage.setTransferdeptName(n041Main.getZkkb());
        homePage.setTransferdeptCode(getDeptCodeByName(n041Main.getZkkb()));
        homePage.setDischargeDate(n041Main.getCysj());
        homePage.setDeptName(n041Main.getCykb());
        homePage.setDeptCode(getDeptCodeByName(n041Main.getCykb()));
        homePage.setHospitalTime(n041Main.getSjzyts());
        homePage.setAdmissionDiseaseName(n041Main.getMzzd());
        homePage.setAdmissionDiseaseId(n041Main.getJbbm());
        homePage.setIsDrugAllergy(n041Main.getYwgm());
        homePage.setAllergyDrugName(n041Main.getGmyw());
        homePage.setBloodTypeE(n041Main.getXx());
        homePage.setTrtType(n041Main.getZllx());
        homePage.setHospitalizedNo(n041Main.getDdyljgdm());
        homePage.setHospitalName(n041Main.getAkb020());
        homePage.setDoctorGroupCode(n041Main.getMainDiagGroupCode());
        homePage.setDoctorGroupName(n041Main.getMainDiagGroupName());
        homePage.setDoctorCode(n041Main.getZzysdm());

//院内感染(只保存了名称)
        homePage.setHospitalInfectedCode(n041Main.getYgmc());
        homePage.setIsHospitalInfected(n041Main.getYngr());
        //主要诊断转归
        homePage.setDischargeOutcome(n041Main.getYzzdzg());
        homePage.setIptMedType(n041Main.getZyyllx());
        //patient部分
        patient.setHiPaymtd(n041Main.getYbzffs());
        patient.setPatientId(n041Main.getPatSn());
        String zycs = n041Main.getZycs();
        if (zycs != null) {
            patient.setInHospTimes(Long.parseLong(zycs));
        }
        patient.setGender(n041Main.getXb());
        //出生日期
        patient.setDateOfBirth(n041Main.getCsrq());
        if (n041Main.getNl() != null) {
            patient.setAge(String.valueOf(n041Main.getNl()));

        }
        patient.setNationality(n041Main.getGj());
        if (n041Main.getBzyzsnl() != null) {
            patient.setAgeDays(String.valueOf(n041Main.getBzyzsnl()));
            babyInfo.setAgeDay(n041Main.getBzyzsnl());
        }
        patient.setBirthAddr(n041Main.getCsd());
        //户籍，未处理
        String gg = n041Main.getGg();
        if (StringUtils.isNotEmpty(gg)) {
        }
        patient.setEthnicity(n041Main.getMz());
        patient.setCertificateNo(n041Main.getSfzh());
        //todo 处理职业代码
        patient.setOccupationName(n041Main.getZy());
        patient.setMaritalStatus(n041Main.getHy());
        patient.setCurrentAddress(n041Main.getXzz());
        patient.setPhoneNo(n041Main.getDh());
        patient.setResidencePostCode(n041Main.getYb1());
        //户口地址
        if (StringUtils.isNotEmpty(n041Main.getHkdz())) {
            //分开省市
            String[] strs = n041Main.getHkdz().split("省");
            if (strs.length >= 2) {
                patient.setResidenceProvince(strs[0]);
                patient.setResidenceCity(strs[1]);
            } else {
                patient.setResidenceProvince(n041Main.getHkdz());
            }
        }
        patient.setPostCode(n041Main.getYb2());
        patient.setWorkUnitAddr(n041Main.getGzdwjdz());
        patient.setWorkUnitPhone(n041Main.getDwdh());
        patient.setWorkUnitPostCode(n041Main.getYb3());
        patient.setContactPerson1(n041Main.getLxrxm());
        patient.setContactPersonRel1(n041Main.getGx());
        patient.setContactCurrentAddress1(n041Main.getDz());
        patient.setContactPhoneNo1(n041Main.getDh2());
        patient.setAboBloodType(n041Main.getXx());
        patient.setRhBloodType(n041Main.getRh());
        //医保支付方式
        patient.setHiPaymtd(n041Main.getYbzffs());
        if (n041Main.getYbjsdj() != null) {
            patient.setHiSetlLv(String.valueOf(n041Main.getYbjsdj()));
        }
        //新生儿处理
        babyInfo.setInHospWeight(n041Main.getXserytz());
        babyInfo.setNwbBirWt(Long.parseLong(n041Main.getXsecstz()));
        babyInfo.setNwbAdmType(n041Main.getSserylx());
        //入院信息处理
        inhospInfo.setInHospChannel(n041Main.getRytj());
        inhospInfo.setRysj(n041Main.getRysj());
        if (n041Main.getRysjs() != null) {
            inhospInfo.setRysjS(String.valueOf(n041Main.getRysjs()));
        }
        inhospInfo.setRykb(n041Main.getRykb());
        inhospInfo.setRyhospRoom(n041Main.getRybf());
        inhospInfo.setTransferKb(n041Main.getZkkb());
        inhospInfo.setCysj(n041Main.getCysj());
        inhospInfo.setRyhospRoom(n041Main.getRybf());
        if (n041Main.getCysjs() != null) {
            inhospInfo.setCysjS(String.valueOf(n041Main.getCysjs()));
        }
        inhospInfo.setCyhospRoom(n041Main.getCybf());
        inhospInfo.setCykb(n041Main.getCykb());
        inhospInfo.setZllb(n041Main.getZllx());
//homepage_diagnosis部分
        homepageDiagnosis.setDamageCode(n041Main.getH23());
        homepageDiagnosis.setDamageName(n041Main.getWbyy());
        homepageDiagnosis.setPathologyDiagCode(n041Main.getJbbm());
        homepageDiagnosis.setPathologyDiagName(n041Main.getBlzd());
        homepageDiagnosis.setAutopsy(n041Main.getSwhzsj());
//医生信息部分
        //KZR(科主任)
        //未引入医生编码
        String kzr = n041Main.getKzr();
        if (StringUtils.isNotEmpty(kzr)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("KZR");
            mdedrecordsDoctorInfo.setDoctorName(kzr);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }

//ZRYS(主任（副主任）医师)
        String col48 = n041Main.getZrys();
        if (StringUtils.isNotEmpty(col48)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("ZRYS");
            mdedrecordsDoctorInfo.setDoctorName(col48);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }
        //ZZYS(主治医师)
        String col49 = n041Main.getZzys();
        if (StringUtils.isNotEmpty(col49)) {
            //添加主治医师为主诊医师
            homePage.setDoctorName(col49);
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("ZZYS");
            mdedrecordsDoctorInfo.setDoctorName(col49);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }

        //ZYYS(住院医师)
        String col50 = n041Main.getZyys();
        if (StringUtils.isNotEmpty(col50)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("ZYYS");
            mdedrecordsDoctorInfo.setDoctorName(col50);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }
        //ZRHS(责任护士)
        String col51 = n041Main.getZrhs();
        if (StringUtils.isNotEmpty(col51)) {
            homePage.setRespNursName(col51);
        }
        //JXYS(进修医师)
        String col52 = n041Main.getJxys();
        if (StringUtils.isNotEmpty(col52)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("JXYS");
            mdedrecordsDoctorInfo.setDoctorName(col52);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }
        //SXYS(实习医师)
        String col53 = n041Main.getSxys();
        if (StringUtils.isNotEmpty(col53)) {
            MedrecordDoctorInfo mdedrecordsDoctorInfo = new MedrecordDoctorInfo();
            mdedrecordsDoctorInfo.setAdmissionNo(admissionNo);
            mdedrecordsDoctorInfo.setDoctorType("SXYS");
            mdedrecordsDoctorInfo.setDoctorName(col53);
            medrecordDoctorInfos.add(mdedrecordsDoctorInfo);
        }
        //BMY(编码员)
        String col54 = n041Main.getBmy();
        if (StringUtils.isNotEmpty(col54)) {
            homePage.setCreateStaff(col54);
        }

        // 病案部分
        medrecordQuality.setMdedrecordsQualCode(n041Main.getBazl());
        medrecordQuality.setQualDoctorName(n041Main.getZkys());
        medrecordQuality.setQualNurseName(n041Main.getZkhs());
        medrecordQuality.setQualDoctorTime(n041Main.getZkrq());
        //离院部分
        discharge.setDscgWay(n041Main.getLyfs());
        discharge.setWsyJgmc(n041Main.getWsyYljg());
        discharge.setTownsJgmc(n041Main.getYzzyYljg());
        discharge.setDscgDaysRinpFlag(n041Main.getSfzzyjh());
        discharge.setRinpPup(n041Main.getMd());
        //护理天数
        //特级护理天数
        if (n041Main.getTjhlts() != null) {
            nursingDay.setGradeSDay(String.valueOf(n041Main.getTjhlts()));
        }
        //一级护理天数
        if (n041Main.getYjhlts() != null) {
            nursingDay.setGradeSDay(String.valueOf(n041Main.getYjhlts()));
        }
        //二级护理天数
        if (n041Main.getEjhlts() != null) {
            nursingDay.setGradeSDay(String.valueOf(n041Main.getEjhlts()));
        }
        //三级护理天数
        if (n041Main.getSjhlts() != null) {
            nursingDay.setGradeSDay(String.valueOf(n041Main.getSjhlts()));
        }
        //呼吸机使用天数
        String col72 = n041Main.getHxjsyTs();
        if (StringUtils.isNotEmpty(col72)) {
            vent.setVentUsedDays(Integer.parseInt(col72));
        }
        //呼吸机使用小时
        String col73 = n041Main.getHxjsyXs();
        if (StringUtils.isNotEmpty(col73)) {
            vent.setVentUsedHCnt(Integer.parseInt(col73));
        }
        //呼吸机使用分钟
        String col74 = n041Main.getHxjsyFz();
        if (StringUtils.isNotEmpty(col74)) {
            vent.setVentUsedMCnt(Integer.parseInt(col73));
        }
        //颅脑损伤
        brainInjury.setBrainInjuryBDay(n041Main.getRyqT());
        brainInjury.setBrainInjuryDHour(n041Main.getRyqXs());
        brainInjury.setBrainInjuryBMin(n041Main.getRyqF());
        //颅脑损伤患者昏迷时间(入院后)-天

        brainInjury.setBrainInjuryDDay(n041Main.getRyhT());
        //颅脑损伤患者昏迷时间(入院后)-小时
        brainInjury.setBrainInjuryDHour(n041Main.getRyhXs());

        //颅脑损伤患者昏迷时间(入院后)-分钟
        brainInjury.setBrainInjuryDMin(n041Main.getRyhF());
        //血液部分
        mdedrecordsBoold.setTransfuseType(n041Main.getSxpz());
        if (n041Main.getSxl() != null) {
            mdedrecordsBoold.setTransfuseNumbers(String.valueOf(n041Main.getSxl()));
        }
        mdedrecordsBoold.setTransfuseUnit(n041Main.getSxldw());

        this.copyEntity(patient);
        patientInfoDao.insertPatientInfo(patient);
        PatientInfo updatePatient = new PatientInfo();
        updatePatient.setPatientId(String.valueOf(patient.getPatientInfoId()));
        updatePatient.setPatientInfoId(patient.getPatientInfoId());
        patientInfoDao.updatePatientInfo(updatePatient);
        homePage.setMedicalRecordId(admissionNo);
        homePage.setPatientId(String.valueOf(patient.getPatientInfoId()));
        this.copyEntity(homePage);
        medicalHomePageDao.insertMedicalHomePage(homePage);
        queryMedicalService.addQueryMedical(homePage);

        babyInfo.setMedicalHomePageId(homePage.getMedicalHomePageId());
        babyInfo.setMdedrecordsInfoId(homePage.getMedicalHomePageId());
        this.copyEntity(babyInfo);
        babyInfoDao.insertMdedrecordsBabyInfo(babyInfo);

        brainInjury.setMedicalHomePageId(homePage.getMedicalHomePageId());
        brainInjury.setMdedrecordsInfoId(homePage.getMedicalHomePageId());
        this.copyEntity(brainInjury);
        brainInjuryDao.insertMdedrecordsBrainInjury(brainInjury);

        discharge.setMedicalHomePageId(homePage.getMedicalHomePageId());
        discharge.setMdedrecordsInfoId(homePage.getMedicalHomePageId());
        this.copyEntity(discharge);
        dischargeDao.insertMdedrecordsDischarge(discharge);

        medrecordInhospInfo.setMedicalHomePageId(homePage.getMedicalHomePageId());
        //medrecordInhospInfo.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(medrecordInhospInfo);
        medrecordInhospInfoDao.insertMedrecordInhospInfo(medrecordInhospInfo);

        //homepageDiagnosis.setMedicalHomePageId(home.getMedicalHomePageId());
        //homepageDiagnosis.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(homepageDiagnosis);
        homepageDiagnosisDao.insertHomepageDiagnosis(homepageDiagnosis);

        nursingDay.setMedicalHomePageId(homePage.getMedicalHomePageId());
        nursingDay.setMdedrecordsInfoId(Long.valueOf(homePage.getMedicalRecordId()));
        this.copyEntity(nursingDay);
        nursingDayDao.insertMdedrecordsNursingDay(nursingDay);

        vent.setMedicalHomePageId(homePage.getMedicalHomePageId());
        vent.setMdedrecordsInfoId(Long.valueOf(homePage.getMedicalRecordId()));
        this.copyEntity(vent);
        ventDao.insertMdedrecordsVent(vent);

        mdedrecordsBoold.setMedicalHomePageId(homePage.getMedicalHomePageId());
        mdedrecordsBoold.setMdedrecordsInfoId(Long.valueOf(homePage.getMedicalRecordId()));
        this.copyEntity(mdedrecordsBoold);
        booldDao.insertMdedrecordsBoold(mdedrecordsBoold);

        for (MedrecordDoctorInfo medrecordDoctorInfo : medrecordDoctorInfos) {
            medrecordDoctorInfo.setMedicalHomePageId(homePage.getMedicalHomePageId());
            this.copyEntity(medrecordDoctorInfo);
            medrecordDoctorInfoDao.insertMedrecordDoctorInfo(medrecordDoctorInfo);
        }
        medrecordQuality.setMedicalHomePageId(homePage.getMedicalHomePageId());
        //medrecordQuality.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(medrecordQuality);
        medrecordQualityDao.insertMedrecordQuality(medrecordQuality);
        //未处理部分
       /*术后非预期再手术
        病历分型
        单病种管理
        实施临床路径管理
        实施DRGS管理
        抗生素使用
        细菌培养标本送检
        法定传染病
        肿瘤分期：T
        肿瘤分期：N
        肿瘤分期：M
        新生儿Apgar分
        进行抢救
        日常生活能力评定量表得分（入院）
        日常生活能力评定量表得分（出院）
        就诊id
        批次号
        上传时间
        本次就诊基本医疗保险统筹基金支付金额
        本次就诊基本医疗费用补助基金支付金额
        质控是否通过
        任务ID
        任务日志ID
        上传状态
        数据状态
        有效标志
        上传时间
        医院上传时间*/

    }

    /**
     * @description:查找对应的nd(多余列)
     * @Param : source
     * @Param : transDataSourceExtendNds
     * @Date: 2023/8/9 14:47
     * @Return: TransDataSourceExtendNd
     */
    private TransDataSourceExtendNd ndIsExists(TransDataSource
                                                       source, List<TransDataSourceExtendNd> transDataSourceExtendNds) {
        Iterator<TransDataSourceExtendNd> iterator = transDataSourceExtendNds.iterator();
        TransDataSourceExtendNd transDataSourceExtendNd = new TransDataSourceExtendNd();
        while (iterator.hasNext()) {
            TransDataSourceExtendNd next = iterator.next();
            String col5 = source.getCOL5();
            String col1 = next.getCOL1();
            if (StringUtils.isNotEmpty(col5) && StringUtils.isNotEmpty(col1)) {
                if (col1.equals(col5)) {
                    BeanUtils.copyProperties(next, transDataSourceExtendNd);
                    iterator.remove();
                }
            }
        }
        return transDataSourceExtendNd;
    }

    /*kc其他表导入数据*/
    private void copyTransDataSourceExtendKcUse
    (List<Map<String, String>> extendMaps, List<TransDataSourceExtend> settles, Long transStaskId) {
           /* 各部分位置(掐头不去尾,(] )
               homepage 0-35,50-62,99-123,203-233,319-334
               diagInfo 35-38,62-99
               operInfo 123-203,38-50
               feeItemInfo 233-308,308-319
            */
        for (Map<String, String> homepage : extendMaps) {
            //拆分数据
            if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO.equals(homepage.get("dataType"))) {
                //单独处理门诊慢特病部分
                Map<String, String> homepageDiagMTB = new HashMap<>();
                homepageDiagMTB.put("fileRowId", homepage.get("fileRowId"));
                homepageDiagMTB.put("dataType", homepage.get("dataType"));
                homepageDiagMTB.put("col1", homepage.get("col1"));
                homepageDiagMTB.put("col2", homepage.get("col37"));
                homepageDiagMTB.put("col3", homepage.get("col38"));
                homepageDiagMTB.put("col6", BusiConstants.DIAGNOSIS_TYPE_Z10000);
                homepageDiagMTB.put("col7", BusiConstants.DIAGNOSIS_TYPE_NAME_Z10000);
                //单独处理中医诊断部分
                Map<String, String> homepageDiagZY = new HashMap<>();
                homepageDiagZY.put("fileRowId", homepage.get("fileRowId"));
                homepageDiagZY.put("dataType", homepage.get("dataType"));
                homepageDiagZY.put("col1", homepage.get("col1"));
                homepageDiagZY.put("col2", homepage.get("col65"));
                homepageDiagZY.put("col3", homepage.get("col66"));
                homepageDiagZY.put("col6", "A10000");
                homepageDiagZY.put("col7", "门（急）诊西医诊断");
                TransDataSourceExtend transDataSourceZY = new TransDataSourceExtend();
                copyTransDataSourceCommon(homepageDiagZY, transDataSourceZY, transStaskId);
                settles.add(transDataSourceZY);
                //单独处理西医诊断部分
                Map<String, String> homepageDiagXY = new HashMap<>();
                homepageDiagXY.put("fileRowId", homepage.get("fileRowId"));
                homepageDiagXY.put("dataType", homepage.get("dataType"));
                homepageDiagXY.put("col1", homepage.get("col1"));
                homepageDiagXY.put("col2", homepage.get("col63"));
                homepageDiagXY.put("col3", homepage.get("col64"));
                homepageDiagXY.put("col6", "A10000");
                homepageDiagXY.put("col7", "门（急）诊西医诊断");
                TransDataSourceExtend transDataSourceXY = new TransDataSourceExtend();
                copyTransDataSourceCommon(homepageDiagXY, transDataSourceXY, transStaskId);
                settles.add(transDataSourceXY);
                for (int i = 67; i < 99; i += 3) {
                    Map<String, String> homepageDiag = new HashMap<>();
                    homepageDiag.put("fileRowId", homepage.get("fileRowId"));
                    homepageDiag.put("dataType", homepage.get("dataType"));
                    homepageDiag.put("col1", homepage.get("col1"));
                    homepageDiag.put("col2", homepage.get("col" + i));
                    homepageDiag.put("col3", homepage.get("col" + (i + 1)));
                    homepageDiag.put("col4", homepage.get("col" + (i + 2)));
                    if (StringUtils.isNotEmpty(homepage.get("col" + (i + 2)))) {
                        homepageDiag.put("col5", getConfigAttrValue(20220111l, homepage.get("col" + (i + 2))));
                    }
                    //设置主诊断标识
                    if (i == 67) {
                        homepageDiag.put("col8", "1");
                    } else {
                        homepageDiag.put("col8", "0");
                    }
                    if (StringUtils.isNotEmpty(homepage.get("col" + i))) {
                        TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                        copyTransDataSourceCommon(homepageDiag, transDataSource, transStaskId);
                        settles.add(transDataSource);
                    }
                }
            } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO.equals(homepage.get("dataType"))) {
                for (int i = 124; i < 203; i += 11) {
                    Map<String, String> homepageOper = new HashMap<>();
                    homepageOper.put("fileRowId", homepage.get("fileRowId"));
                    homepageOper.put("dataType", homepage.get("dataType"));
                    homepageOper.put("col1", homepage.get("col1"));
                    homepageOper.put("col2", homepage.get("col" + i));
                    homepageOper.put("col3", homepage.get("col" + (i + 1)));
                    homepageOper.put("col4", homepage.get("col" + (i + 2)));
                    homepageOper.put("col5", homepage.get("col" + (i + 3)));
                    homepageOper.put("col6", homepage.get("col" + (i + 4)));
                    homepageOper.put("col7", homepage.get("col" + (i + 5)));
                    homepageOper.put("col8", homepage.get("col" + (i + 6)));
                    homepageOper.put("col9", homepage.get("col" + (i + 7)));
                    if (i == 124) {
                        homepageOper.put("col10", "1");
                    } else {
                        homepageOper.put("col10", "0");
                    }
                }
                for (int i = 39; i < 50; i += 2) {
                    Map<String, String> homepageOper = new HashMap<>();
                    homepageOper.put("fileRowId", homepage.get("fileRowId"));
                    homepageOper.put("dataType", homepage.get("dataType"));
                    homepageOper.put("col1", homepage.get("col1"));
                    homepageOper.put("col2", homepage.get("col" + i));
                    homepageOper.put("col3", homepage.get("col" + (i + 1)));
                    homepageOper.put("col4", homepage.get("col" + (i + 2)));
                    homepageOper.put("col11", BusiConstants.DIAGNOSIS_TYPE_Z10000);
                    homepageOper.put("col12", BusiConstants.DIAGNOSIS_TYPE_NAME_Z10000);
                    if (StringUtils.isNotEmpty(homepage.get("col" + i))) {
                        TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                        copyTransDataSourceCommon(homepageOper, transDataSource, transStaskId);
                        settles.add(transDataSource);
                    }
                }
            } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO.equals(homepage.get("dataType"))) {
                //feeItemInfo 233-308,308-319
                for (int i = 234; i < 308; i += 4) {
                    Map<String, String> homepageFee = new HashMap<>();
                    homepageFee.put("fileRowId", homepage.get("fileRowId"));
                    homepageFee.put("dataType", homepage.get("dataType"));
                    homepageFee.put("col1", homepage.get("col1"));
                    homepageFee.put("col2", homepage.get("col" + i));
                    homepageFee.put("col6", homepage.get("col" + (i + 1)));
                    homepageFee.put("col7", homepage.get("col" + (i + 2)));
                    homepageFee.put("col8", homepage.get("col" + (i + 3)));
                    homepageFee.put("col9", homepage.get("col" + (i + 4)));
                    //this.dealHomepageFeeKcUse(homepageFee, i);
                    int m = i - 234;
                    String name = BusiConstants.FEE_TYPE_ITEM_ID_NAMES.get(m);
                    homepageFee.put("col4", name);
                    homepageFee.put("col3", String.valueOf(m));
                    homepageFee.put("col5", String.valueOf(m));
                    TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                    copyTransDataSourceCommon(homepageFee, transDataSource, transStaskId);
                    settles.add(transDataSource);
                }
                for (int i = 309; i <= 319; i++) {
                    Map<String, String> homepageFee = new HashMap<>();
                    homepageFee.put("fileRowId", homepage.get("fileRowId"));
                    homepageFee.put("dataType", homepage.get("dataType"));
                    homepageFee.put("col1", homepage.get("col1"));
                    homepageFee.put("col2", homepage.get("col" + i));
                    this.dealHomepageFeeKcUse(homepageFee, i);
                    TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                    copyTransDataSourceCommon(homepageFee, transDataSource, transStaskId);
                    settles.add(transDataSource);
                }
            } else {
                //其他类型未处理
            }
        }
    }

    /*kc用添加费用部分信息*/
    private void dealHomepageFeeKcUse(Map<String, String> homepageFee, int i) {
        switch (i) {
//            case 234: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_69);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_69);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_79);
//                break;
//            }
//            case 239: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_99);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_99);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_99);
//                break;
//            }
//            case 244: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_59);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_59);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
//                break;
//            }
//            case 249: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_58);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_58);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
//                break;
//            }
//            case 254: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_57);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_57);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
//                break;
//            }
//            case 259: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_56);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_56);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
//                break;
//            }
//            case 264: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_54);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_54);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
//                break;
//            }
//            case 269: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_53);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_53);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
//                break;
//            }
//            case 274: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_52);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_52);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
//                break;
//            }
//            case 279: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_51);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_51);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
//                break;
//            }
//            case 284: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_49);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_49);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
//                break;
//            }
//            case 289: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_48);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_48);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
//                break;
//            }
//            case 294: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_47);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_47);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
//                break;
//            }
//            case 299: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_45);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_45);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
//                break;
//            }
//            case 304: {
//                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_44);
//                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_44);
//                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_44);
//                break;
//            }
            //此后，单个处理
            case 309: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_30010001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_74);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_74);
                break;
            }
            case 310: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_30030001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_79);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_30030001);
                break;
            }
            case 311: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_30040001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_78);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_78);
                break;
            }
            case 312: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_30050001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_77);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_77);
                break;
            }
            case 313: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_30060001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_76);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_76);
                break;
            }
            case 314: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_30070001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_75);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_75);
                break;
            }
            case 315: {
                homepageFee.put("col3", "FJ69");
                homepageFee.put("col4", "医院负担");
                homepageFee.put("col5", "FJ69");
                break;
            }
            case 316: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_40010001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_99);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_99);
                break;
            }
            case 317: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_40020001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_98);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_98);
                break;
            }
            case 318: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_40030001);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_96);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_97);
                break;
            }
            case 319: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_10080005);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_30);
                homepageFee.put("col5", BusiConstants.LIST_FEE_FEETYPE_30);
                break;
            }
        }
    }

    /*kc用导入数据到transData中*/
    private void copyTransDataSourceKcUse
    (List<Map<String, String>> homepageMaps, List<TransDataSource> homepages, List<TransDataSourceExtendNd> homepageNds, Long
            transStaskId) {
        // homepage 0-35,50-62,99-123,203-233,319-334
        for (Map<String, String> settle : homepageMaps) {
            TransDataSource transDataSource = new TransDataSource();
            homepages.add(transDataSource);
            String col5 = settle.get("col5");
            String fileRowId = settle.get("fileRowId");
            transDataSource.setTransTaskId(transStaskId);
            String pattern = "^([1-9]\\d*)|(0)$";
            if (Pattern.matches(pattern, col5)) {
                transDataSource.setDataKeyId(Long.valueOf(col5));
            } else {
                // TODO 后续考虑是否需要存在(暂时关闭)
                // transDataSource.setDataKeyId(DateUtils.getNowDate().getTime());
                transDataSource.setDataKeyId(Long.parseLong(col5));
            }
            transDataSource.setFileRowId(Integer.valueOf(fileRowId));
            transDataSource.setCOL5(col5);
            transDataSource.setDataType(settle.get("dataType"));
            //超过100行了，另存一张表
            TransDataSourceExtendNd transDataSourceExtendNd = new TransDataSourceExtendNd();
            homepageNds.add(transDataSourceExtendNd);
            transDataSourceExtendNd.setTransTaskId(transStaskId);
            if (Pattern.matches(pattern, col5)) {
                transDataSourceExtendNd.setDataKeyId(Long.valueOf(col5));
            } else {
                // TODO 后续考虑是否需要存在(暂时关闭)
                // transDataSource.setDataKeyId(DateUtils.getNowDate().getTime());
                transDataSourceExtendNd.setDataKeyId(Long.parseLong(col5));
            }
            transDataSourceExtendNd.setFileRowId(Integer.valueOf(fileRowId));
            transDataSourceExtendNd.setDataType(settle.get("dataType"));
            // homepage 0-35,50-62,99-123,203-233,319-334
            if (settle.get("col1") != null) {
                transDataSource.setCOL1(settle.get("col1"));
            }
            if (settle.get("col2") != null) {
                transDataSource.setCOL2(settle.get("col2"));
            }
            if (settle.get("col3") != null) {
                transDataSource.setCOL3(settle.get("col3"));
            }
            if (settle.get("col4") != null) {
                transDataSource.setCOL4(settle.get("col4"));
            }
//            if (settle.get("col5") != null) {
//                transDataSource.setCOL5(settle.get("col5"));
//            }
            if (settle.get("col6") != null) {
                transDataSource.setCOL6(settle.get("col6"));
            }
            if (settle.get("col7") != null) {
                transDataSource.setCOL7(settle.get("col7"));
            }
            if (settle.get("col8") != null) {
                transDataSource.setCOL8(settle.get("col8"));
            }
            if (settle.get("col9") != null) {
                transDataSource.setCOL9(settle.get("col9"));
            }
            if (settle.get("col10") != null) {
                transDataSource.setCOL10(settle.get("col10"));
            }
            if (settle.get("col11") != null) {
                transDataSource.setCOL11(settle.get("col11"));
            }
            if (settle.get("col12") != null) {
                transDataSource.setCOL12(settle.get("col12"));
            }
            if (settle.get("col13") != null) {
                transDataSource.setCOL13(settle.get("col13"));
            }
            if (settle.get("col14") != null) {
                transDataSource.setCOL14(settle.get("col14"));
            }
            if (settle.get("col15") != null) {
                transDataSource.setCOL15(settle.get("col15"));
            }
            if (settle.get("col16") != null) {
                transDataSource.setCOL16(settle.get("col16"));
            }
            if (settle.get("col17") != null) {
                transDataSource.setCOL17(settle.get("col17"));
            }
            if (settle.get("col18") != null) {
                transDataSource.setCOL18(settle.get("col18"));
            }
            if (settle.get("col19") != null) {
                transDataSource.setCOL19(settle.get("col19"));
            }
            if (settle.get("col20") != null) {
                transDataSource.setCOL20(settle.get("col20"));
            }
            if (settle.get("col21") != null) {
                transDataSource.setCOL21(settle.get("col21"));
            }
            if (settle.get("col22") != null) {
                transDataSource.setCOL22(settle.get("col22"));
            }
            if (settle.get("col23") != null) {
                transDataSource.setCOL23(settle.get("col23"));
            }
            if (settle.get("col24") != null) {
                transDataSource.setCOL24(settle.get("col24"));
            }
            if (settle.get("col25") != null) {
                transDataSource.setCOL25(settle.get("col25"));
            }
            if (settle.get("col26") != null) {
                transDataSource.setCOL26(settle.get("col26"));
            }
            if (settle.get("col27") != null) {
                transDataSource.setCOL27(settle.get("col27"));
            }
            if (settle.get("col28") != null) {
                transDataSource.setCOL28(settle.get("col28"));
            }
            if (settle.get("col29") != null) {
                transDataSource.setCOL29(settle.get("col29"));
            }
            if (settle.get("col30") != null) {
                transDataSource.setCOL30(settle.get("col30"));
            }
            if (settle.get("col31") != null) {
                transDataSource.setCOL31(settle.get("col31"));
            }
            if (settle.get("col32") != null) {
                transDataSource.setCOL32(settle.get("col32"));
            }
            if (settle.get("col33") != null) {
                transDataSource.setCOL33(settle.get("col33"));
            }
            if (settle.get("col34") != null) {
                transDataSource.setCOL34(settle.get("col34"));
            }
            if (settle.get("col35") != null) {
                transDataSource.setCOL35(settle.get("col35"));
            }
            // homepage 0-35,50-62,99-123,203-233,319-334
            if (settle.get("col51") != null) {
                transDataSource.setCOL36(settle.get("col51"));
            }
            if (settle.get("col52") != null) {
                transDataSource.setCOL37(settle.get("col52"));
            }
            if (settle.get("col53") != null) {
                transDataSource.setCOL38(settle.get("col53"));
            }
            if (settle.get("col54") != null) {
                transDataSource.setCOL39(settle.get("col54"));
            }
            if (settle.get("col55") != null) {
                transDataSource.setCOL40(settle.get("col55"));
            }
            if (settle.get("col56") != null) {
                transDataSource.setCOL41(settle.get("col56"));
            }
            if (settle.get("col57") != null) {
                transDataSource.setCOL42(settle.get("col57"));
            }
            if (settle.get("col58") != null) {
                transDataSource.setCOL43(settle.get("col58"));
            }
            if (settle.get("col59") != null) {
                transDataSource.setCOL44(settle.get("col59"));
            }
            if (settle.get("col60") != null) {
                transDataSource.setCOL45(settle.get("col60"));
            }
            if (settle.get("col61") != null) {
                transDataSource.setCOL46(settle.get("col61"));
            }
            if (settle.get("col62") != null) {
                transDataSource.setCOL47(settle.get("col62"));
            }
            // homepage 0-35,50-62,99-123,203-233,319-334
            if (settle.get("col100") != null) {
                transDataSource.setCOL48(settle.get("col100"));
            }
            if (settle.get("col101") != null) {
                transDataSource.setCOL49(settle.get("col101"));
            }
            if (settle.get("col102") != null) {
                transDataSource.setCOL50(settle.get("col102"));
            }
            if (settle.get("col103") != null) {
                transDataSource.setCOL51(settle.get("col103"));
            }
            if (settle.get("col104") != null) {
                transDataSource.setCOL52(settle.get("col104"));
            }
            if (settle.get("col105") != null) {
                transDataSource.setCOL53(settle.get("col105"));
            }
            if (settle.get("col106") != null) {
                transDataSource.setCOL54(settle.get("col106"));
            }
            if (settle.get("col107") != null) {
                transDataSource.setCOL55(settle.get("col107"));
            }
            if (settle.get("col108") != null) {
                transDataSource.setCOL56(settle.get("col108"));
            }
            if (settle.get("col109") != null) {
                transDataSource.setCOL57(settle.get("col109"));
            }
            if (settle.get("col110") != null) {
                transDataSource.setCOL58(settle.get("col110"));
            }
            if (settle.get("col111") != null) {
                transDataSource.setCOL59(settle.get("col111"));
            }
            if (settle.get("col112") != null) {
                transDataSource.setCOL60(settle.get("col112"));
            }
            if (settle.get("col113") != null) {
                transDataSource.setCOL61(settle.get("col113"));
            }
            if (settle.get("col114") != null) {
                transDataSource.setCOL62(settle.get("col114"));
            }
            if (settle.get("col115") != null) {
                transDataSource.setCOL63(settle.get("col115"));
            }
            if (settle.get("col116") != null) {
                transDataSource.setCOL64(settle.get("col116"));
            }
            if (settle.get("col117") != null) {
                transDataSource.setCOL65(settle.get("col117"));
            }
            if (settle.get("col118") != null) {
                transDataSource.setCOL66(settle.get("col118"));
            }
            if (settle.get("col119") != null) {
                transDataSource.setCOL67(settle.get("col119"));
            }
            if (settle.get("col120") != null) {
                transDataSource.setCOL68(settle.get("col120"));
            }
            if (settle.get("col121") != null) {
                transDataSource.setCOL69(settle.get("col121"));
            }
            if (settle.get("col122") != null) {
                transDataSource.setCOL70(settle.get("col122"));
            }
            if (settle.get("col123") != null) {
                transDataSource.setCOL71(settle.get("col123"));
            }
            // homepage 0-35,50-62,99-123,203-233,319-334
            if (settle.get("col204") != null) {
                transDataSource.setCOL72(settle.get("col204"));
            }
            if (settle.get("col205") != null) {
                transDataSource.setCOL73(settle.get("col205"));
            }
            if (settle.get("col206") != null) {
                transDataSource.setCOL74(settle.get("col206"));
            }
            if (settle.get("col207") != null) {
                transDataSource.setCOL75(settle.get("col207"));
            }
            if (settle.get("col208") != null) {
                transDataSource.setCOL76(settle.get("col208"));
            }
            if (settle.get("col209") != null) {
                transDataSource.setCOL77(settle.get("col209"));
            }
            if (settle.get("col210") != null) {
                transDataSource.setCOL78(settle.get("col210"));
            }
            if (settle.get("col211") != null) {
                transDataSource.setCOL79(settle.get("col211"));
            }
            if (settle.get("col212") != null) {
                transDataSource.setCOL80(settle.get("col212"));
            }
            if (settle.get("col213") != null) {
                transDataSource.setCOL81(settle.get("col213"));
            }
            if (settle.get("col214") != null) {
                transDataSource.setCOL82(settle.get("col214"));
            }
            if (settle.get("col215") != null) {
                transDataSource.setCOL83(settle.get("col215"));
            }
            if (settle.get("col216") != null) {
                transDataSource.setCOL84(settle.get("col216"));
            }
            if (settle.get("col217") != null) {
                transDataSource.setCOL85(settle.get("col217"));
            }
            if (settle.get("col218") != null) {
                transDataSource.setCOL86(settle.get("col218"));
            }
            if (settle.get("col219") != null) {
                transDataSource.setCOL87(settle.get("col219"));
            }
            if (settle.get("col220") != null) {
                transDataSource.setCOL88(settle.get("col220"));
            }
            if (settle.get("col221") != null) {
                transDataSource.setCOL89(settle.get("col221"));
            }
            if (settle.get("col222") != null) {
                transDataSource.setCOL90(settle.get("col222"));
            }
            if (settle.get("col223") != null) {
                transDataSource.setCOL91(settle.get("col223"));
            }
            if (settle.get("col224") != null) {
                transDataSource.setCOL92(settle.get("col224"));
            }
            if (settle.get("col225") != null) {
                transDataSource.setCOL93(settle.get("col225"));
            }
            if (settle.get("col226") != null) {
                transDataSource.setCOL94(settle.get("col226"));
            }
            if (settle.get("col227") != null) {
                transDataSource.setCOL95(settle.get("col227"));
            }
            if (settle.get("col228") != null) {
                transDataSource.setCOL96(settle.get("col228"));
            }
            if (settle.get("col229") != null) {
                transDataSource.setCOL97(settle.get("col229"));
            }
            if (settle.get("col230") != null) {
                transDataSource.setCOL98(settle.get("col230"));
            }
            if (settle.get("col231") != null) {
                transDataSource.setCOL99(settle.get("col231"));
            }
            if (settle.get("col232") != null) {
                transDataSourceExtendNd.setCOL1(settle.get("col232"));
            }
            if (settle.get("col233") != null) {
                transDataSourceExtendNd.setCOL2(settle.get("col233"));
            }
            // homepage 0-35,50-62,99-123,203-233,319-334
            if (settle.get("col320") != null) {
                transDataSourceExtendNd.setCOL3(settle.get("col320"));
            }
            if (settle.get("col321") != null) {
                transDataSourceExtendNd.setCOL4(settle.get("col321"));
            }
            if (settle.get("col322") != null) {
                transDataSourceExtendNd.setCOL5(settle.get("col322"));
            }
            if (settle.get("col323") != null) {
                transDataSourceExtendNd.setCOL6(settle.get("col323"));
            }
            if (settle.get("col324") != null) {
                transDataSourceExtendNd.setCOL7(settle.get("col324"));
            }
            if (settle.get("col325") != null) {
                transDataSourceExtendNd.setCOL8(settle.get("col325"));
            }
            if (settle.get("col326") != null) {
                transDataSourceExtendNd.setCOL9(settle.get("col326"));
            }
            if (settle.get("col327") != null) {
                transDataSourceExtendNd.setCOL10(settle.get("col327"));
            }
            if (settle.get("col328") != null) {
                transDataSourceExtendNd.setCOL11(settle.get("col328"));
            }
            if (settle.get("col329") != null) {
                transDataSourceExtendNd.setCOL12(settle.get("col329"));
            }
            if (settle.get("col330") != null) {
                transDataSourceExtendNd.setCOL13(settle.get("col330"));
            }
            if (settle.get("col331") != null) {
                transDataSourceExtendNd.setCOL14(settle.get("col331"));
            }
            if (settle.get("col332") != null) {
                transDataSourceExtendNd.setCOL15(settle.get("col332"));
            }
            if (settle.get("col333") != null) {
                transDataSourceExtendNd.setCOL16(settle.get("col333"));
            }
            if (settle.get("col334") != null) {
                transDataSourceExtendNd.setCOL17(settle.get("col334"));
            }
            Date now = new Date();
            transDataSource.setCreateDate(now);
            transDataSource.setUpdateDate(now);
            transDataSource.setStatusDate(now);
            transDataSource.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            transDataSource.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            transDataSource.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));

            transDataSourceExtendNd.setCreateDate(now);
            transDataSourceExtendNd.setUpdateDate(now);
            transDataSourceExtendNd.setStatusDate(now);
            transDataSourceExtendNd.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            transDataSourceExtendNd.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            transDataSourceExtendNd.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        }
    }

    @Override
    @Transactional
    public int insertMulitTransDataSourceSingleExtendHomepageListUse
            (Map<String, List<Map<String, String>>> dataListMap) {
        // 1、生成批次号，日期+序号
        Long transStaskId = getTransDataSourceSerialNo();
        // 2、分类复制数据
        List<Map<String, String>> homepageMaps = dataListMap.get("homepageMaps");
        List<TransDataSource> homepages = new ArrayList<>(homepageMaps.size() + 10);
        this.copyTransDataSourceHomepageListUse(homepageMaps, homepages, transStaskId);
        List<Map<String, String>> extendMaps = dataListMap.get("extendMaps");
        int homepageExtendList = extendMaps.size() + 10;
        List<TransDataSourceExtend> homepageExtends = new ArrayList<>(homepageExtendList);
        this.copyTransDataSourceExtendHomepageListUse(extendMaps, homepageExtends, transStaskId);
        //校验科室是否允许导入32 34 38
        Set<String> deptCodes = new HashSet<>();
        for (TransDataSource checkDept : homepages) {
            deptCodes.add(checkDept.getCOL32());
            deptCodes.add(checkDept.getCOL34());
            deptCodes.add(checkDept.getCOL38());
        }
        //todo 暂时关闭
        dealDeptExists(deptCodes);
        //   3、保存数据
        for (TransDataSource soure : homepages) {
            transDataSourceMapper.insertTransDataSource(soure);
        }
        //逐条导入
//        for (TransDataSourceExtend sourceExtend : settleExtends) {
//            traDataSouExtDao.insertTransDataSourceExtend(sourceExtend);
//        }
        //逐万导入
        for (int i = 0; i < homepageExtends.size(); i += 10000) {
            List<TransDataSourceExtend> settleExtends1 = new ArrayList<>();
            if (homepageExtends.size() > i + 10000) {
                for (int z = 0; z < 10000; z++) {
                    settleExtends1.add(homepageExtends.get(i + z));
                }
            } else {
                for (int z = 0; z < homepageExtends.size() - i; z++) {
                    settleExtends1.add(homepageExtends.get(i + z));
                }
            }
            traDataSouExtDao.insertTransDataSourceExtends(settleExtends1);
        }
        // todo 添加异步定时转化数据
        this.addHomepageJobBusi(transStaskId);

        return 1;
    }

    /*异步添加首页部分定时任务数据*/
    @Async("taskExecutor")
    public void addHomepageJobBusi(Long transStaskId) {
        TransDataSource queryTrans = new TransDataSource();
        queryTrans.setTransTaskId(transStaskId);
        List<TransDataSource> transDataSources = transDataSourceMapper.selectTransDataSourceList(queryTrans);
        if (!ListUtil.isListEmpty(transDataSources)) {
            SysJobBusi sysJobBusi = new SysJobBusi();
            sysJobBusi.setBusiStatus("0");
            sysJobBusi.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
            for (TransDataSource tran : transDataSources) {
                sysJobBusi.setDataKey(String.valueOf(tran.getTransDataSourceId()));
                sysJobBusi.setBusiCode(BusiConstants.BUSI_CODE_TRANS_HOMEPAGE);
                sysJobBusiService.insertSysJobBusi(sysJobBusi);
            }
        }
    }

    //病案首页导入列表用 其他信息导入
    private void copyTransDataSourceExtendHomepageListUse
    (List<Map<String, String>> extendMaps, List<TransDataSourceExtend> settles, Long transStaskId) {
        for (Map<String, String> homepage : extendMaps) {
            //拆分数据
            if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_DIAGINFO.equals(homepage.get("dataType"))) {
                //单独处理西医诊断部分
                Map<String, String> homepageDiagZY = new HashMap<>();
                homepageDiagZY.put("fileRowId", homepage.get("fileRowId"));
                homepageDiagZY.put("dataType", homepage.get("dataType"));
                homepageDiagZY.put("col1", homepage.get("col1"));
                homepageDiagZY.put("col2", homepage.get("col47"));
                homepageDiagZY.put("col3", homepage.get("col48"));
                homepageDiagZY.put("col6", "A10000");
                homepageDiagZY.put("col7", "门（急）诊西医诊断");
                TransDataSourceExtend transDataSourceZY = new TransDataSourceExtend();
                copyTransDataSourceCommon(homepageDiagZY, transDataSourceZY, transStaskId);
                settles.add(transDataSourceZY);
                for (int i = 49; i < 112; i += 3) {
                    Map<String, String> homepageDiag = new HashMap<>();
                    homepageDiag.put("fileRowId", homepage.get("fileRowId"));
                    homepageDiag.put("dataType", homepage.get("dataType"));
                    homepageDiag.put("col1", homepage.get("col1"));
                    homepageDiag.put("col2", homepage.get("col" + i));
                    homepageDiag.put("col3", homepage.get("col" + (i + 1)));
                    homepageDiag.put("col4", homepage.get("col" + (i + 2)));
                    if (StringUtils.isNotEmpty(homepage.get("col" + (i + 2)))) {
                        homepageDiag.put("col5", getConfigAttrValue(20220111l, homepage.get("col" + (i + 2))));
                    }
                    if (i == 49) {
                        homepageDiag.put("col8", "1");
                    } else {
                        homepageDiag.put("col8", "0");
                    }
                    if (StringUtils.isNotEmpty(homepageDiag.put("col2", homepage.get("col" + i)))) {
                        TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                        copyTransDataSourceCommon(homepageDiag, transDataSource, transStaskId);
                        settles.add(transDataSource);
                    }
                }
            } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_OPERINFO.equals(homepage.get("dataType"))) {
                for (int i = 134; i < 354; i += 11) {
                    Map<String, String> homepageOper = new HashMap<>();
                    homepageOper.put("fileRowId", homepage.get("fileRowId"));
                    homepageOper.put("dataType", homepage.get("dataType"));
                    homepageOper.put("col1", homepage.get("col1"));
                    homepageOper.put("col2", homepage.get("col" + i));
                    homepageOper.put("col3", homepage.get("col" + (i + 1)));
                    homepageOper.put("col4", homepage.get("col" + (i + 2)));
                    homepageOper.put("col5", homepage.get("col" + (i + 3)));
                    homepageOper.put("col6", homepage.get("col" + (i + 4)));
                    homepageOper.put("col7", homepage.get("col" + (i + 5)));
                    homepageOper.put("col8", homepage.get("col" + (i + 6)));
                    homepageOper.put("col9", homepage.get("col" + (i + 7)));
                    homepageOper.put("col10", homepage.get("col" + (i + 8)));
                    homepageOper.put("col11", homepage.get("col" + (i + 9)));
                    homepageOper.put("col12", homepage.get("col" + (i + 10)));
                    if (i == 134) {
                        homepageOper.put("col13", "1");
                    } else {
                        homepageOper.put("col13", "0");
                    }
                    if (StringUtils.isNotEmpty(homepageOper.put("col2", homepage.get("col" + i)))) {
                        TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                        copyTransDataSourceCommon(homepageOper, transDataSource, transStaskId);
                        settles.add(transDataSource);
                    }
                }
            } else if (BusiConstants.HOMEPAGE_NAME_DATA_TYPE_REL_FEEITEMINFO.equals(homepage.get("dataType"))) {
                for (int i = 365; i <= 394; i++) {
                    Map<String, String> homepageFee = new HashMap<>();
                    homepageFee.put("fileRowId", homepage.get("fileRowId"));
                    homepageFee.put("dataType", homepage.get("dataType"));
                    homepageFee.put("col1", homepage.get("col1"));
                    homepageFee.put("col2", homepage.get("col" + i));
                    this.dealHomepageListFee(homepageFee, i);
                    TransDataSourceExtend transDataSource = new TransDataSourceExtend();
                    copyTransDataSourceCommon(homepageFee, transDataSource, transStaskId);
                    settles.add(transDataSource);
                }
            } else {
                //其他类型未处理
            }
        }
    }

    private void dealHomepageListFee(Map<String, String> homepageFee, int i) {
        switch (i) {
            case 365: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_69);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_69);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_79);
                break;
            }
            case 366: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_99);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_99);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_99);
                break;
            }
            case 367: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_59);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_59);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
                break;
            }
            case 368: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_58);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_58);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
                break;
            }
            case 369: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_57);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_57);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
                break;
            }
            case 370: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_56);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_56);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_59);
                break;
            }
            case 371: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_54);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_54);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
                break;
            }
            case 372: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_53);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_53);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
                break;
            }
            case 373: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_52);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_52);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
                break;
            }
            case 374: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_51);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_51);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_54);
                break;
            }
            case 375: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_49);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_49);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 376: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_48);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_48);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 377: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_47);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_47);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 378: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_46);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_46);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 379: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_45);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_45);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_49);
                break;
            }
            case 380: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_44);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_44);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_44);
                break;
            }
            case 381: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_42);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_42);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_42);
                break;
            }
            case 382: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_37);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_37);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_37);
                break;
            }
            case 383: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_36);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_36);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_37);
                break;
            }
            case 384: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_39);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_39);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_39);
                break;
            }
            case 385: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_38);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_38);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_39);
                break;
            }
            case 386: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_34);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_34);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 387: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_33);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_33);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 388: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_32);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_32);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 389: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_31);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_31);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 390: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_30);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_30);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_34);
                break;
            }
            case 391: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_29);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_29);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_29);
                break;
            }
            case 392: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_28);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_28);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_29);
                break;
            }
            case 393: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_27);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_27);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_29);
                break;
            }
            case 394: {
                homepageFee.put("col3", BusiConstants.LIST_FEE_FEETYPE_24);
                homepageFee.put("col4", BusiConstants.LIST_FEE_FEETYPE_NAME_24);
                homepageFee.put("col5", BusiConstants.LIST_FEE_PTYPE_24);
            }
        }
    }

    @Override
    public Map<String, String> transDataToHomePageForTask(Long transDataSourceId, String transType) {
        TransDataSource transDataSource = transDataSourceMapper.selectTransDataSourceByTransDataSourceId(transDataSourceId);
        return this.transDataToHomePage(transDataSource, transType);
    }

    @Override
    public Map<String, String> transDataToHomePage(TransDataSource transDataSource, String transType) {
        /**
         * 1、校验参数
         * 2、根据参数查询符合条件的数据
         * 3、循环处理，对于单条数据进行处理
         * 4、处理完成数据进行修改状态
         * 5、返回处理结果
         */
        String resultCode = "0";
        String resuleMsg = "处理成功";
        Map<String, String> resultMap = new HashMap<>();
        //1、校验参数
        Long transTaskId = transDataSource.getTransTaskId();
        if (transTaskId == null) {
            // 返回错误
            resultCode = "0001";
            resuleMsg = "参数transTaskId必须填写，请确认！";
            resultMap.put("resultCode", resultCode);
            resultMap.put("resuleMsg", resuleMsg);
            return resultMap;
        }
        // TODO 其他参数待确认
        //2、根据参数查询符合条件的数据
        transDataSource.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<TransDataSource> transDataSources = selectTransDataSourceList(transDataSource);
        if (ListUtil.isListEmpty(transDataSources)) {
            resultCode = "0002";
            resuleMsg = "根据条件没有查询到等待转换的数据参数，请确认！";
            resultMap.put("resultCode", resultCode);
            resultMap.put("resuleMsg", resuleMsg);
            return resultMap;
        }
        List<TransDataSource> successData = new ArrayList<>();
        //3、循环处理，对于单条数据进行处理
        for (TransDataSource source : transDataSources) {
            Map<String, String> transMap = this.transDataToHomePageSingle(source, BusiConstants.TRANS_TYPE_1000);
            String result = transMap.get("resultCode");
            if ("0".equalsIgnoreCase(result)) {
                successData.add(source);
            }
        }
        //  4、处理完成数据进行修改状态
        for (TransDataSource source : transDataSources) {
            this.dealTransDataStatusSingle(source);
        }
        //5、返回处理结果
        resultMap.put("resultCode", resultCode);
        resultMap.put("resuleMsg", resuleMsg);
        return resultMap;
    }

    private Map<String, String> dealTransDataStatusSingle(TransDataSource source) {
        String resultCode = "0";
        String resuleMsg = "处理成功";
        source.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_DEL));
        TransDataSourceHis sourceHis = new TransDataSourceHis();
        BeanUtils.copyProperties(source, sourceHis);
        sourceHis.setDumpDate(new Date());
        sourceHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
        int i = transDataSourceHisDao.insertTransDataSourceHis(sourceHis);
        if (i > 0) {
            transDataSourceMapper.deleteTransDataSourceByTransDataSourceId(source.getTransDataSourceId());
        }
        Long transTaskId = source.getTransTaskId();
        Long dataKeyId = source.getDataKeyId();
        TransDataSourceExtend qrySourceExtend = new TransDataSourceExtend();
        qrySourceExtend.setTransTaskId(transTaskId);
        qrySourceExtend.setDataKeyId(dataKeyId);
        List<TransDataSourceExtend> traDataSouExts = traDataSouExtDao.selectTransDataSourceExtendList(qrySourceExtend);
        for (TransDataSourceExtend sourceExt : traDataSouExts) {
            TransDataSourceExtendHis sourceExtHis = new TransDataSourceExtendHis();
            BeanUtils.copyProperties(sourceExt, sourceExtHis);
            sourceExtHis.setDumpDate(new Date());
            sourceExtHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
            int count = traDataSouExtHisDao.insertTransDataSourceExtendHis(sourceExtHis);
            if (count > 0) {
                traDataSouExtDao.deleteTransDataSourceExtendByTransDataSourceExtendId(sourceExt.getTransDataSourceExtendId());
            }
        }
        Map<String, String> resultMap = new HashMap<>();
        resultMap.put("resultCode", resultCode);
        resultMap.put("resuleMsg", resuleMsg);
        return resultMap;
    }

    @Override
    public Map<String, String> transDataToHomePageSingle(TransDataSource source, String transType) {
        String resultCode = "0";
        String resuleMsg = "处理成功";
        Map<String, String> resultMap = new HashMap<>();
        MedicalHomePage homePage = null;
        try {
            if (BusiConstants.TRANS_TYPE_1000.equalsIgnoreCase(transType)) {
                homePage = this.copyTransDataToHomePage1000(source);
                this.copyTransDataToHomePageExt1000(source, homePage);
            }
        } catch (Exception e) {
            e.printStackTrace();
            resultCode = "0001";
            resuleMsg = "处理失败";
        }
        resultMap.put("resultCode", resultCode);
        resultMap.put("resuleMsg", resuleMsg);
        return resultMap;
    }


    private void copyTransDataToHomePageExt1000(TransDataSource source, MedicalHomePage homePage) {
        List<HomepageDiagnosisExtend> list = new ArrayList<>();
        Long transTaskId = source.getTransTaskId();
        Long dataKeyId = source.getDataKeyId();
        TransDataSourceExtend qrySourceExtend = new TransDataSourceExtend();
        qrySourceExtend.setTransTaskId(transTaskId);
        qrySourceExtend.setDataKeyId(dataKeyId);
        List<TransDataSourceExtend> traDataSouExts = traDataSouExtDao.selectTransDataSourceExtendList(qrySourceExtend);
        for (TransDataSourceExtend traDataSouExt : traDataSouExts) {
            this.copyTransDataExtendSign1000(traDataSouExt, homePage);
        }
    }

    private void copyTransDataExtendSign1000(TransDataSourceExtend transExt, MedicalHomePage homePage) {
        String dataType = transExt.getDataType();
        if ("diagInfo".equalsIgnoreCase(dataType)) {
            this.copyTransDataExtendToDiagSign1000(transExt);
        } else if ("operInfo".equalsIgnoreCase(dataType)) {
            this.copyTransDataExtendToOperSign1000(transExt);
        } else if ("feeItemInfo".equalsIgnoreCase(dataType)) {
            //this.copyTransDataExtendToFeeItemSign1000(transExt);
            this.copyTransDataExtendToFeesItemSign1000(transExt);
        } else if ("feePlanSettle".equalsIgnoreCase(dataType)) {
            this.copyTransDataExtendToFeePlanSign1000(transExt);
        } else {

        }

    }

    /*转化为新费用模型*/
    private void copyTransDataExtendToFeesItemSign1000(TransDataSourceExtend transExt) {
        ListFees fees = new ListFees();
        String admissionNo = transExt.getCOL1();
        fees.setAdmissionNo(admissionNo);
        fees.setPtype(BusiConstants.LIST_FEE_PTYPE_1);
        fees.setFeeType(BusiConstants.LIST_FEE_FEETYPE_1);
        String col2 = transExt.getCOL2();
        if (StringUtils.checkAllNumber(col2)) {
            fees.setFeeType(col2);
            fees.setItemId(col2);
            fees.setItemName(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REL.get(col2));
            fees.setItemTypeId(col2);
            fees.setItemTypeName(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REL.get(col2));
        } else {
            fees.setItemName(col2);
            fees.setItemId(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.get(col2));
            fees.setItemTypeName(col2);
            fees.setItemTypeId(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.get(col2));
            fees.setFeeType(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.get(col2));
        }
        String col3 = transExt.getCOL3();
        if (StringUtils.checkAllNumber(col3)) {
            fees.setCosts(new BigDecimal(col3));
        }
        String col4 = transExt.getCOL4();
        if (StringUtils.checkAllNumber(col4)) {
            fees.setItemClaaSumfee(new BigDecimal(col4));
        }
        String col5 = transExt.getCOL5();
        if (StringUtils.checkAllNumber(col5)) {
            fees.setItemClabAmt(new BigDecimal(col5));
        }
        String col6 = transExt.getCOL6();
        if (StringUtils.checkAllNumber(col6)) {
            fees.setItemFulamtOwnpayAmt(new BigDecimal(col6));
        }
        String col7 = transExt.getCOL7();
        if (StringUtils.isNotEmpty(col7)) {
            fees.setItemOwnpayAmt(new BigDecimal(col7));
        }
        fees.setSindiseCodeCode(transExt.getCOL8());
        fees.setDaysrgCodeCode(transExt.getCOL9());
        String col10 = transExt.getCOL10();
        if (StringUtils.checkAllNumber(col10)) {
            fees.setItemClaaAmt(new BigDecimal(col10));
        }
        String col11 = transExt.getCOL11();
        if (StringUtils.checkAllNumber(col11)) {
            fees.setItemOthAmt(new BigDecimal(col11));
        }
        CommonUtils.copyEntity(fees);
        listFeesService.insertListFees(fees);

    }

    private void copyTransDataExtendToDiagSign1000(TransDataSourceExtend transExt) {
        HomepageDiagnosises extend = new HomepageDiagnosises();
        extend.setAdmissionNo(transExt.getCOL1());
        extend.setDiagnosisType(transExt.getCOL2());
        extend.setMaindiagFlag(transExt.getCOL3());
        extend.setDiagnosisCode(transExt.getCOL4());
        extend.setDiagnosisName(transExt.getCOL5());
        extend.setAdmCondType(transExt.getCOL6());
        extend.setDiagnosisSort(Long.valueOf(transExt.getFileRowId()));
        extend.setDiagField(BusiConstants.DIAG_FIELD_2000);
        extend.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        this.copyEntity(extend);
        homepageDiagnosisesService.insertHomepageDiagnosises(extend);
    }

    private void copyTransDataExtendToOperSign1000(TransDataSourceExtend transExt) {
        //手术信息位置
        ListOperation oper = new ListOperation();
        oper.setAdmissionNo(transExt.getCOL1());
        String col5 = transExt.getCOL5();
        if (StringUtils.isNotEmpty(col5)) {
            Date date = DateUtils.parseDate(col5);
            oper.setOperationDate(date);
        }
        oper.setOperationRecordNo(String.valueOf(transExt.getFileRowId()));
        oper.setAnaesthesiaType(transExt.getCOL6());
        this.copyEntity(oper);
        listOperationDao.insertListOperation(oper);
        ListOperationDetail operDet = new ListOperationDetail();
        operDet.setAdmissionNo(transExt.getCOL1());
        operDet.setIsMajorIden(transExt.getCOL2());
        operDet.setOperationName(transExt.getCOL3());
        operDet.setOperationCode(transExt.getCOL4());
        operDet.setOperationNo(String.valueOf(transExt.getFileRowId()));
        operDet.setRemark(transExt.getCOL6());
        if (oper != null) {
            operDet.setListOperationId(oper.getListOperationId());
        }
        this.copyEntity(operDet);
        listOperationDetailDao.insertListOperationDetail(operDet);
    }

    private void copyTransDataExtendToFeeItemSign1000(TransDataSourceExtend transExt) {
        ListFee fee = new ListFee();
        String admissionNo = transExt.getCOL1();
        fee.setAdmissionNo(admissionNo);
        fee.setPTYPE(BusiConstants.LIST_FEE_PTYPE_1);
        fee.setFEETYPE(BusiConstants.LIST_FEE_FEETYPE_1);
        String col2 = transExt.getCOL2();
        if (StringUtils.checkAllNumber(col2)) {
            fee.setFEETYPE(col2);
            fee.setItemId(col2);
            fee.setItemName(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REL.get(col2));
            fee.setItemTypeId(col2);
            fee.setItemTypeName(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REL.get(col2));
        } else {
            fee.setItemName(col2);
            fee.setItemId(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.get(col2));
            fee.setItemTypeName(col2);
            fee.setItemTypeId(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.get(col2));
            fee.setFEETYPE(BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REVERSE_REL.get(col2));
        }
        String col3 = transExt.getCOL3();
        if (StringUtils.checkAllNumber(col3)) {
            fee.setCosts(new BigDecimal(col3));
        }
        this.copyEntity(fee);
        listFeeDao.insertListFee(fee);
        ListFeeExt feeExt = new ListFeeExt();
        feeExt.setAdmissionNo(admissionNo);
        feeExt.setListFeeId(fee.getListFeeId());
        String col4 = transExt.getCOL4();
        if (StringUtils.checkAllNumber(col4)) {
            feeExt.setItemClaaSumfee(new BigDecimal(col4));
        }
        String col5 = transExt.getCOL5();
        if (StringUtils.checkAllNumber(col5)) {
            feeExt.setItemClabAmt(new BigDecimal(col5));
        }
        String col6 = transExt.getCOL6();
        if (StringUtils.checkAllNumber(col6)) {
            feeExt.setItemFulamtOwnpayAmt(new BigDecimal(col6));
        }
        String col7 = transExt.getCOL7();
        if (StringUtils.isNotEmpty(col7)) {
            feeExt.setItemOwnpayAmt(new BigDecimal(col7));
        }
        feeExt.setSindiseCodeCode(transExt.getCOL8());
        feeExt.setDaysrgCodeCode(transExt.getCOL9());
        String col10 = transExt.getCOL10();
        if (StringUtils.checkAllNumber(col10)) {
            feeExt.setItemClaaAmt(new BigDecimal(col10));
        }
        String col11 = transExt.getCOL11();
        if (StringUtils.checkAllNumber(col11)) {
            feeExt.setItemOthAmt(new BigDecimal(col11));
        }
        this.copyEntity(feeExt);
        listFeeExtDao.insertListFeeExt(feeExt);
    }

    private void copyTransDataExtendToFeePlanSign1000(TransDataSourceExtend transExt) {
        ListFee fee = new ListFee();
        String admissionNo = transExt.getCOL1();
        fee.setAdmissionNo(admissionNo);
        fee.setPTYPE(BusiConstants.LIST_FEE_PTYPE_69);
        fee.setFEETYPE(BusiConstants.LIST_FEE_FEETYPE_69);
        String col2 = transExt.getCOL2();
        fee.setItemId(col2);
        fee.setItemTypeId(col2);
        String col3 = transExt.getCOL3();
        fee.setItemName(col3);
        fee.setItemTypeName(col3);
        String col4 = transExt.getCOL4();
        if (StringUtils.isNotEmpty(col4)) {
            fee.setCosts(new BigDecimal(col4));
        }
        this.copyEntity(fee);
        listFeeDao.insertListFee(fee);
    }

    private void copyEntity(BaseEntity settleCom) {
        Date now = new Date();
        settleCom.setCreateDate(now);
        settleCom.setUpdateDate(now);
        settleCom.setStatusDate(now);
        settleCom.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        settleCom.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
    }

    private MedicalHomePage copyTransDataToHomePage1000(TransDataSource source) {
        String admissionNo = source.getCOL1();
        MedicalHomePage home = new MedicalHomePage();
        home.setAdmissionNo(admissionNo);
        PatientInfo patient = new PatientInfo();
        MdedrecordsBabyInfo babyInfo = new MdedrecordsBabyInfo();
        babyInfo.setAdmissionNo(admissionNo);
        MdedrecordsBrainInjury brainInjury = new MdedrecordsBrainInjury();
        brainInjury.setAdmissionNo(admissionNo);
        MdedrecordsDischarge discharge = new MdedrecordsDischarge();
        discharge.setAdmissionNo(admissionNo);
        MdedrecordsNursingDay nursingDay = new MdedrecordsNursingDay();
        nursingDay.setAdmissionNo(admissionNo);
        List<HomepageDiagnosisExtend> diagExts = new ArrayList<>();
        List<ListFee> fees = new ArrayList<>();
        List<ListFees> feeNews = new ArrayList<>();
        MdedrecordsVent vent = new MdedrecordsVent();
        vent.setAdmissionNo(admissionNo);

        // home.setMedicalRecordId();
        // hi_setl_lv  医保结算等级
        String col2 = source.getCOL2();
        if (StringUtils.isNotEmpty(col2)) {
            patient.setHiSetlLv(col2);
        }
        String col3 = source.getCOL3();
        if (StringUtils.isNotEmpty(col3)) {
            Date date = DateUtils.parseDate(col3);
            home.setIsUploadDate(date);
        }
        home.setPatientGender(source.getCOL4());
        patient.setGender(source.getCOL4());
        String col5 = source.getCOL5();
        if (StringUtils.isNotEmpty(col5)) {
            Date date = DateUtils.parseDate(col5);
            home.setPatientBirthday(date);
            patient.setDateOfBirth(date);
        }
        // age 年龄
        String col6 = source.getCOL6();
        if (StringUtils.isNotEmpty(col6)) {
            patient.setAge(col6);
        }
        //age_days （年龄不足1周岁）年龄
        String col7 = source.getCOL7();
        if (StringUtils.isNotEmpty(col7)) {
            patient.setAgeDays(col7);
        }

        String col8 = source.getCOL8();
        if (StringUtils.isNotEmpty(col8)) {
            patient.setNationality(col8);
        }
        // naty 民族
        String col9 = source.getCOL9();
        if (StringUtils.isNotEmpty(col9)) {
            patient.setEthnicity(col9);
        }
        // psn_cert_type 患者证件类别
        String col10 = source.getCOL10();
        if (StringUtils.isNotEmpty(col10)) {
            patient.setCertificateType(col10);
        }
        //prfs 职业
        String col11 = source.getCOL11();
        if (StringUtils.isNotEmpty(col11)) {
            patient.setOccupationCode(col11);
            patient.setOccupationName(getConfigAttrValue(2022014L, col11));
        }
        // patn_rlts 与患者关系
        String col12 = source.getCOL12();
        if (StringUtils.isNotEmpty(col12)) {
            patient.setContactPersonRel1(col12);
        }
        // insutype 险种类型
        String col13 = source.getCOL13();
        if (StringUtils.isNotEmpty(col13)) {
            home.setBenefitTypeId(col13);
            home.setBenefitTypeName(getConfigAttrValue(201010139L, col13));
        }
        String col14 = source.getCOL14();
        if (StringUtils.isNotEmpty(col14)) {
            patient.setSpPsnType(col14);
        }
        // insu_admdvs 参保所属医保区划
        String col15 = source.getCOL15();
        if (StringUtils.isNotEmpty(col15)) {
            home.setAreaId(col15);
            home.setAreaName(getConfigAttrValue(201010101L, col15));
        }
        String col16 = source.getCOL16();
        if (StringUtils.isNotEmpty(col16)) {
            babyInfo.setNwbAdmType(col16);
        }
        String col17 = source.getCOL17();
        if (StringUtils.isNotEmpty(col17)) {
            Long l = Long.valueOf(col17);
            home.setNewbornWeight(l);
            babyInfo.setNwbBirWt(l);
        }
        String col18 = source.getCOL18();
        if (StringUtils.isNotEmpty(col18)) {
            Long l = Long.valueOf(col18);
            babyInfo.setInHospWeight(l);
            babyInfo.setNwbAdmWt(l);
        }
        String col19 = source.getCOL19();
        if (StringUtils.isNotEmpty(col19)) {
            Long l = Long.valueOf(col19);
            babyInfo.setMulNwbBirWt(l);
        }
        String col20 = source.getCOL20();
        if (StringUtils.isNotEmpty(col20)) {
            Long l = Long.valueOf(col20);
            babyInfo.setMulNwbAdmWt(l);
        }
        String col21 = source.getCOL21();
        if (StringUtils.isNotEmpty(col21)) {
            home.setOpspDiagCatyCode(col21);
            // TODO 看是否需要NAME
            home.setOpspDiagCatyName(col21);
        }
        String col22 = source.getCOL22();
        if (StringUtils.isNotEmpty(col22)) {
            Date date = DateUtils.parseDate(col22);
            home.setOperatingDate(date);
        }
        String col23 = source.getCOL23();
        if (StringUtils.isNotEmpty(col23)) {
            home.setIptMedType(col23);
        }
        String col24 = source.getCOL24();
        if (StringUtils.isNotEmpty(col24)) {
            home.setClaimTypeId(col24);
            home.setClaimTypeName(getConfigAttrValue(201010131L, col24));
        }
        String col25 = source.getCOL25();
        if (StringUtils.isNotEmpty(col25)) {
            home.setTrtType(col25);
        }
        String col26 = source.getCOL26();
        if (StringUtils.isNotEmpty(col26)) {
            Date date = DateUtils.parseDate(col26);
            home.setAdmissionDate(date);
        }
        String col27 = source.getCOL27();
        if (StringUtils.isNotEmpty(col27)) {
            Date date = DateUtils.parseDate(col27);
            home.setDischargeDate(date);
        }
        String col28 = source.getCOL28();
        if (StringUtils.isNotEmpty(col28)) {
            home.setImdeptCode(col28);
            home.setImdeptName(getConfigAttrValue(201010106L, col28));
        }
        String col29 = source.getCOL29();
        if (StringUtils.isNotEmpty(col29)) {
            home.setTransferdeptCode(col29);
            home.setTransferdeptName(getConfigAttrValue(201010106L, col29));
        }
        String col30 = source.getCOL30();
        if (StringUtils.isNotEmpty(col30)) {
            home.setDeptCode(col30);
            home.setDeptName(getConfigAttrValue(201010106L, col30));
        }
        String col31 = source.getCOL31();
        if (StringUtils.isNotEmpty(col31)) {
            home.setHospitalTime(Integer.parseInt(col31));
        }

        if (BusiConstants.USE_INSIDE_DIAG_CODE) {
            // TODO  这里的原始数据可能出错。
            // 门（急）诊西医诊断
            String col32 = source.getCOL32();
            // 西医诊断疾病代码
            String col34 = source.getCOL34();
            if (StringUtils.isNotEmpty(col32)) {
                HomepageDiagnosisExtend diagExt = new HomepageDiagnosisExtend();
                diagExts.add(diagExt);
                diagExt.setAdmissionNo(admissionNo);
                diagExt.setDiagField(BusiConstants.DIAG_FIELD_1000);
                diagExt.setDiagnosisSort(1L);
                diagExt.setDiagnosisCode(col32);
                if (StringUtils.isEmpty(col34)) {
                    diagExt.setDiagnosisName(this.getDiagNameByCode(col32));
                } else {
                    diagExt.setDiagnosisName(col34);
                }
                diagExt.setDiagnosisType(BusiConstants.DIAGNOSIS_TYPE_A10000);
                diagExt.setDiagnosisTypeName(BusiConstants.DIAGNOSIS_TYPE_NAME_A10000);
            }
            // 门（急）诊中医诊断
            String col33 = source.getCOL33();
            // 中医诊断代码
            String col35 = source.getCOL35();
            if (StringUtils.isNotEmpty(col33)) {
                HomepageDiagnosisExtend diagExt = new HomepageDiagnosisExtend();
                diagExts.add(diagExt);
                diagExt.setAdmissionNo(admissionNo);
                diagExt.setDiagField(BusiConstants.DIAG_FIELD_1000);
                diagExt.setDiagnosisSort(2L);
                diagExt.setDiagnosisCode(col33);
                if (StringUtils.isEmpty(col35)) {
                    diagExt.setDiagnosisName(this.getDiagNameByCode(col33));
                } else {
                    diagExt.setDiagnosisName(col35);
                }
                diagExt.setDiagnosisType(BusiConstants.DIAGNOSIS_TYPE_A11000);
                diagExt.setDiagnosisTypeName(BusiConstants.DIAGNOSIS_TYPE_NAME_A11000);
            }
        } else {
            // TODO  这里的原始数据可能出错。
            // 门（急）诊西医诊断
            String col32 = source.getCOL32();
            // 西医诊断疾病代码
            String col33 = source.getCOL33();
            if (StringUtils.isNotEmpty(col32) || StringUtils.isNotEmpty(col33)) {
                HomepageDiagnosisExtend diagExt = new HomepageDiagnosisExtend();
                diagExts.add(diagExt);
                diagExt.setAdmissionNo(admissionNo);
                diagExt.setDiagField(BusiConstants.DIAG_FIELD_1000);
                diagExt.setDiagnosisSort(1L);
                diagExt.setDiagnosisCode(col33);
                diagExt.setDiagnosisName(col32);
                diagExt.setDiagnosisType(BusiConstants.DIAGNOSIS_TYPE_A10000);
                diagExt.setDiagnosisTypeName(BusiConstants.DIAGNOSIS_TYPE_NAME_A10000);
            }
            // 门（急）诊中医诊断
            String col34 = source.getCOL34();
            // 中医诊断代码
            String col35 = source.getCOL35();
            if (StringUtils.isNotEmpty(col34) || StringUtils.isNotEmpty(col35)) {
                HomepageDiagnosisExtend diagExt = new HomepageDiagnosisExtend();
                diagExts.add(diagExt);
                diagExt.setAdmissionNo(admissionNo);
                diagExt.setDiagField(BusiConstants.DIAG_FIELD_1000);
                diagExt.setDiagnosisSort(2L);
                diagExt.setDiagnosisCode(col35);
                diagExt.setDiagnosisName(col34);
                diagExt.setDiagnosisType(BusiConstants.DIAGNOSIS_TYPE_A11000);
                diagExt.setDiagnosisTypeName(BusiConstants.DIAGNOSIS_TYPE_NAME_A11000);
            }
        }
        // 诊断代码计数
        String col36 = source.getCOL36();
        if (StringUtils.isNotEmpty(col36)) {
            if (StringUtils.checkAllNumber(col36)) {
                home.setDiagCodeCnt(Long.valueOf(col36));
            }
        }
        // 手术操作代码计数
        String col37 = source.getCOL37();
        if (StringUtils.isNotEmpty(col37)) {
            if (StringUtils.checkAllNumber(col37)) {
                home.setOprnOprtCodeCnt(Long.valueOf(col37));
            }
        }
        /**呼吸机使用天数*/
        String col38 = source.getCOL38();
        String col39 = source.getCOL39();
        String col40 = source.getCOL40();
        if (StringUtils.isNotEmpty(col38) || StringUtils.isNotEmpty(col39) || StringUtils.isNotEmpty(col40)) {
            if (StringUtils.checkAllNumber(col38)) {
                vent.setVentUsedDays(Integer.valueOf(col38));
            }
            if (StringUtils.checkAllNumber(col39)) {
                vent.setVentUsedHCnt(Integer.valueOf(col39));
            }
            if (StringUtils.checkAllNumber(col40)) {
                vent.setVentUsedMCnt(Integer.valueOf(col40));
            }
        }
        /**颅脑损伤患者昏迷 mdedrecords_brain_injury*/
        String col41 = source.getCOL41();
        String col42 = source.getCOL42();
        String col43 = source.getCOL43();
        String col44 = source.getCOL44();
        String col45 = source.getCOL45();
        String col46 = source.getCOL46();
        if (StringUtils.isNotEmpty(col41) || StringUtils.isNotEmpty(col42) || StringUtils.isNotEmpty(col43)
                || StringUtils.isNotEmpty(col44) || StringUtils.isNotEmpty(col45) || StringUtils.isNotEmpty(col46)) {
            if (StringUtils.checkAllNumber(col41)) {
                brainInjury.setBrainInjuryBDay(Long.valueOf(col41));
            }
            if (StringUtils.checkAllNumber(col42)) {
                brainInjury.setBrainInjuryBHour(Long.valueOf(col42));
            }
            if (StringUtils.checkAllNumber(col43)) {
                brainInjury.setBrainInjuryBMin(Long.valueOf(col43));
            }
            if (StringUtils.checkAllNumber(col44)) {
                brainInjury.setBrainInjuryDDay(Long.valueOf(col44));
            }
            if (StringUtils.checkAllNumber(col45)) {
                brainInjury.setBrainInjuryDHour(Long.valueOf(col45));
            }
            if (StringUtils.checkAllNumber(col46)) {
                brainInjury.setBrainInjuryDMin(Long.valueOf(col46));
            }
        }
        /**护理天数 mdedrecords_nursing_day*/
        String col47 = source.getCOL47();
        String col48 = source.getCOL48();
        String col49 = source.getCOL49();
        String col50 = source.getCOL50();
        if (StringUtils.isNotEmpty(col47) || StringUtils.isNotEmpty(col48) || StringUtils.isNotEmpty(col49)
                || StringUtils.isNotEmpty(col50)) {
            nursingDay.setGradeSDay(col47);
            nursingDay.setGradeADay(col48);
            nursingDay.setGradeBDay(col49);
            nursingDay.setGradeCDay(col50);
        }
        /**护理天数--end--*/
        /**离院mdedrecords_discharge*/
        String col51 = source.getCOL51();
        if (StringUtils.isNotEmpty(col51)) {
            home.setLeaveHospitalType(col51);
            discharge.setDscgWay(col51);
        }
        String col52 = source.getCOL52();
        if (StringUtils.isNotEmpty(col52)) {
            discharge.setAcpOptinsName(col52);
        }
        String col53 = source.getCOL53();
        if (StringUtils.isNotEmpty(col53)) {
            discharge.setAcpOptinsCode(col53);
        }
        String col54 = source.getCOL54();
        if (StringUtils.isNotEmpty(col54)) {
            discharge.setDscgDaysRinpFlag(col54);
        }
        String col55 = source.getCOL55();
        if (StringUtils.isNotEmpty(col55)) {
            discharge.setRinpPup(col55);
        }
        /**离院--end--*/
        // 业务流水号
        String col56 = source.getCOL56();
        if (StringUtils.isNotEmpty(col56)) {
            home.setTradeNo(col56);
        }
        // 票据代码
        String col57 = source.getCOL57();
        if (StringUtils.isNotEmpty(col57)) {
            home.setBillCode(col57);
        }
        // 票据号码
        String col58 = source.getCOL58();
        if (StringUtils.isNotEmpty(col57)) {
            home.setBillNo(col58);
        }
        // 结算开始日期
        String col59 = source.getCOL59();
        if (StringUtils.isNotEmpty(col59)) {
            Date date = DateUtils.parseDate(col59);
            home.setBillDate(date);
            home.setSetlBegndAte(date);
        }
        // 结算结束日期
        String col60 = source.getCOL60();
        if (StringUtils.isNotEmpty(col60)) {
            Date date = DateUtils.parseDate(col60);
            home.setSetlEndDate(date);
        }
        // 个人自付
        String col61 = source.getCOL61();
        if (StringUtils.isNotEmpty(col61)) {
            ListFee fee = new ListFee();
            ListFees feeNew = new ListFees();
            feeNew.setAdmissionNo(admissionNo);
            feeNews.add(feeNew);
            feeNew.setPtype(BusiConstants.LIST_FEE_TYPE_40010001.get(1));
            feeNew.setFeeType(BusiConstants.LIST_FEE_TYPE_40010001.get(2));
            feeNew.setCosts(new BigDecimal(col61));
            feeNew.setItemId(BusiConstants.LIST_FEE_TYPE_40010001.get(3));
            feeNew.setItemName(BusiConstants.LIST_FEE_TYPE_40010001.get(0));
            feeNew.setItemTypeId(BusiConstants.LIST_FEE_TYPE_40010001.get(3));
            feeNew.setItemTypeName(BusiConstants.LIST_FEE_TYPE_40010001.get(0));
        }
        // 个人自费
        String col62 = source.getCOL62();
        if (StringUtils.isNotEmpty(col62)) {
            ListFees fee = new ListFees();
            fee.setAdmissionNo(admissionNo);
            feeNews.add(fee);
            fee.setPtype(BusiConstants.LIST_FEE_TYPE_40020001.get(1));
            fee.setFeeType(BusiConstants.LIST_FEE_TYPE_40020001.get(2));
            fee.setCosts(new BigDecimal(col62));
            fee.setItemId(BusiConstants.LIST_FEE_TYPE_40020001.get(3));
            fee.setItemName(BusiConstants.LIST_FEE_TYPE_40020001.get(0));
            fee.setItemTypeId(BusiConstants.LIST_FEE_TYPE_40020001.get(3));
            fee.setItemTypeName(BusiConstants.LIST_FEE_TYPE_40020001.get(0));
        }
        // 个人账户支出
        String col63 = source.getCOL63();
        if (StringUtils.isNotEmpty(col63)) {
            ListFees fee = new ListFees();
            fee.setAdmissionNo(admissionNo);
            feeNews.add(fee);
            fee.setPtype(BusiConstants.LIST_FEE_TYPE_40030001.get(1));
            fee.setFeeType(BusiConstants.LIST_FEE_TYPE_40030001.get(2));
            fee.setCosts(new BigDecimal(col63));
            fee.setItemId(BusiConstants.LIST_FEE_TYPE_40030001.get(3));
            fee.setItemName(BusiConstants.LIST_FEE_TYPE_40030001.get(0));
            fee.setItemTypeId(BusiConstants.LIST_FEE_TYPE_40030001.get(3));
            fee.setItemTypeName(BusiConstants.LIST_FEE_TYPE_40030001.get(0));
        }
        // 个人现金支付
        String col64 = source.getCOL64();
        if (StringUtils.isNotEmpty(col64)) {
            ListFees fee = new ListFees();
            fee.setAdmissionNo(admissionNo);
            feeNews.add(fee);
            fee.setPtype(BusiConstants.LIST_FEE_TYPE_40040001.get(1));
            fee.setFeeType(BusiConstants.LIST_FEE_TYPE_40040001.get(2));
            fee.setCosts(new BigDecimal(col64));
            fee.setItemId(BusiConstants.LIST_FEE_TYPE_40040001.get(3));
            fee.setItemName(BusiConstants.LIST_FEE_TYPE_40040001.get(0));
            fee.setItemTypeId(BusiConstants.LIST_FEE_TYPE_40040001.get(3));
            fee.setItemTypeName(BusiConstants.LIST_FEE_TYPE_40040001.get(0));
        }
        // 医保支付方式
        String col65 = source.getCOL65();
        if (StringUtils.isNotEmpty(col65)) {
            patient.setHiPaymtd(col65);
        }
        // 医保编号
        String col66 = source.getCOL66();
        if (StringUtils.isNotEmpty(col66)) {
            patient.setInsuranceNo(col66);
        }
        // 医保类型
        String col67 = source.getCOL67();
        if (StringUtils.isNotEmpty(col67)) {
            patient.setInsuranceType(col67);
        }
        // 门慢门特病种名称
        String col68 = source.getCOL68();
        // 门慢门特病种目录代码
        String col69 = source.getCOL69();
        if (StringUtils.isNotEmpty(col68) || StringUtils.isNotEmpty(col69)) {
            HomepageDiagnosisExtend diagExt = new HomepageDiagnosisExtend();
            diagExt.setAdmissionNo(admissionNo);
            diagExts.add(diagExt);
            diagExt.setDiagnosisName(col68);
            diagExt.setDiagnosisCode(col69);
            diagExt.setDiagnosisSort(1L);
            diagExt.setDiagnosisTypeName(BusiConstants.DIAGNOSIS_TYPE_NAME_C10000);
            diagExt.setDiagnosisType(BusiConstants.DIAGNOSIS_TYPE_C10000);
            diagExt.setDiagField(BusiConstants.DIAG_FIELD_1000);
        }
        // 出院诊断
        String col70 = source.getCOL70();
        if (StringUtils.isNotEmpty(col70)) {
            home.setDischargeDiseaseName(col70);
        }
        // 责任护士姓名
        String col71 = source.getCOL71();
        if (StringUtils.isNotEmpty(col71)) {
            home.setRespNursName(col71);
        }
        // 责任护士代码
        String col72 = source.getCOL72();
        if (StringUtils.isNotEmpty(col72)) {
            home.setRespNursCode(col72);
        }
        // 医保机构经办人代码
        String col73 = source.getCOL73();
        if (StringUtils.isNotEmpty(col73)) {
            home.setHsorgOpterCode(col73);
        }
        // 状态分类
        String col74 = source.getCOL74();
        if (StringUtils.isNotEmpty(col74)) {
            home.setStasType(col74);
        }
        // 医保机构经办人
        String col75 = source.getCOL75();
        if (StringUtils.isNotEmpty(col75)) {
            home.setHsorgOpterName(col75);
        }
        // 医保机构
        String col76 = source.getCOL76();
        if (StringUtils.isNotEmpty(col76)) {
            home.setBmiName(col76);
            home.setHsorgName(col76);
        }
        // 医保机构代码
        String col77 = source.getCOL77();
        if (StringUtils.isNotEmpty(col77)) {
            home.setHsorgCode(col77);
            home.setBmiCode(col77);
        }
        // 审核内容
        String col78 = source.getCOL78();
        if (StringUtils.isNotEmpty(col78)) {
            home.setChkCont(col78);
        }
        this.copyEntity(patient);
        patientInfoDao.insertPatientInfo(patient);
        PatientInfo updatePatient = new PatientInfo();
        updatePatient.setPatientId(String.valueOf(patient.getPatientInfoId()));
        updatePatient.setPatientInfoId(patient.getPatientInfoId());
        patientInfoDao.updatePatientInfo(updatePatient);
        home.setMedicalRecordId(admissionNo);
        home.setPatientId(String.valueOf(patient.getPatientInfoId()));
        this.copyEntity(home);
        home.setStatusCd(1000);
        medicalHomePageDao.insertMedicalHomePage(home);
        queryMedicalService.addQueryMedical(home);

        for (ListFee fee : fees) {
            this.copyEntity(fee);
            listFeeDao.insertListFee(fee);
        }
        for (HomepageDiagnosisExtend extend : diagExts) {
            this.copyEntity(extend);
            homepageDiagnosisExtendDao.insertHomepageDiagnosisExtend(extend);
        }
        babyInfo.setMedicalHomePageId(home.getMedicalHomePageId());
        babyInfo.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(babyInfo);
        babyInfoDao.insertMdedrecordsBabyInfo(babyInfo);

        brainInjury.setMedicalHomePageId(home.getMedicalHomePageId());
        brainInjury.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(brainInjury);
        brainInjuryDao.insertMdedrecordsBrainInjury(brainInjury);

        discharge.setMedicalHomePageId(home.getMedicalHomePageId());
        discharge.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(discharge);
        dischargeDao.insertMdedrecordsDischarge(discharge);

        nursingDay.setMedicalHomePageId(home.getMedicalHomePageId());
        nursingDay.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(nursingDay);
        nursingDayDao.insertMdedrecordsNursingDay(nursingDay);

        vent.setMedicalHomePageId(home.getMedicalHomePageId());
        vent.setMdedrecordsInfoId(Long.valueOf(home.getMedicalRecordId()));
        this.copyEntity(vent);
        ventDao.insertMdedrecordsVent(vent);

        return home;
    }

    //通过code查询对应的名称 Attr用
    private String getConfigAttrValue(Long attrId, String attrValue) {
        String attrValueName = "";
        AttrValue qryAttr = new AttrValue();
        qryAttr.setAttrId(attrId);
        qryAttr.setAttrValue(attrValue);
        qryAttr.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<AttrValue> attrValues = attrValueDao.selectAttrValueList(qryAttr);
        if (!ListUtil.isListEmpty(attrValues)) {
            attrValueName = attrValues.get(0).getAttrValueName();
        }
        return attrValueName;
    }

    private String getDiagNameByCode(String diagCode) {
        String diagName = "";
        if (StringUtils.isEmpty(diagCode)) {
            return diagName;
        }
        MedIaaaDxDict qryDxDict = new MedIaaaDxDict();
        qryDxDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        qryDxDict.setDiagCode(diagCode);
        List<MedIaaaDxDict> medDxDicts = medDxDictDao.selectMedIaaaDxDictList(qryDxDict);
        if (!ListUtil.isListEmpty(medDxDicts)) {
            diagName = medDxDicts.get(0).getDiagName();
        }
        return diagName;
    }

    private String getDeptNameByCode(String deptCode) {
        String deptName = "";
        if (StringUtils.isEmpty(deptCode)) {
            return deptName;
        }
        SysDept sysDeptQuery = new SysDept();
        deptCode = "A" + deptCode;
        sysDeptQuery.setDeptCode(deptCode);
        List<SysDept> sysDepts = sysDeptService.selectDeptList(sysDeptQuery);
        if (!ListUtil.isListEmpty(sysDepts)) {
            deptName = sysDepts.get(0).getDeptName();
        } else {
            //todo 暂时关闭
            throw new RuntimeException("未识别科室代码【" + deptCode + "】");
        }
        return deptName;
    }

    private String getDeptCodeByName(String deptName) {
        String deptCode = "";
        if (StringUtils.isEmpty(deptName)) {
            return deptCode;
        }
        SysDept sysDeptQuery = new SysDept();
        sysDeptQuery.setDeptName(deptName);
        List<SysDept> sysDepts = sysDeptService.selectDeptList(sysDeptQuery);
        if (!ListUtil.isListEmpty(sysDepts)) {
            deptCode = sysDepts.get(0).getDeptCode();
        } else {
            //todo 暂时关闭
            throw new RuntimeException("未识别科室名称【" + deptName + "】");
        }
        return deptCode;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public int addTransKCDataSingle(Long id) {
        Kc21 kc21 = kc21Dao.selectKc21ByKc21Id(id);
        String akc190 = kc21.getAkc190();
        String aab301 = kc21.getAab301();
        String aac001 = kc21.getAac001();
        String aaz217 = kc21.getAaz217();

        MedicalHomePage homePage = new MedicalHomePage();
        PatientInfo patient = new PatientInfo();
        homePage.setAdmissionNo(aaz217);
        homePage.setMedicalRecordId(kc21.getAkc190());
        homePage.setHospitalizedNo(kc21.getAkc190());
        homePage.setHospitalId(kc21.getAkb020());
        homePage.setHospitalName(kc21.getAkb021());
        homePage.setHospitalLevel(kc21.getAka101());
        homePage.setAreaId(aab301);
        homePage.setPatientId(aac001);
        patient.setHealthCardNo(aac001);
        String aac002 = kc21.getAac002();
        patient.setCertificateType("1");
        patient.setCertificateNo(aac002);
        homePage.setPatientIdno(aac002);
        String aac003 = kc21.getAac003();
        homePage.setPatientName(aac003);
        patient.setName(aac003);
        String aac004 = kc21.getAac004();
        homePage.setPatientGender(aac004);
        patient.setGender(aac004);
        // 出生日期
        String aac006 = kc21.getAac006();
        Date birthdayDate = DateUtils.dateTime(DateUtils.YYYYMMDD, aac006);
        homePage.setPatientBirthday(birthdayDate);
        patient.setDateOfBirth(birthdayDate);
        // 险种类型
        homePage.setBenefitTypeId(kc21.getAae140());
        // 入院日期
        Date aae030 = kc21.getAae030();
        homePage.setAdmissionDate(aae030);
        // 出院日期
        Date aae031 = kc21.getAae031();
        homePage.setDischargeDate(aae031);
        // 就诊方式
        MedrecordInhospInfo medrecordInhospInfo = new MedrecordInhospInfo();
        medrecordInhospInfo.setAdmissionNo(aaz217);
        medrecordInhospInfo.setPatientId(aac001);

        String aka078 = kc21.getAka078();
        medrecordInhospInfo.setInHospChannel(aka078);
        homePage.setClaimTypeId(aka078);

        String visSn = kc21.getVisSn();
        medrecordInhospInfo.setVisitSn(visSn);

        // 结算时间
        Date akc194 = kc21.getAkc194();
        homePage.setBillDate(akc194);

        // 待遇类型
        String bka006 = kc21.getBka006();
        homePage.setIptMedType(bka006);
        // 就诊类别
        String jzlb = kc21.getJzlb();
        homePage.setTrtType(jzlb);

        // 批次号 id 暂不存储

        //
        Date sbmtTmstmp = kc21.getSbmtTmstmp();
        homePage.setIsUploadDate(sbmtTmstmp);
        Date yyscsj = kc21.getYyscsj();
        homePage.setCreateDate(yyscsj);

        List<HomepageDiagnosisExtend> diagExts = new ArrayList<>();
        // 出院主要疾病诊断名称
        String akc185 = kc21.getAkc185();
        String akc196 = kc21.getAkc196();
        if (StringUtils.isNotEmpty(akc185)) {
            homePage.setDischargeDiseaseId(akc196);
            homePage.setDischargeDiseaseName(akc185);
            HomepageDiagnosisExtend diagExt = new HomepageDiagnosisExtend();
            diagExt.setAdmissionNo(aaz217);
            diagExt.setDiagField(BusiConstants.DIAG_FIELD_2000);
            diagExt.setDiagnosisCode(akc196);
            diagExt.setDiagnosisName(akc185);
            diagExt.setDiagnosisSort(1L);
            diagExt.setMaindiagFlag("1");
            diagExts.add(diagExt);
        }

        // 出院次要疾病诊断名称1
        String akc186 = kc21.getAkc186();
        String akc188 = kc21.getAkc188();
        if (StringUtils.isNotEmpty(akc186)) {
            HomepageDiagnosisExtend diagExtNd = new HomepageDiagnosisExtend();
            diagExtNd.setAdmissionNo(aaz217);
            diagExtNd.setDiagField(BusiConstants.DIAG_FIELD_2000);
            diagExtNd.setDiagnosisCode(akc188);
            diagExtNd.setDiagnosisName(akc186);
            diagExtNd.setDiagnosisSort(2L);
            diagExtNd.setMaindiagFlag("0");
            diagExts.add(diagExtNd);
        }

        // 出院次要疾病诊断名称2
        String akc187 = kc21.getAkc187();
        String akc189 = kc21.getAkc189();
        if (StringUtils.isNotEmpty(akc186)) {
            HomepageDiagnosisExtend diagExtRd = new HomepageDiagnosisExtend();
            diagExtRd.setAdmissionNo(aaz217);
            diagExtRd.setDiagField(BusiConstants.DIAG_FIELD_2000);
            diagExtRd.setDiagnosisCode(akc189);
            diagExtRd.setDiagnosisName(akc187);
            diagExtRd.setDiagnosisSort(3L);
            diagExtRd.setMaindiagFlag("0");
            diagExts.add(diagExtRd);
        }

        Map<Integer, ListFee> kc22ListFeeMap = new HashMap<>();
        Map<Integer, List<ListFeeAttr>> kc22ListFeeAttrsMap = new HashMap<>();

        // 费用明细
        Kc22 qryKc22 = new Kc22();
        String kc22Akc190 = akc190;
        if (akc190.startsWith("000")) {
            kc22Akc190 = akc190.substring(3, akc190.length());
        }
        qryKc22.setAkc190(kc22Akc190);
        qryKc22.setAaz217(aaz217);
        List<Kc22> kc22s = kc22Dao.selectKc22List(qryKc22);
        if (kc22s != null && kc22s.size() > 0) {
            int listFeeCount = 1;
            for (Kc22 kc22 : kc22s) {
                listFeeCount++;
                ListFee listFee = new ListFee();
                List<ListFeeAttr> listFeeAttrs = new ArrayList<>();
                kc22ListFeeMap.put(listFeeCount, listFee);
                kc22ListFeeAttrsMap.put(listFeeCount, listFeeAttrs);
                String ake001 = kc22.getAke001();
                if (StringUtils.isNotEmpty(ake001)) {
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    // 社保三大目录统一编码  AttrId = 20230618001
                    listFeeAttr.setAttrId(20230618001L);
                    listFeeAttr.setAttrValue(ake001);
                    listFeeAttrs.add(listFeeAttr);
                }
                String ake002 = kc22.getAke002();
                if (StringUtils.isNotEmpty(ake002)) {
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    // 社保三大目录名称  AttrId = 20230618002
                    listFeeAttr.setAttrId(20230618002L);
                    listFeeAttr.setAttrValue(ake002);
                    listFeeAttrs.add(listFeeAttr);
                }
                String ake003 = kc22.getAke003();
                if (StringUtils.isNotEmpty(ake003)) {
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    // 三大目录类别  AttrId = 20230618003
                    String ptType = BusiConstants.KC22_LISTFEE_PYTYPE_REL.get(ake003);
                    listFeeAttr.setAttrId(20230618003L);
                    listFeeAttr.setAttrValue(ptType);
                    listFeeAttr.setAttrDesc(ake003);
                    listFeeAttrs.add(listFeeAttr);
                    listFee.setPTYPE(ptType);
                }
                String ake005 = kc22.getAke005();
                if (StringUtils.isNotEmpty(ake005)) {
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    // 医疗机构三大目录编码  AttrId = 20230618005
                    listFeeAttr.setAttrId(20230618005L);
                    listFeeAttr.setAttrValue(ake005);
                    listFeeAttrs.add(listFeeAttr);
                }
                String ake006 = kc22.getAke006();
                if (StringUtils.isNotEmpty(ake006)) {
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    // 医疗机构三大目录名称  AttrId = 20230618006
                    listFeeAttr.setAttrId(20230618006L);
                    listFeeAttr.setAttrValue(ake006);
                    listFeeAttrs.add(listFeeAttr);
                }
                String aka063 = kc22.getAka063();
                if (StringUtils.isNotEmpty(aka063)) {
                    // 医疗发票项目类别 AttrId = 20230618063
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    if (aka063.length() == 1) {
                        aka063 = "00" + aka063;
                    } else if (aka063.length() == 2) {
                        aka063 = "0" + aka063;
                    } else {
                        aka063 = aka063;
                    }
                    String feeType = BusiConstants.KC22_LISTFEE_FEETYPE_REL.get(aka063);
                    listFeeAttr.setAttrId(20230618063L);
                    listFeeAttr.setAttrValue(feeType);
                    listFeeAttr.setAttrDesc(aka063);
                    listFeeAttrs.add(listFeeAttr);
                    listFee.setFEETYPE(feeType);

                    String feeTypeName = BusiConstants.FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.get(feeType);
                    listFee.setItemId(feeType);
                    listFee.setItemTypeId(feeType);
                    listFee.setItemName(feeTypeName);
                    listFee.setItemTypeName(feeTypeName);
                }
                String ake007 = kc22.getAke007();
                if (StringUtils.isNotEmpty(ake007)) {
                    // 费用发生日期 AttrId = 20230618007
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    try {
                        Date date = DateUtils.parseDate(ake007, DateUtils.YYYYMMDD);
                        listFeeAttr.setAttrId(20230618007L);
                        listFeeAttr.setAttrValue(ake007);
                        listFeeAttr.setAttrDesc(ake007);
                        listFeeAttrs.add(listFeeAttr);

                        listFee.setItemDate(date);
                    } catch (ParseException e) {
                        e.printStackTrace();
                    } finally {

                    }

                }

                String aka052 = kc22.getAka052();
                if (StringUtils.isNotEmpty(aka052)) {
                    // 计价单位  AttrId = 20230618052
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(20230618052L);
                    listFeeAttr.setAttrValue(aka052);
                    listFeeAttrs.add(listFeeAttr);
                }
                Long akc225 = kc22.getAkc225();
                if (StringUtils.isNotEmpty(String.valueOf(akc225))) {
                    // 单价  AttrId = 20230618225
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(20230618225L);
                    listFeeAttr.setAttrValue(akc225.toString());
                    listFeeAttr.setAttrDesc(akc225.toString());
                    listFeeAttrs.add(listFeeAttr);
                    listFee.setPRICE(new BigDecimal(akc225));
                }
                Long akc226 = kc22.getAkc226();
                if (StringUtils.isNotEmpty(String.valueOf(akc226))) {
                    // 数量  AttrId = 20230618226
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(20230618226L);
                    listFeeAttr.setAttrValue(akc226.toString());
                    listFeeAttr.setAttrDesc(akc226.toString());
                    listFeeAttrs.add(listFeeAttr);
                    listFee.setNUMBERS(akc226.intValue());
                }
                String aka067 = kc22.getAka067();
                if (StringUtils.isNotEmpty(aka067)) {
                    // 药品剂量单位  AttrId = 20230618067
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(20230618067L);
                    listFeeAttr.setAttrValue(aka067.toString());
                    listFeeAttr.setAttrDesc(aka067.toString());
                    listFeeAttrs.add(listFeeAttr);
                }
                String aka070 = kc22.getAka070();
                if (StringUtils.isNotEmpty(aka070)) {
                    // 剂型  AttrId = 20230618070
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(20230618070L);
                    listFeeAttr.setAttrValue(aka070);
                    listFeeAttrs.add(listFeeAttr);
                }
                String aka074 = kc22.getAka074();
                if (StringUtils.isNotEmpty(aka074)) {
                    // 规格  AttrId = 20230618074
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(20230618074L);
                    listFeeAttr.setAttrValue(aka074);
                    listFeeAttrs.add(listFeeAttr);
                }
                Long aae019 = kc22.getAae019();
                if (StringUtils.isNotEmpty(String.valueOf(akc226))) {
                    // 金额  AttrId = 202306180008
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(202306180008L);
                    listFeeAttr.setAttrValue(aae019.toString());
                    listFeeAttrs.add(listFeeAttr);
                    listFee.setCosts(new BigDecimal(aae019));
                }
                Long akc268 = kc22.getAkc268();
                if (StringUtils.isNotEmpty(String.valueOf(akc268))) {
                    // 超限价自付金额  AttrId = 202306180268
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(202306180268L);
                    listFeeAttr.setAttrValue(akc268.toString());
                    listFeeAttrs.add(listFeeAttr);
                }
                Long akc228 = kc22.getAkc228();
                if (StringUtils.isNotEmpty(String.valueOf(akc228))) {
                    // 超限价自付金额  AttrId = 202306180228
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(202306180228L);
                    listFeeAttr.setAttrValue(akc228.toString());
                    listFeeAttrs.add(listFeeAttr);
                }
                Date akc1941 = kc22.getAkc194();
                if (StringUtils.isNotNull(akc1941)) {
                    listFee.setBILLDATE(akc1941);
                }
                String aka065 = kc22.getAka065();
                if (StringUtils.isNotEmpty(aka065)) {
                    // 医保费用分类  AttrId = 202306180065
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(202306180065L);
                    listFeeAttr.setAttrValue(aka065);
                    listFeeAttrs.add(listFeeAttr);
                }
                String zzys = kc22.getZzys();
                if (StringUtils.isNotEmpty(zzys)) {
                    listFee.setPhysicianName(zzys);
                }
                String rykb = kc22.getRykb();
                if (StringUtils.isNotEmpty(rykb)) {
                    listFee.setDeptName(rykb);
                }
                String cykb = kc22.getCykb();
                if (StringUtils.isNotEmpty(cykb)) {
                    // 出院科别  AttrId = 20230618009
                    ListFeeAttr listFeeAttr = new ListFeeAttr();
                    listFeeAttr.setAttrId(20230618009L);
                    listFeeAttr.setAttrValue(cykb);
                    listFeeAttrs.add(listFeeAttr);
                }
                Date yyscsj1 = kc22.getYyscsj();
                if (StringUtils.isNotNull(yyscsj1)) {
                    listFee.setCreateDate(yyscsj1);
                }
            }
        }
        Kc24 qryKc24 = new Kc24();
        qryKc24.setAkc190(akc190);
        qryKc24.setAaz217(aaz217);
        List<Kc24> kc24s = kc24Dao.selectKc24List(qryKc24);
        List<ListFee> kc24ListFees = new ArrayList<>();
        List<MedicalHomePageAttr> homePageAttrs = new ArrayList<>();
        if (kc24s != null && kc24s.size() > 0) {
            for (Kc24 kc24 : kc24s) {
                String aka105 = kc24.getAka105();
                if (StringUtils.isNotEmpty(aka105)) {
                    // 主要费用结算方式  AttrId = 20230619105
                    Long attrId = 20230619105L;
                    String settCode = BusiConstants.KC24_HOME_PAGE_SETTCODE_REL.get(aka105);
                    MedicalHomePageAttr homePageAttr = new MedicalHomePageAttr();
                    homePageAttr.setAttrId(attrId);
                    homePageAttr.setAttrValue(settCode);
                    homePageAttr.setAttrDesc(aka105);
                    homePageAttrs.add(homePageAttr);
                    // TODO 结算方式 是否可以存到  MedicalHomePage 主表中

                }
                Long akc264 = kc24.getAkc264();
                if (StringUtils.isNotNull(akc264)) {
                    // 本次就诊总费用
                    homePage.setTotalAmount(new BigDecimal(akc264));
                    ListFee listFee1 = new ListFee();
                    String feeTypeItemIdFj01 = BusiConstants.FEE_TYPE_ITEM_ID_FJ01;
                    String itemTypeName = BusiConstants.FEE_PLAN_SETTL_REL.get(feeTypeItemIdFj01);
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_69);
                    listFee1.setFEETYPE(BusiConstants.LIST_FEE_FEETYPE_69);
                    listFee1.setCosts(new BigDecimal(akc264));
                    listFee1.setItemId(feeTypeItemIdFj01);
                    listFee1.setItemName(itemTypeName);
                    listFee1.setItemTypeId(feeTypeItemIdFj01);
                    listFee1.setItemTypeName(itemTypeName);
                    kc24ListFees.add(listFee1);
                }
                Long ake089 = kc24.getAke089();
                if (StringUtils.isNotNull(ake089)) {
                    // 按病种结算的费用 AttrId = 20230619089
                    Long attrId = 20230619089L;
                    MedicalHomePageAttr homePageAttr = new MedicalHomePageAttr();
                    homePageAttr.setAttrId(attrId);
                    homePageAttr.setAttrValue(ake089.toString());
                    homePageAttr.setAttrDesc(aka105);
                    homePageAttrs.add(homePageAttr);
                }
                Long ake039 = kc24.getAke039();
                if (StringUtils.isNotNull(ake039)) {
                    // 基本医疗保险统筹基金支付金额
                    ListFee listFee1 = new ListFee();
                    String feetype74 = BusiConstants.LIST_FEE_FEETYPE_74;
                    String feetypeName74 = BusiConstants.LIST_FEE_FEETYPE_NAME_74;
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_99);
                    listFee1.setFEETYPE(feetype74);
                    listFee1.setCosts(new BigDecimal(ake039));
                    listFee1.setItemId(feetype74);
                    listFee1.setItemName(feetypeName74);
                    listFee1.setItemTypeId(feetype74);
                    listFee1.setItemTypeName(feetypeName74);
                    kc24ListFees.add(listFee1);
                }
                Long akc254 = kc24.getAkc254();
                if (StringUtils.isNotNull(akc254)) {
                    // 实际个人自付金额  暂时存在 个人自费
                    ListFee listFee1 = new ListFee();
                    String feetype99 = BusiConstants.LIST_FEE_FEETYPE_99;
                    String feetypeName99 = BusiConstants.LIST_FEE_FEETYPE_NAME_99;
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_99);
                    listFee1.setFEETYPE(feetype99);
                    listFee1.setCosts(new BigDecimal(akc254));
                    listFee1.setItemId(feetype99);
                    listFee1.setItemName(feetypeName99);
                    listFee1.setItemTypeId(feetype99);
                    listFee1.setItemTypeName(feetypeName99);
                    kc24ListFees.add(listFee1);
                }
                Long ake029 = kc24.getAke029();
                if (StringUtils.isNotNull(ake029)) {
                    // 大额医疗费用补助基金支付金额
                    ListFee listFee1 = new ListFee();
                    String feetype76 = BusiConstants.LIST_FEE_FEETYPE_76;
                    String feetypeName76 = BusiConstants.LIST_FEE_FEETYPE_NAME_76;
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_99);
                    listFee1.setFEETYPE(feetype76);
                    listFee1.setCosts(new BigDecimal(ake029));
                    listFee1.setItemId(feetype76);
                    listFee1.setItemName(feetypeName76);
                    listFee1.setItemTypeId(feetype76);
                    listFee1.setItemTypeName(feetypeName76);
                    kc24ListFees.add(listFee1);
                }

                Long ake035 = kc24.getAke035();
                if (StringUtils.isNotNull(ake035)) {
                    // 公务员医疗补助基金支付金额
                    ListFee listFee1 = new ListFee();
                    String feetype77 = BusiConstants.LIST_FEE_FEETYPE_77;
                    String feetypeName77 = BusiConstants.LIST_FEE_FEETYPE_NAME_77;
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_99);
                    listFee1.setFEETYPE(feetype77);
                    listFee1.setCosts(new BigDecimal(ake035));
                    listFee1.setItemId(feetype77);
                    listFee1.setItemName(feetypeName77);
                    listFee1.setItemTypeId(feetype77);
                    listFee1.setItemTypeName(feetypeName77);
                    kc24ListFees.add(listFee1);
                }
                Long ake026 = kc24.getAke026();
                if (StringUtils.isNotNull(ake026)) {
                    // 企业补充医疗保险基金支付金额
                    ListFee listFee1 = new ListFee();
                    String feetype75 = BusiConstants.LIST_FEE_FEETYPE_75;
                    String feetypeName75 = BusiConstants.LIST_FEE_FEETYPE_NAME_75;
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_99);
                    listFee1.setFEETYPE(feetype75);
                    listFee1.setCosts(new BigDecimal(ake026));
                    listFee1.setItemId(feetype75);
                    listFee1.setItemName(feetypeName75);
                    listFee1.setItemTypeId(feetype75);
                    listFee1.setItemTypeName(feetypeName75);
                    kc24ListFees.add(listFee1);
                }
                Long ake072 = kc24.getAke072();
                if (StringUtils.isNotNull(ake072)) {
                    // 其他补助基金支出
                    ListFee listFee1 = new ListFee();
                    String feetype73 = BusiConstants.LIST_FEE_FEETYPE_73;
                    String feetypeName73 = BusiConstants.LIST_FEE_FEETYPE_NAME_73;
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_99);
                    listFee1.setFEETYPE(feetype73);
                    listFee1.setCosts(new BigDecimal(ake072));
                    listFee1.setItemId(feetype73);
                    listFee1.setItemName(feetypeName73);
                    listFee1.setItemTypeId(feetype73);
                    listFee1.setItemTypeName(feetypeName73);
                    kc24ListFees.add(listFee1);
                }
                Long akc253 = kc24.getAkc253();
                if (StringUtils.isNotNull(akc253)) {
                    // 就诊政策范围外个人自费金额
                    ListFee listFee1 = new ListFee();
                    String feetype72 = BusiConstants.LIST_FEE_FEETYPE_72;
                    String feetypeName72 = BusiConstants.LIST_FEE_FEETYPE_NAME_72;
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_99);
                    listFee1.setFEETYPE(feetype72);
                    listFee1.setCosts(new BigDecimal(akc253));
                    listFee1.setItemId(feetype72);
                    listFee1.setItemName(feetypeName72);
                    listFee1.setItemTypeId(feetype72);
                    listFee1.setItemTypeName(feetypeName72);
                    kc24ListFees.add(listFee1);
                }
                Long bkn633 = kc24.getBkn633();
                if (StringUtils.isNotNull(bkn633)) {
                    // 就诊政策范围内个人自付金额
                    ListFee listFee1 = new ListFee();
                    String feetype71 = BusiConstants.LIST_FEE_FEETYPE_71;
                    String feetypeName71 = BusiConstants.LIST_FEE_FEETYPE_NAME_71;
                    listFee1.setPTYPE(BusiConstants.LIST_FEE_FEETYPE_99);
                    listFee1.setFEETYPE(feetype71);
                    listFee1.setCosts(new BigDecimal(bkn633));
                    listFee1.setItemId(feetype71);
                    listFee1.setItemName(feetypeName71);
                    listFee1.setItemTypeId(feetype71);
                    listFee1.setItemTypeName(feetypeName71);
                    kc24ListFees.add(listFee1);
                }

                String cykbdm = kc24.getCykbdm();
                String cykbmc = kc24.getCykbmc();
                if (StringUtils.isNotEmpty(cykbdm)) {
                    homePage.setDeptName(cykbmc);
                    homePage.setDeptCode(cykbdm);
                }
                String rykbdm = kc24.getRykbdm();
                String rykbmc = kc24.getRykbmc();
                if (StringUtils.isNotEmpty(rykbdm)) {
                    homePage.setImdeptName(rykbmc);
                    homePage.setImdeptCode(rykbdm);
                }
                // 结算时间
                Date kc24Akc194 = kc24.getAkc194();
                if (StringUtils.isNotNull(kc24Akc194)) {
                    homePage.setBillDate(kc24Akc194);
                }
                // 上传时间
                Date sbmtTmstmp1 = kc24.getSbmtTmstmp();
                if (StringUtils.isNotNull(sbmtTmstmp1)) {
                    homePage.setIsUploadDate(sbmtTmstmp1);
                }
                Date yyscsj1 = kc24.getYyscsj();
                if (StringUtils.isNotNull(yyscsj1)) {
                    homePage.setCreateDate(yyscsj1);
                }
                // 实际住院天数
                Long sjzyts = kc24.getSjzyts();
                if (StringUtils.isNotNull(sjzyts)) {
                    homePage.setHospitalTime(sjzyts.intValue());
                }
                // 险种类型
                String aae140 = kc24.getAae140();
                if (StringUtils.isNotNull(aae140)) {
                    homePage.setBenefitTypeId(aae140);
                    String benefitTypeName = BusiConstants.KC24_INSURANCE_CODE_NAME_REL.get(aae140);
                    homePage.setBenefitTypeName(benefitTypeName);
                }
            }
        }
        Date now = new Date();
        patient.setCreateTime(now);
        patient.setUpdateTime(now);
        patient.setStatusDate(now);
        patient.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        patient.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
        patient.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
        int infoCnt = patientInfoDao.insertPatientInfo(patient);
        patient.setPatientId(String.valueOf(patient.getPatientInfoId()));
        patientInfoDao.updatePatientInfo(patient);
        // 插入首页和清单主表
        homePage.setUpdateDate(now);
        homePage.setStatusDate(now);
        homePage.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        homePage.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
        homePage.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
        homePage.setPatientId(patient.getPatientId());
        int i = medicalHomePageDao.insertMedicalHomePage(homePage);
        queryMedicalService.addQueryMedical(homePage);

        //入院方式
        medrecordInhospInfo.setAdmissionNo(homePage.getAdmissionNo());
        medrecordInhospInfo.setMedicalHomePageId(homePage.getMedicalHomePageId());
        medrecordInhospInfo.setCreateDate(now);
        medrecordInhospInfo.setUpdateDate(now);
        medrecordInhospInfo.setStatusDate(now);
        medrecordInhospInfo.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        medrecordInhospInfo.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
        medrecordInhospInfo.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
        medrecordInhospInfoDao.insertMedrecordInhospInfo(medrecordInhospInfo);

        // 处理诊断
        if (diagExts != null && diagExts.size() > 0) {
            for (HomepageDiagnosisExtend diagExte : diagExts) {
                diagExte.setAdmissionNo(homePage.getAdmissionNo());
                diagExte.setCreateDate(now);
                diagExte.setUpdateDate(now);
                diagExte.setStatusDate(now);
                diagExte.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
                diagExte.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
                diagExte.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
                homepageDiagnosisExtendDao.insertHomepageDiagnosisExtend(diagExte);
            }
        }

        // 循环处理kc24的费用信息
        for (MedicalHomePageAttr homePageAttr : homePageAttrs) {
            homePageAttr.setAdmissionNo(homePage.getAdmissionNo());
            homePageAttr.setMedicalHomePageId(homePage.getMedicalHomePageId());
            homePageAttr.setCreateDate(now);
            homePageAttr.setUpdateDate(now);
            homePageAttr.setStatusDate(now);
            homePageAttr.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            homePageAttr.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            homePageAttr.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
            medicalHomePageAttrDao.insertMedicalHomePageAttr(homePageAttr);
        }

        for (ListFee fee : kc24ListFees) {
            fee.setAdmissionNo(homePage.getAdmissionNo());
            fee.setUpdateDate(now);
            fee.setStatusDate(now);
            fee.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            fee.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            fee.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
            listFeeDao.insertListFee(fee);
        }

        // 循环处理kc22表的数据 费用数据
        Set<Map.Entry<Integer, ListFee>> entries = kc22ListFeeMap.entrySet();
        Map<Long, Map<String, AttrValue>> attrValMap = new HashMap<>();
        for (Map.Entry<Integer, ListFee> entry : entries) {
            Integer key = entry.getKey();
            ListFee fee = entry.getValue();
            fee.setAdmissionNo(homePage.getAdmissionNo());
            fee.setUpdateDate(now);
            fee.setStatusDate(now);
            fee.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            fee.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            fee.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
            listFeeDao.insertListFee(fee);

            List<ListFeeAttr> listFeeAttrs = kc22ListFeeAttrsMap.get(key);
            if (listFeeAttrs != null && listFeeAttrs.size() > 0) {
                for (ListFeeAttr feeAttr : listFeeAttrs) {
                    feeAttr.setListFeeId(fee.getListFeeId());
                    feeAttr.setAdmissionNo(homePage.getAdmissionNo());
                    feeAttr.setUpdateDate(now);
                    feeAttr.setStatusDate(now);
                    feeAttr.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
                    feeAttr.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
                    feeAttr.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
                    Long attrId = feeAttr.getAttrId();
                    String attrValue = feeAttr.getAttrValue();
                    AttrValue attrValue1 = null;
                    Map<String, AttrValue> attrValueMap = attrValMap.get(attrId);
                    if (attrValueMap != null) {
                        attrValue1 = attrValueMap.get(attrValue);
                    } else {
                        attrValueMap = new HashMap<>();
                        attrValMap.put(attrId, attrValueMap);
                    }
                    if (attrValue1 == null) {
                        AttrValue qryAttrVal = new AttrValue();
                        qryAttrVal.setAttrId(attrId);
                        List<AttrValue> attrValues = attrValueDao.selectAttrValueList(qryAttrVal);
                        if (attrValues != null && attrValues.size() > 0) {
                            for (AttrValue initVal : attrValues) {
                                attrValueMap.put(initVal.getAttrValue(), initVal);
                                if (StringUtils.isNotEmpty(attrValue) && attrValue.equalsIgnoreCase(initVal.getAttrValue())) {
                                    attrValue1 = initVal;
                                }
                            }
                        }
                    }
                    if (attrValue1 != null) {
                        feeAttr.setAttrValueId(attrValue1.getAttrValueId());
                        feeAttr.setAttrValueName(attrValue1.getAttrValueName());
                    }
                    listFeeAttrDao.insertListFeeAttr(feeAttr);
                }
            }
        }
        Integer statusCdDeal = 9000;
        kc21.setStatusCd(statusCdDeal);
        kc21Dao.updateKc21(kc21);
        return 0;
    }

    @Async("taskExecutor")
    @Override
    public void doTransKCDataService(int dealNum) {
        if (dealNum > 1000 || dealNum < 0) {
            dealNum = 10;
        }
        Kc21 kc21 = new Kc21();
        kc21.setStatusCd(1000);
        List<Kc21> kc21s = kc21Dao.selectKc21List(kc21);
        int count = 0;
        for (Kc21 k : kc21s) {
            Long id = k.getKc21Id();
            int i = this.addTransKCDataSingle(id);
            count++;
            if (count >= dealNum) {
                break;
            }
        }
    }

    @Async("taskExecutor")
    @Override
    public void doTransSettleDataService(Integer dealNum, String transTaskId, String medicalType) {
        if (dealNum > 1000 || dealNum < 0) {
            dealNum = 10;
        }
        TransDataSource queryTransData = new TransDataSource();
        queryTransData.setStatusCd(1000);
        queryTransData.setTransTaskId(Long.valueOf(transTaskId));
        List<TransDataSource> transDataSources = this.selectTransDataSourceList(queryTransData);
        int count = 0;
        if (!ListUtil.isListEmpty(transDataSources)) {
            for (TransDataSource transDataSource : transDataSources) {
                if (StringUtils.isEmpty(medicalType)) {
                    if (BusiConstants.SYSTEM_HOMEPAGE.equals(medicalType)) {
                        this.transDataToHomePageHomepageUse(transDataSource, "1000");
                    } else if (BusiConstants.SYSTEM_SETTLE.equals(medicalType)) {
                        this.transDataToHomePage(transDataSource, "1000");
                    }
                    count++;
                    if (count >= dealNum) {
                        break;
                    }
                }
            }
        }
    }

    @Override
    public void transDataToHomePageHomepageUseForTask(Long transDataSourceId, String transType) {
        TransDataSource transDataSource = transDataSourceMapper.selectTransDataSourceByTransDataSourceId(transDataSourceId);
        this.transDataToHomePageHomepageUse(transDataSource, transType);
    }
}
