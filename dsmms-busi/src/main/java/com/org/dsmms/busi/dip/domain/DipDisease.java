package com.org.dsmms.busi.dip.domain;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-11-22 22:19
 * @Describe
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DipDisease {
    private String dipDiseaseCode;
    private List<String> Operations;

    public DipDisease(List<String> operations) {
        Operations = operations;
    }
}
