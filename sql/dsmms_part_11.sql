#
* @param MDC_Sheet_name     mdc sheet名字
CREATE TABLE `drg_mdc`
(
    `DRG_MDC_ID`     bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `MDC_CODE`       varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC编码',
    `MDC_NAME`       varchar(250) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'MDC名称',
    `IS_USE_DIAG`    varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC判断是否使用诊断',
    `IS_USE_OPER`    varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC判断是否使用手术',
    `IS_USE_SEX`     varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC判断是否使用性别',
    `IS_USE_AGE`     varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC判断是否使用年龄',
    `IS_USE_ONG_AGE` varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC判断是否使用使用不足一周岁年龄',
    `MDC_TYPE`       varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC类型',
    `MDC_REMAEK`     varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT 'MDC备注',
    `STATUS_CD`      varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`   varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`    datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`    datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`   varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`         varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_MDC_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='MDC表'


# ADRG表
CREATE TABLE `drg_adrg`
(
    `DRG_ADRG_ID`        bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `MDC_CODE`           varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC编码',
    `MDC_NAME`           varchar(250) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'MDC名称',
    `ADRG_CODE`          varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG编码',
    `ADRG_NAME`          varchar(250) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'ADRG名称',
    `IS_USE_DIAG`        varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG判断是否使用诊断',
    `IS_USE_OPER`        varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG判断是否使用手术',
    `IS_USE_ONG_AGE`     varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG判断是否使用使用不足一周岁年龄',
    `IS_USE_BABY_WEIGHT` varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG判断是否使用使用新生儿体重',
    `ADRG_BIG_CLASSIFY`  varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG大分类',
    `ADRG_CLASSIFY`      varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG分类',
    `ADRG_TYPE`          varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG类型',
    `ADRG_REMAEK`        varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT 'ADRG备注',
    `STATUS_CD`          varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`       varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`        datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`        datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`       varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`             varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_ADRG_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='ADRG表'


# DRG表
CREATE TABLE `drg_drg`
(
    `DRG_DRG_ID`       bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `ADRG_CODE`        varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'adrg_code',
    `DRG_CODE`         varchar(250) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'drg_code',
    `DRG_NAME`         varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'drg_name',
    `DRG_BIG_CLASSIFY` varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'DRG大分类',
    `DRG_CLASSIFY`     varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'DRG分类',
    `DRG_TYPE`         varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'DRG类型',
    `STATUS_CD`        varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`     varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`      datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`      datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`     varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`           varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_DRG_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='DRG表'


#MDC表
CREATE TABLE `drg_mdc_diag`
(
    `DRG_MDC_DIAG_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `MDC_CODE`        varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC编码',
    `MDC_CLASSIFY`    varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC分类',
    `MDC_DIAGCODE`    varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC诊断编码',
    `MDC_DIAGNAME`    varchar(150) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'MDC诊断名称',
    `STATUS_CD`       varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`    varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`     datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`     datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`    varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`          varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_MDC_DIAG_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='MDC诊断表'


# * @param ADRG_ZD_Sheet_name ADRG诊断sheet名字
CREATE TABLE `drg_adrg_diag`
(
    `DRG_ADRG_DIAG_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `MDC_CODE`         varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC编码',
    `ADRG_CLASSIFY`    varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG分类',
    `ADRG_DIAGCODE`    varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADTG诊断编码',
    `ADRG_DIAGNAME`    varchar(150) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'ADRG诊断名称',
    `STATUS_CD`        varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`     varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`      datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`      datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`     varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`           varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_ADRG_DIAG_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='ADRG诊断表'


#* @param ADRG_SS_Sheet_name ADRG手术sheet名字
CREATE TABLE `drg_adrg_oper`
(
    `DRG_ADRG_OPER_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `MDC_CODE`         varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC编码',
    `ADRG_CLASSIFY`    varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG分类',
    `ADRG_OPERCODE`    varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术及操作编码',
    `ADRG_OPERNAME`    varchar(150) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '手术及操作名称',
    `STATUS_CD`        varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`     varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`      datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`      datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`     varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`           varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_ADRG_OPER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='ADRG手术表'


#* @param DRG_GZ_Sheet_name  DRG规则sheet名字
CREATE TABLE `drg_group_rule`
(
    `DRG_GROUP_RULE_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `MDC_CODE`          varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MDC编码',
    `ADRG_CODE`         varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'ADRG编码',
    `DRG_CODE`          varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'DRG编码',
    `MDC_RULE`          varchar(150) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'MDC规则',
    `ADRG_RULE`         varchar(150) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'ADRG规则',
    `DRG_RULE`          varchar(150) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT 'DRG规则',
    `OP_FLAG`           varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'op',
    `MCC_FLAG`          varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'mcc',
    `CC_FLAG`           varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'cc',
    `STATUS_CD`         varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`      varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`       datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`       datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`      varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`            varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_GROUP_RULE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='DRG分组规则'


#* @param CC_Sheet_name      cc判断sheet名字
CREATE TABLE `drg_cc`
(
    `DRG_CC_ID`           bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `CC_OPER_CODE`        varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '诊断编码',
    `CC_OPER_NAME`        varchar(150) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '诊断名称',
    `CC_EXCLUDE_TABLE_ID` varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '排除表编号',
    `STATUS_CD`           varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`        varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`         datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`         datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`        varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`              varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_CC_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='CC表'

 
# * @param MCC_Sheet_name     mcc判断sheet名字
CREATE TABLE `drg_mcc`
(
    `DRG_MCC_ID`           bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `MCC_OPER_CODE`        varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '诊断编码',
    `MCC_OPER_NAME`        varchar(150) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '诊断名称',
    `MCC_EXCLUDE_TABLE_ID` varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '排除表编号',
    `STATUS_CD`            varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`         varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`          datetime                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`          datetime                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`         varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`               varchar(1000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_MCC_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='MCC表'

#* @param BZSS_Sheet_name    标准手术集sheet名字


#* @param PCZZ_Sheet_name    排除诊断sheet名字
CREATE TABLE `drg_exclude`
(
    `DRG_EXCLUDE_ID`           BIGINT (16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `EXCLUDE_EXCLUDE_TABLE_ID` VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '排除表编号',
    `EXCLUDE_OPER_CODE`        VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '诊断编码',
    `EXCLUDE_OPER_NAME`        VARCHAR(150) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '诊断名称',
    `STATUS_CD`                VARCHAR(10) COLLATE UTF8MB4_BIN NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`             VARCHAR(64) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`              DATETIME                                 DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`              DATETIME                                 DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`             VARCHAR(64)                              DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`                   VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DRG_EXCLUDE_ID`)
) ENGINE = INNODB DEFAULT CHARSET = UTF8MB4 COLLATE = UTF8MB4_BIN COMMENT = '排除诊断表';
CREATE TABLE `home_page_drg_lot_info`
(
    `HOME_PAGE_DRG_LOT_INFO_ID` BIGINT (16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `SERIAL_NO`                 VARCHAR(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '序号',
    `DIAG_CODE`                 VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断编码',
    `DIAG_NAME`                 VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断名称',
    `OPER_CODE`                 VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作编码',
    `OPER_NAME`                 VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作名称',
    `CALC_WEIGHT`               VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '校正分值',
    `DIAG_TYPE`                 VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '类型',
    `DIAG_TYPE_NAME`            VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '类型名称',
    `PRIORITY_LEVEL`            VARCHAR(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '分组优先级别',
    `BASIC_FLAG`                VARCHAR(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '是否基层病种',
    `CORE_FLAG`                 VARCHAR(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '是否核心病种',
    `DRG_DISE_CODE`             VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT 'DRG病种编码',
    `LEVEL_RW`                  DECIMAL(12, 4)                   DEFAULT NULL COMMENT '标准RW',
    `SETTLE_RW`                 DECIMAL(12, 4)                   DEFAULT NULL COMMENT '结算RW',
    `DRG_DISE_NAME`             VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT 'DRG病种名称',
    `SETTLE_LEVEL`              DECIMAL(12, 4)                   DEFAULT NULL COMMENT '结算标准',
    `PAY_LEVEL`                 DECIMAL(12, 4)                   DEFAULT NULL COMMENT '支付标准',
    `DIFF_RATIO`                VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '差异系数',
    `TOP_RATE_LEVEL`            DECIMAL(12, 4)                   DEFAULT NULL COMMENT '高倍率线',
    `BOTTOM_RATE_LEVEL`         DECIMAL(12, 4)                   DEFAULT NULL COMMENT '低倍率线',
    `HOSP_DAY_AV`               DECIMAL(12, 4)                   DEFAULT NULL COMMENT '平均住院日',
    `RISK_LEVEL`                VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '风险等级',
    `RISK_LEVEL_NAME`           VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '风险等级名称',
    `TOTAL_AMOUNT`              DECIMAL(12, 4)                   DEFAULT NULL COMMENT '总费用',
    `GROUP_POOL_OF_INCOME`      DECIMAL(12, 4)                   DEFAULT NULL COMMENT '入组统筹基金收入',
    `OLD_POOL_OF_INCOME`        DECIMAL(12, 4)                   DEFAULT NULL COMMENT '原统筹基金收入',
    `POOL_OF_INCOME_CHANGE`     DECIMAL(12, 4)                   DEFAULT NULL COMMENT '统筹基金收入变化',
    `DATA_VERSION`              VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据版本',
    `SETT_CODE`                 VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '结算方式编码',
    `SETT_NAME`                 VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '结算方式名称',
    `INSURANCE_TYPE_CODE`       VARCHAR(50) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '保险类型编码',
    `INSURANCE_TYPE_NAME`       VARCHAR(250) COLLATE UTF8MB4_BIN DEFAULT NULL COMMENT '保险类型名称',
    `PAY_METHOD_CODE`           VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '医疗付款方式编码',
    `PAY_METHOD_NAME`           VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '医疗付款方式名称',
    `CTLG_ID_RD`                VARCHAR(20) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '病种编码-三级目录代码ID',
    `CTLG_CODE_RD`              VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码-三级目录编码',
    `CTLG_NAME_RD`              VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码-三级目录名称',
    `CTLG_ID_RDN`               VARCHAR(20) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '病种编码-新编码方式',
    `CTLG_CODE_RDN`             VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码-新编码方式',
    `CTLG_NAME_RDN`             VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码-新编码方式',
    `MEDICAL_HOME_PAGE_ID`      DECIMAL(16, 0) NOT NULL COMMENT '病案首页的主键',
    `ADMISSION_NO`              VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '就诊流水号',
    `MEDICAL_RECORD_ID`         VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病案号',
    `HOSPITALIZED_NO`           VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '住院号',
    `HOSPITAL_ID`               VARCHAR(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '医院编号',
    `HOSPITAL_NAME`             VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '医院名称',
    `PATIENT_ID`                VARCHAR(20) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '参保人编码',
    `PATIENT_IDNO`              VARCHAR(40) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '参保人身份证号',
    `PATIENT_NAME`              VARCHAR(80) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '参保人名称',
    `PATIENT_GENDER`            VARCHAR(4) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '性别',
    `IN_BED_NO`                 VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '入院床位号',
    `OUT_BED_NO`                VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '出院床位号',
    `IMDEPT_CODE`               VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '入院科室编码',
    `IMDEPT_NAME`               VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '入院科室名称',
    `TRANSFERDEPT_CODE`         VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '转科科室编码',
    `TRANSFERDEPT_NAME`         VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '转科科室名称',
    `DEPT_CODE`                 VARCHAR(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '出院科室编码',
    `DEPT_NAME`                 VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '出院科室名称',
    `DOCTOR_GROUP_CODE`         VARCHAR(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '主诊组编码',
    `DOCTOR_GROUP_NAME`         VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '主诊组名称',
    `DOCTOR_CODE`               VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '责任医生编码（经治医生）',
    `DOCTOR_NAME`               VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '责任医生名称（经治医生）',
    `STATUS_CD`                 VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录状态',
    `UPDATE_DATE`               datetime                         DEFAULT NULL COMMENT '数据更新时间',
    `CREATE_DATE`               datetime                         DEFAULT NULL COMMENT '数据创建时间',
    `CREATE_STAFF`              DECIMAL(16, 0)                   DEFAULT NULL COMMENT '记录的创建员工',
    `UPDATE_STAFF`              DECIMAL(16, 0)                   DEFAULT NULL COMMENT '记录的修改员工',
    PRIMARY KEY (`HOME_PAGE_DRG_LOT_INFO_ID`),
    KEY                         `PK_DIAG_CODE` (`DIAG_CODE`) USING BTREE,
    KEY                         `PK_DIAG_NAME` (`DIAG_NAME`) USING BTREE,
    KEY                         `PK_OPER_CODE` (`OPER_CODE`) USING BTREE,
    KEY                         `PK_OPER_NAME` (`OPER_NAME`) USING BTREE,
    KEY                         `PK_DRG_DISE_CODE` (`DRG_DISE_CODE`) USING BTREE,
    KEY                         `PK_DRG_DISE_NAME` (`DRG_DISE_NAME`) USING BTREE,
    KEY                         `PK_MEDICAL_HOME_PAGE_ID` (`MEDICAL_HOME_PAGE_ID`) USING BTREE,
    KEY                         `PK_MEDICAL_RECORD_ID` (`MEDICAL_RECORD_ID`) USING BTREE,
    KEY                         `PK_HOSPITALIZED_NO` (`HOSPITALIZED_NO`) USING BTREE,
    KEY                         `PK_PATIENT_ID` (`PATIENT_ID`) USING BTREE,
    KEY                         `PK_ADMISSION_NO` (`ADMISSION_NO`) USING BTREE
) ENGINE = INNODB  DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '病历DRG分组结果表';

CREATE TABLE `home_page_drg_lot_his`
(
    `HOME_PAGE_DRG_LOT_HIS_ID`  BIGINT (16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `HOME_PAGE_DRG_LOT_INFO_ID` BIGINT (16) NOT NULL COMMENT '记录正表主键',
    `SERIAL_NO`                 VARCHAR(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '序号',
    `DIAG_CODE`                 VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断编码',
    `DIAG_NAME`                 VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断名称',
    `OPER_CODE`                 VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作编码',
    `OPER_NAME`                 VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作名称',
    `CALC_WEIGHT`               VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '校正分值',
    `DIAG_TYPE`                 VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '类型',
    `DIAG_TYPE_NAME`            VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '类型名称',
    `PRIORITY_LEVEL`            VARCHAR(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '分组优先级别',
    `BASIC_FLAG`                VARCHAR(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '是否基层病种',
    `CORE_FLAG`                 VARCHAR(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '是否核心病种',
    `DRG_DISE_CODE`             VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT 'DRG病种编码',
    `LEVEL_RW`                  DECIMAL(12, 4)                   DEFAULT NULL COMMENT '标准RW',
    `SETTLE_RW`                 DECIMAL(12, 4)                   DEFAULT NULL COMMENT '结算RW',
    `DRG_DISE_NAME`             VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT 'DRG病种名称',
    `SETTLE_LEVEL`              DECIMAL(12, 4)                   DEFAULT NULL COMMENT '结算标准',
    `PAY_LEVEL`                 DECIMAL(12, 4)                   DEFAULT NULL COMMENT '支付标准',
    `DIFF_RATIO`                VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '差异系数',
    `TOP_RATE_LEVEL`            DECIMAL(12, 4)                   DEFAULT NULL COMMENT '高倍率线',
    `BOTTOM_RATE_LEVEL`         DECIMAL(12, 4)                   DEFAULT NULL COMMENT '低倍率线',
    `HOSP_DAY_AV`               DECIMAL(12, 4)                   DEFAULT NULL COMMENT '平均住院日',
    `RISK_LEVEL`                VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '风险等级',
    `RISK_LEVEL_NAME`           VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '风险等级名称',
    `TOTAL_AMOUNT`              DECIMAL(12, 4)                   DEFAULT NULL COMMENT '总费用',
    `GROUP_POOL_OF_INCOME`      DECIMAL(12, 4)                   DEFAULT NULL COMMENT '入组统筹基金收入',
    `OLD_POOL_OF_INCOME`        DECIMAL(12, 4)                   DEFAULT NULL COMMENT '原统筹基金收入',
    `POOL_OF_INCOME_CHANGE`     DECIMAL(12, 4)                   DEFAULT NULL COMMENT '统筹基金收入变化',
    `DATA_VERSION`              VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据版本',
    `SETT_CODE`                 VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '结算方式编码',
    `SETT_NAME`                 VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '结算方式名称',
    `INSURANCE_TYPE_CODE`       VARCHAR(50) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '保险类型编码',
    `INSURANCE_TYPE_NAME`       VARCHAR(250) COLLATE UTF8MB4_BIN DEFAULT NULL COMMENT '保险类型名称',
    `PAY_METHOD_CODE`           VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '医疗付款方式编码',
    `PAY_METHOD_NAME`           VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '医疗付款方式名称',
    `CTLG_ID_RD`                VARCHAR(20) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '病种编码-三级目录代码ID',
    `CTLG_CODE_RD`              VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码-三级目录编码',
    `CTLG_NAME_RD`              VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码-三级目录名称',
    `CTLG_ID_RDN`               VARCHAR(20) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '病种编码-新编码方式',
    `CTLG_CODE_RDN`             VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码-新编码方式',
    `CTLG_NAME_RDN`             VARCHAR(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码-新编码方式',
    `MEDICAL_HOME_PAGE_ID`      DECIMAL(16, 0) NOT NULL COMMENT '病案首页的主键',
    `ADMISSION_NO`              VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '就诊流水号',
    `MEDICAL_RECORD_ID`         VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病案号',
    `HOSPITALIZED_NO`           VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '住院号',
    `HOSPITAL_ID`               VARCHAR(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '医院编号',
    `HOSPITAL_NAME`             VARCHAR(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '医院名称',
    `PATIENT_ID`                VARCHAR(20) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '参保人编码',
    `PATIENT_IDNO`              VARCHAR(40) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '参保人身份证号',
    `PATIENT_NAME`              VARCHAR(80) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '参保人名称',
    `PATIENT_GENDER`            VARCHAR(4) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '性别',
    `IN_BED_NO`                 VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '入院床位号',
    `OUT_BED_NO`                VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '出院床位号',
    `IMDEPT_CODE`               VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '入院科室编码',
    `IMDEPT_NAME`               VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '入院科室名称',
    `TRANSFERDEPT_CODE`         VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '转科科室编码',
    `TRANSFERDEPT_NAME`         VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '转科科室名称',
    `DEPT_CODE`                 VARCHAR(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '出院科室编码',
    `DEPT_NAME`                 VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '出院科室名称',
    `DOCTOR_GROUP_CODE`         VARCHAR(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '主诊组编码',
    `DOCTOR_GROUP_NAME`         VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '主诊组名称',
    `DOCTOR_CODE`               VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '责任医生编码（经治医生）',
    `DOCTOR_NAME`               VARCHAR(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '责任医生名称（经治医生）',
    `STATUS_CD`                 VARCHAR(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录状态',
    `UPDATE_DATE`               datetime                         DEFAULT NULL COMMENT '数据更新时间',
    `CREATE_DATE`               datetime                         DEFAULT NULL COMMENT '数据创建时间',
    `CREATE_STAFF`              DECIMAL(16, 0)                   DEFAULT NULL COMMENT '记录的创建员工',
    `UPDATE_STAFF`              DECIMAL(16, 0)                   DEFAULT NULL COMMENT '记录的修改员工',
    `DUMP_DATE`                 datetime                         DEFAULT NULL COMMENT '历史转储时间',
    `DUMP_STAFF`                VARCHAR(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '历史转储员工',
    PRIMARY KEY (`HOME_PAGE_DRG_LOT_HIS_ID`),
    KEY                         `PK_DIAG_CODE` (`DIAG_CODE`) USING BTREE,
    KEY                         `PK_DIAG_NAME` (`DIAG_NAME`) USING BTREE,
    KEY                         `PK_OPER_CODE` (`OPER_CODE`) USING BTREE,
    KEY                         `PK_OPER_NAME` (`OPER_NAME`) USING BTREE,
    KEY                         `PK_DRG_DISE_CODE` (`DRG_DISE_CODE`) USING BTREE,
    KEY                         `PK_DRG_DISE_NAME` (`DRG_DISE_NAME`) USING BTREE,
    KEY                         `PK_MEDICAL_HOME_PAGE_ID` (`MEDICAL_HOME_PAGE_ID`) USING BTREE,
    KEY                         `PK_MEDICAL_RECORD_ID` (`MEDICAL_RECORD_ID`) USING BTREE,
    KEY                         `PK_HOSPITALIZED_NO` (`HOSPITALIZED_NO`) USING BTREE,
    KEY                         `PK_PATIENT_ID` (`PATIENT_ID`) USING BTREE,
    KEY                         `PK_ADMISSION_NO` (`ADMISSION_NO`) USING BTREE
) ENGINE = INNODB DEFAULT CHARSET = utf8mb4 COLLATE = utf8mb4_bin COMMENT = '病历DRG分组结果历史表';


