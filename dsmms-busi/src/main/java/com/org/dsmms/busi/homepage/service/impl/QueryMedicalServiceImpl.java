package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.QueryMedical;
import com.org.dsmms.busi.homepage.mapper.QueryMedicalMapper;
import com.org.dsmms.busi.homepage.service.IQueryMedicalService;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.busi.utils.DateUtils;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.system.service.ISysDeptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

/**
 * 病案首页加结算主单查询条件Service业务层处理
 *
 * @author Captain
 * @date 2023-09-05
 */
@Service
public class QueryMedicalServiceImpl implements IQueryMedicalService {
    @Autowired
    private QueryMedicalMapper queryMedicalMapper;

    @Autowired
    private ISysDeptService sysDeptService;

    /**
     * 查询病案首页加结算主单查询条件
     *
     * @param queryMedicalId 病案首页加结算主单查询条件主键
     * @return 病案首页加结算主单查询条件
     */
    @Override
    public QueryMedical selectQueryMedicalByQueryMedicalId(Long queryMedicalId) {
        return queryMedicalMapper.selectQueryMedicalByQueryMedicalId(queryMedicalId);
    }

    /**
     * 查询病案首页加结算主单查询条件列表
     *
     * @param queryMedical 病案首页加结算主单查询条件
     * @return 病案首页加结算主单查询条件
     */
    @Override
    public List<QueryMedical> selectQueryMedicalList(QueryMedical queryMedical) {
        return queryMedicalMapper.selectQueryMedicalList(queryMedical);
    }

    /**
     * 新增病案首页加结算主单查询条件
     *
     * @param queryMedical 病案首页加结算主单查询条件
     * @return 结果
     */
    @Override
    public int insertQueryMedical(QueryMedical queryMedical) {
        return queryMedicalMapper.insertQueryMedical(queryMedical);
    }

    /**
     * 修改病案首页加结算主单查询条件
     *
     * @param queryMedical 病案首页加结算主单查询条件
     * @return 结果
     */
    @Override
    public int updateQueryMedical(QueryMedical queryMedical) {
        return queryMedicalMapper.updateQueryMedical(queryMedical);
    }

    /**
     * 批量删除病案首页加结算主单查询条件
     *
     * @param queryMedicalIds 需要删除的病案首页加结算主单查询条件主键
     * @return 结果
     */
    @Override
    public int deleteQueryMedicalByQueryMedicalIds(String queryMedicalIds) {
        return queryMedicalMapper.deleteQueryMedicalByQueryMedicalIds(Convert.toStrArray(queryMedicalIds));
    }

    /**
     * 删除病案首页加结算主单查询条件信息
     *
     * @param queryMedicalId 病案首页加结算主单查询条件主键
     * @return 结果
     */
    @Override
    public int deleteQueryMedicalByQueryMedicalId(Long queryMedicalId) {
        return queryMedicalMapper.deleteQueryMedicalByQueryMedicalId(queryMedicalId);
    }

    @Override
    public QueryMedical getQueryMedical(Map<String, Object> data) {
        QueryMedical queryMedical = new QueryMedical();
        queryMedical.setMedicalHomePageId(Long.parseLong(String.valueOf(data.get("medicalHomepageId"))));
        queryMedical.setAdmissionNo(String.valueOf(data.get("admissionNo")));
        queryMedical.setMedicalRecordId(String.valueOf(data.get("medicalRecordId")));
        queryMedical.setHospitalizedNo(String.valueOf(data.get("hospitalizedNo")));
        queryMedical.setPathologyCode(String.valueOf(data.get("pathologyCode")));
        queryMedical.setImdeptId(String.valueOf(data.get("imdeptId")));
        queryMedical.setImdeptCode(String.valueOf(data.get("imdeptCode")));
        queryMedical.setDeptId(String.valueOf(data.get("deptId")));
        queryMedical.setDeptCode(String.valueOf(data.get("deptCode")));
        queryMedical.setHospitalTime(String.valueOf(data.get("hospitalTime")));
        queryMedical.setAdmissionDate((Date) data.get("admissionDate"));
        queryMedical.setDischargeDate((Date) data.get("dischargeDate"));
        queryMedical.setBillDate((Date) data.get("billDate"));
        queryMedical.setStaffCode(String.valueOf(data.get("staffCode")));
        CommonUtils.copyEntity(queryMedical);
        this.insertQueryMedical(queryMedical);
        return queryMedical;
    }

    @Override
    public Map<String, Object> getDataMap(MedicalHomePage medicalHomePage) {
        Map<String, Object> resultMap = new HashMap<>();
        Set<String> set = new HashSet<String>();
        String imdeptCode = medicalHomePage.getImdeptCode();
        String deptCode = medicalHomePage.getDeptCode();
        if (StringUtils.isNotEmpty(imdeptCode)) {
            set.add(imdeptCode);
        }
        if (StringUtils.isNotEmpty(deptCode)) {
            set.add(deptCode);
        }
        Map<String, Long> deptMap = sysDeptService.selectDeptIdByCode(set);
        resultMap.put("medicalHomepageId", medicalHomePage.getMedicalHomePageId());
        resultMap.put("admissionNo", medicalHomePage.getAdmissionNo());
        resultMap.put("medicalRecordId", medicalHomePage.getMedicalRecordId());
        resultMap.put("hospitalizedNo", medicalHomePage.getHospitalizedNo());
        resultMap.put("pathologyCode", medicalHomePage.getPathologyCode());
        resultMap.put("imdeptId", deptMap.get(imdeptCode));
        resultMap.put("imdeptCode", imdeptCode);
        resultMap.put("deptId", deptMap.get(deptCode));
        resultMap.put("deptCode", deptCode);
        resultMap.put("hospitalTime", medicalHomePage.getHospitalTime());
        resultMap.put("admissionDate", medicalHomePage.getAdmissionDate());
        resultMap.put("dischargeDate", medicalHomePage.getDischargeDate());
        resultMap.put("billDate", medicalHomePage.getBillDate());
        resultMap.put("staffCode", medicalHomePage.getCreateBy());
        return resultMap;
    }

    @Override
    public QueryMedical addQueryMedical(MedicalHomePage medicalHomePage) {
        Map<String, Object> dataMap = this.getDataMap(medicalHomePage);
        QueryMedical queryMedical = this.getQueryMedical(dataMap);
        return queryMedical;
    }

    @Override
    public void updateQueryMedicalByAdmissionNo(QueryMedical queryMedical) {
        queryMedicalMapper.updateQueryMedicalByAdmissionNo(queryMedical);
    }

}
