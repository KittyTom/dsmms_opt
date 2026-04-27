package com.org.dsmms.busi.attr.constant;

/**
 * @author 不知名小卒
 * @create 2022-11-17 18:17
 * @Describe
 */
public class SpecConstant {
    public enum SpecEnum {
        //性别
        GANDER("patientGender", "2022012"),
        //婚姻状况
        MARRIAGE("MARRIAGE", "2022013"),
        //职业
        OCCUPATIONCODE("occupationCode","2022014"),
        //病案质量
//        RECORDSQUALITY("B30C","2022015"),
        //麻醉方式
        ANAESTHESIATYPE("anaesthesiaType","2022016"),
        //判断代码
        //离院方式
        LEAVEHOSPITALTYPE("leaveHospitalType","2022018"),
        //科别代码

        //入院途径
        //入院病情
        //出院31天内再住院
        //手术级别代码
        //ABO血型代码
        BLOODTYPES("bloodTypeS","20220114");
        //RH血型代码

        //医疗付费方式
        //联系人关系
        //民族
        //省、自治区、直辖市
        //切口愈合等级
        //有无药物过敏

        private String name;
        private String code;

        SpecEnum() {
        }

        SpecEnum(String name, String code) {
            this.name = name;
            this.code = code;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }
        }
}
