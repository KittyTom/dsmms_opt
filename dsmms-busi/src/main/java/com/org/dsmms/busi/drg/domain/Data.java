package com.org.dsmms.busi.drg.domain;

/**
 * 返回包装类
 */
public class Data {
    public int ret_code;//返回码
    public String ret_msg;//返回信息
    public String drg_group;//DRG分组编码

    public Data() {

    }


    /**
     * @param ret_code  返回码
     * @param ret_msg   返回信息
     * @param drg_group DRG分组编码
     */
    public Data(int ret_code, String ret_msg, String drg_group) {
        this.drg_group = drg_group;
        this.ret_code = ret_code;
        this.ret_msg = ret_msg;
    }

    @Override
    public String toString() {
        return "Data{" +
                "ret_code=" + ret_code +
                ", ret_msg='" + ret_msg + '\'' +
                ", drg_group='" + drg_group + '\'' +
                '}';
    }
}
