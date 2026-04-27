package com.org.dsmms.busi.homepage.vo.req;


import com.org.dsmms.busi.homepage.vo.req.PageInfo;
import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2022-11-18 15:49
 * @Describe
 */
@Data
public class HomepageCompre {
    private String imdeptCode;
    private String doctorGroupCode;
    private String hospitalTime;
    private Boolean shortAgain;
    private String diagType;
    private String userId;
    private PageInfo pageInfo;
}


