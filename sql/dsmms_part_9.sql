CREATE TABLE `operation_dict`
(
    `OPERATION_DICT_ID` BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `OPERATION_CODE`    VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '手术编码',
    `OPERATION_NAME`    VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '手术名称',
    `DATA_VERSION_CODE` VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '数据版本编码',
    `DATA_VERSION_NAME` VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '数据版本名称',
    `OPER_TYPE_CODE`    VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '手术类型编码',
    `OPER_TYPE_NAME`    VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '手术类型名称',
    `YY_ID`             VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '外部标识字段',
    `STATUS_CD`         VARCHAR(10) COLLATE UTF8MB4_BIN   DEFAULT NULL COMMENT '数据状态',
    `CREATE_STAFF`      VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`       DATETIME                          DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`       DATETIME                          DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`      DECIMAL(16, 0)                    DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`            VARCHAR(1000) COLLATE UTF8MB4_BIN DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`OPERATION_DICT_ID`),
    KEY                 `PK_OPERATION_CODE` (`OPERATION_CODE`) USING BTREE
) ENGINE=INNODB DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='手术编码对照表';

CREATE TABLE `diagnosis_dict`
(
    `OPERATION_DICT_ID` BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `DIAG_CODE`         VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '诊断编码',
    `DIAG_NAME`         VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '诊断名称',
    `DATA_VERSION_CODE` VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '数据版本编码',
    `DATA_VERSION_NAME` VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '数据版本名称',
    `DIAG_TYPE_CODE`    VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '诊断类型编码',
    `DIAG_TYPE_NAME`    VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '诊断类型名称',
    `YY_ID`             VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '外部标识字段',
    `STATUS_CD`         VARCHAR(10) COLLATE UTF8MB4_BIN   DEFAULT NULL COMMENT '数据状态',
    `CREATE_STAFF`      VARCHAR(256) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`       DATETIME                          DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`       DATETIME                          DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`      DECIMAL(16, 0)                    DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`            VARCHAR(1000) COLLATE UTF8MB4_BIN DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`OPERATION_DICT_ID`),
    KEY                 `PK_DIAG_CODE` (DIAG_CODE) USING BTREE,
    KEY                 `PK_DIAG_NAME` (DIAG_NAME) USING BTREE
) ENGINE=INNODB DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='诊断编码对照表';

CREATE TABLE `diagnosis_dict_rel`
(
    `DIAGNOSIS_DICT_REL_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `DIAG_DICT_ID`          bigint(16) DEFAULT NULL COMMENT '记录外部主键',
    `DIAG_CODE`             varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '诊断编码',
    `DIAG_NAME`             varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断名称',
    `DIAG_TYPE_CODE`        varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '诊断类型编码',
    `DIAG_TYPE_NAME`        varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断类型名称',
    `DATA_CODE`             varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据版本编码',
    `DATA_NAME`             varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '数据版本名称',
    `COMP_DIAG_DICT_ID`     bigint(16) DEFAULT NULL COMMENT '记录外部主键',
    `COMP_DIAG_CODE`        varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '对照诊断编码',
    `COMP_DIAG_NAME`        varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '对照诊断名称',
    `COMP_DIAG_TYPE_CODE`   varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '对照诊断类型编码',
    `COMP_DIAG_TYPE_NAME`   varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '对照诊断类型名称',
    `COMP_DATA_CODE`        varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '对照数据版本编码',
    `COMP_DATA_NAME`        varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '对照数据版本名称',
    `YY_ID`                 varchar(128) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '外部标识字段',
    `STATUS_CD`             varchar(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据状态',
    `CREATE_STAFF`          varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录的创建员工',
    `UPDATE_STAFF`          varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录的修改员工',
    `CREATE_DATE`           datetime                         DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`           datetime                         DEFAULT NULL COMMENT '修改时间',
    `REMARK`                varchar(500) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`DIAGNOSIS_DICT_REL_ID`),
    KEY                     `PK_DIAG_CODE` (`DIAG_CODE`) USING BTREE,
    KEY                     `PK_COMP_DIAG_CODE` (`COMP_DIAG_CODE`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='诊断编码对照关系表';

CREATE TABLE `operation_dict_rel`
(
    `OPERATION_DICT_REL_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `OPER_DICT_ID`          bigint(16) DEFAULT NULL COMMENT '记录外部主键',
    `OPER_CODE`             varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '手术编码',
    `OPER_NAME`             varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '手术名称',
    `OPER_TYPE_CODE`        varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '手术类型编码',
    `OPER_TYPE_NAME`        varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '手术类型名称',
    `DATA_CODE`             varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据版本编码',
    `DATA_NAME`             varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '数据版本名称',
    `COMP_OPER_DICT_ID`     bigint(16) DEFAULT NULL COMMENT '记录外部主键',
    `COMP_OPER_CODE`        varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '对照手术编码',
    `COMP_OPER_NAME`        varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '对照手术名称',
    `COMP_OPER_TYPE_CODE`   varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '对照手术类型编码',
    `COMP_OPER_TYPE_NAME`   varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '对照手术类型名称',
    `COMP_DATA_CODE`        varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '对照数据版本编码',
    `COMP_DATA_NAME`        varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '对照数据版本名称',
    `YY_ID`                 varchar(128) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '外部标识字段',
    `STATUS_CD`             varchar(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据状态',
    `CREATE_STAFF`          varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录的创建员工',
    `UPDATE_STAFF`          varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录的修改员工',
    `CREATE_DATE`           datetime                         DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`           datetime                         DEFAULT NULL COMMENT '修改时间',
    `REMARK`                varchar(500) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`OPERATION_DICT_REL_ID`),
    KEY                     `PK_OPER_CODE` (`OPER_CODE`) USING BTREE,
    KEY                     `PK_COMP_OPER_CODE` (`COMP_OPER_CODE`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='手术编码对照关系表';

CREATE TABLE `inter_log`
(
    `INTER_LOG_ID`   bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `EXT_GROUP_NBR`  varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '外部调用流水',
    `ORG_NAME`       varchar(256) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '组织机构名称',
    `ORG_CODE`       varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '组织机构编码',
    `SYS_SOURCE`     varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '系统来源',
    `ORDER_SOURCE`   varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '系统下订单来源',
    `ACCEPT_DATE`    datetime                                 DEFAULT NULL COMMENT '调用时间',
    `PARAM_TYPE`     varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '入参类型，1000json，2000xml',
    `PARAM_CONTENT`  varchar(2048) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '入参信息',
    `RESULT_TYPE`    varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '出参类型',
    `RESULT_CONTENT` varchar(2048) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '出参信息',
    `STATUS_CD`      varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`   varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录创建的员工',
    `CREATE_DATE`    datetime                                 DEFAULT NULL COMMENT '记录创建的时间',
    PRIMARY KEY (`INTER_LOG_ID`),
    KEY              `PK_EXT_GROUP_NBR` (`EXT_GROUP_NBR`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='外部系统调用接口日志表';

CREATE TABLE `inter_log_his`
(
    `INTER_LOG_HIS_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `INTER_LOG_ID`     bigint(16) NOT NULL COMMENT '记录正表主键',
    `EXT_GROUP_NBR`    varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '外部调用流水',
    `ORG_NAME`         varchar(256) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '组织机构名称',
    `ORG_CODE`         varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '组织机构编码',
    `SYS_SOURCE`       varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '系统来源',
    `ORDER_SOURCE`     varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '系统下订单来源',
    `ACCEPT_DATE`      datetime                                 DEFAULT NULL COMMENT '调用时间',
    `PARAM_TYPE`       varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '入参类型，1000json，2000xml',
    `PARAM_CONTENT`    varchar(2048) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '入参信息',
    `RESULT_TYPE`      varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '出参类型',
    `RESULT_CONTENT`   varchar(2048) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '出参信息',
    `STATUS_CD`        varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`     varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录创建的员工',
    `CREATE_DATE`      datetime                                 DEFAULT NULL COMMENT '记录创建的时间',
    PRIMARY KEY (`INTER_LOG_HIS_ID`),
    KEY                `PK_INTER_LOG_ID` (`INTER_LOG_ID`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='外部系统调用接口日志历史表';

CREATE TABLE `inter_log_data`
(
    `INTER_LOG_ID`   bigint(16) NOT NULL COMMENT '记录主键',
    `PARAM_CONTENT`  longtext COLLATE utf8mb4_bin DEFAULT NULL COMMENT '入参信息',
    `RESULT_CONTENT` longtext COLLATE utf8mb4_bin DEFAULT NULL COMMENT '出参信息',
    PRIMARY KEY (`INTER_LOG_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='外部系统调用接口日志入参出参表';

CREATE TABLE `inter_log_data_his`
(
    `INTER_LOG_HIS_ID` bigint(16) NOT NULL COMMENT '记录主键',
    `INTER_LOG_ID`     bigint(16) NOT NULL COMMENT '记录正表主键',
    `PARAM_CONTENT`    longtext COLLATE utf8mb4_bin DEFAULT NULL COMMENT '入参信息',
    `RESULT_CONTENT`   longtext COLLATE utf8mb4_bin DEFAULT NULL COMMENT '出参信息',
    PRIMARY KEY (`INTER_LOG_HIS_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='外部系统调用接口日志入参出参历史表';