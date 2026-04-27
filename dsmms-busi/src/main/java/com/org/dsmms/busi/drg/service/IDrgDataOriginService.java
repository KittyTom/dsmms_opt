package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DataOrigin;

import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2022-12-28 13:12
 * @Describe
 */
public interface IDrgDataOriginService {
    void getMdcDiagMap(DataOrigin dataOrigin);

    void getAdrgZdMap(DataOrigin dataOrigin);

    void getAdrgSsMap(DataOrigin dataOrigin);

    void getBZMap(DataOrigin dataOrigin);

    void getCMap(DataOrigin dataOrigin);

    void getMccMap(DataOrigin dataOrigin);
    void getOtherMap(DataOrigin dataOrigin);
}
