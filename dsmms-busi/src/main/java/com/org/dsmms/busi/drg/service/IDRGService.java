package com.org.dsmms.busi.drg.service;


import com.org.dsmms.busi.drg.domain.Data;
import com.org.dsmms.busi.drg.domain.DataOrigin;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-15 13:54
 * @Describe
 */
public interface IDRGService {
    public Data getdrg(String main_diag_code,
                       List<String> other_diag_code,
                       String main_operation_code,
                       List<String> other_operation_code,
                       Enum sex,
                       int newborn_birth_weight,
                       int age_large_than_one_year,
                       int age_less_than_one_year,
                       boolean key,
                       DataOrigin dataOrigin) throws Exception;

    DataOrigin dataLoad();

    /**
     * 获取DRG分组编码，优化版本
     *
     * @return
     */
    public Data getdrgCodeNew(String mainDiagCode, List<String> otherDiagCodes, String mainOperCode, List<String> otherOperCodes, Enum sex, int newbornBirthWeight, int ageLargeThanOneYear, int ageLessThanOneYear, boolean key) throws Exception;
}
