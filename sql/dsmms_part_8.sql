CREATE TABLE `verif_rule_dict`
(
    `VERIF_RULE_DICT_ID`         BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `RULE_DICT_NBR`              VARCHAR(100)                    NOT NULL COMMENT '规则序号',
    `APPLY_METHOD`               VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '使用的方法名称',
    `PRECONDITIONS`              VARCHAR(250) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '前置条件',
    `PRECONDITIONS_NAME`         VARCHAR(250) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '前置条件说明',
    `EN_COLUMN_NAME`             VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '列英文名',
    `CN_COLUMN_NAME`             VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '列中文名',
    `TIPS_MSG`                   VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '规则提示信',
    `VERIF_RULE_TYPE`            VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '规则类型',
    `VERIF_RULE_NAME`            VARCHAR(200) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '规则类型名称',
    `RULE_CTLG`                  VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '项目类别',
    `RULE_CTLG_NAME`             VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '项目类别名称',
    `INFO_CTLG`                  VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '信息分类',
    `INFO_CTLG_NAME`             VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '信息分类名称',
    `INFO_CTLG_TOTAL_SCORE`      DECIMAL(3, 2) COMMENT '信息分类总分',
    `RULE_CTLG_TOTAL_SCORE`      DECIMAL(3, 2) COMMENT '信息分类下同项目权重总分',
    `RULE_CTLG_LAST_SCORE`       DECIMAL(3, 2) COMMENT '信息分类下同项目权重最后减到截至的分数',
    `RULE_ITEM_SCORE`            DECIMAL(3, 2) COMMENT '每项扣除的分数',
    `RULE_ITEM_TOTAL_SCORE`      DECIMAL(3, 2) COMMENT '相同项扣除的总分数，针对编码，病情等数组类型',
    `RULE_ITEM_TOTAL_LAST_SCORE` DECIMAL(3, 2) COMMENT '同类项扣除的剩余分数，针对编码，病情等数组类型',
    `SAME_ITEM`                  VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '同类项目编码',
    `MAJOR_LEVEL`                VARCHAR(10) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '严重等级',
    `SHOW_SORT`                  INT                                      DEFAULT NULL COMMENT '显示顺序',
    `MAJOR_FLAG`                 DECIMAL(2, 0)                            DEFAULT NULL COMMENT '是否重要',
    `SHOW_FLAG`                  DECIMAL(2, 0)                            DEFAULT NULL COMMENT '是否显示',
    `MOD_FLAG`                   DECIMAL(2, 0)                            DEFAULT NULL COMMENT '是否可修改',
    `NULLABLE_FLAG`              DECIMAL(2, 0)                            DEFAULT NULL COMMENT '是否可空',
    `PARAM_TYPE`                 VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '使用的入参类型',
    `PARAM_PATH`                 VARCHAR(500) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '使用的入参取值路径',
    `PARAM_KEY`                  VARCHAR(500) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '使用的入参取值路径',
    `PARAM_MAP_KEY`              VARCHAR(500) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT 'MAP类型入参取值',
    `ATTR_ID`                    BIGINT(16) COMMENT '值域属性值ID',
    `ATTR_NBR`                   VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '记录属性编码',
    `DEFAULT_VALUE`              VARCHAR(30) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '记录属性规格默认取值',
    `STATUS_CD`                  VARCHAR(10) COLLATE UTF8MB4_BIN NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`               DECIMAL(16, 0)                           DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`               DECIMAL(16, 0)                           DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`                DATETIME                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                DATETIME                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                DATETIME                                 DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                     VARCHAR(2000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '备注信息',
    `EXT_ATTR_ID`                VARCHAR(32) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '外部属性标识',
    `GRP_ATTR_NBR`               VARCHAR(30) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '第二种外部属性标识',
    `FORMAT_MSG`                 VARCHAR(250) COLLATE UTF8MB4_BIN         DEFAULT NULL,
    `HAS_LINK_RULE_NBR`          VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '本规则关联的其他规则，前置条件的部分',
    PRIMARY KEY (`VERIF_RULE_DICT_ID`),
    KEY                          `PK_RULE_DICT_NBR` (`RULE_DICT_NBR`) USING BTREE
) ENGINE=INNODB AUTO_INCREMENT=2022013 DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='数据校验规则信息表';



CREATE TABLE `verif_batch`
(
    `VERIF_BATCH_ID`       BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `OBJ_ID`               VARCHAR(100)                    NOT NULL COMMENT '校验数据的主键',
    `OBJ_NBR`              VARCHAR(100)                    NOT NULL COMMENT '校验数据的序号',
    `OBJ_OTHER_ID`         VARCHAR(100)                    NOT NULL COMMENT '校验数据其他关键属性',
    `OBJ_OTHER_NBR`        VARCHAR(100)                    NOT NULL COMMENT '校验数据其他关键序号',
    `VERIF_RULE_DICT_ID`   BIGINT(16) NOT NULL COMMENT '记录规则主键',
    `RULE_DICT_NBR`        VARCHAR(100)                    NOT NULL COMMENT '规则序号',
    `APPLY_METHOD`         VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '使用的方法名称',
    `EN_COLUMN_NAME`       VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '列英文名',
    `CN_COLUMN_NAME`       VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '列中文名',
    `MAIN_TIPS_MSG`        VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '首要规则提示信',
    `MAIN_VERIF_RULE_TYPE` VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '首要规则类型',
    `MAIN_VERIF_RULE_NAME` VARCHAR(200) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '首要规则类型名称',
    `MAIN_RULE_CTLG`       VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '首要项目类别',
    `MAIN_RULE_CTLG_NAME`  VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '首要项目类别名称',
    `MAIN_INFO_CTLG`       VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '首要信息分类',
    `MAIN_INFO_CTLG_NAME`  VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '首要信息分类名称',
    `VERIF_BATCH_SCORE`    DECIMAL(6, 2) COMMENT '计算总分',
    `ITEM_COUNT`           INT                                      DEFAULT NULL COMMENT '校验项目总数',
    `VERIF_VALUE`          VARCHAR(500) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '校验的值',
    `STATUS_CD`            VARCHAR(10) COLLATE UTF8MB4_BIN NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`         DECIMAL(16, 0)                           DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`         DECIMAL(16, 0)                           DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`          DATETIME                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`          DATETIME                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`          DATETIME                                 DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`               VARCHAR(2000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`VERIF_BATCH_ID`),
    KEY                    `PK_OBJ_ID` (`OBJ_ID`) USING BTREE,
    KEY                    `PK_OBJ_NBR` (`OBJ_NBR`) USING BTREE,
    KEY                    `PK_VERIF_RULE_DICT_ID` (`VERIF_RULE_DICT_ID`) USING BTREE,
    KEY                    `PK_RULE_DICT_NBR` (`RULE_DICT_NBR`) USING BTREE
) ENGINE=INNODB AUTO_INCREMENT=2022013 DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='数据校验结果表';



CREATE TABLE `verif_batch_detail`
(
    `VERIF_BATCH_DETAIL_ID`      BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_BATCH_ID`             BIGINT(16) NOT NULL COMMENT '校验批次主键',
    `VERIF_RULE_DICT_ID`         BIGINT(16) NOT NULL COMMENT '记录规则主键',
    `RULE_DICT_NBR`              VARCHAR(100)                    NOT NULL COMMENT '规则序号',
    `APPLY_METHOD`               VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '使用的方法名称',
    `PRECONDITIONS`              VARCHAR(250) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '前置条件',
    `PRECONDITIONS_NAME`         VARCHAR(250) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '前置条件说明',
    `EN_COLUMN_NAME`             VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '列英文名',
    `CN_COLUMN_NAME`             VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '列中文名',
    `TIPS_MSG`                   VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '规则提示信',
    `VERIF_RULE_TYPE`            VARCHAR(100) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '规则类型',
    `VERIF_RULE_NAME`            VARCHAR(200) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '规则类型名称',
    `RULE_CTLG`                  VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '项目类别',
    `RULE_CTLG_NAME`             VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '项目类别名称',
    `INFO_CTLG`                  VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '信息分类',
    `INFO_CTLG_NAME`             VARCHAR(1000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '信息分类名称',
    `INFO_CTLG_TOTAL_SCORE`      DECIMAL(3, 2) COMMENT '信息分类总分',
    `RULE_CTLG_TOTAL_SCORE`      DECIMAL(3, 2) COMMENT '信息分类下同项目权重总分',
    `RULE_CTLG_LAST_SCORE`       DECIMAL(3, 2) COMMENT '信息分类下同项目权重最后减到截至的分数',
    `RULE_ITEM_SCORE`            DECIMAL(3, 2) COMMENT '每项扣除的分数',
    `RULE_ITEM_TOTAL_SCORE`      DECIMAL(3, 2) COMMENT '相同项扣除的总分数，针对编码，病情等数组类型',
    `RULE_ITEM_TOTAL_LAST_SCORE` DECIMAL(3, 2) COMMENT '相同项扣除的剩余分数，针对编码，病情等数组类型',
    `MAJOR_LEVEL`                VARCHAR(10) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '严重等级',
    `SAME_ITEM`                  VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '同类项目编码',
    `LESS_SCORE`                 DECIMAL(3, 2) COMMENT '扣除分数',
    `SHOW_SORT`                  INT                                      DEFAULT NULL COMMENT '显示顺序',
    `MAJOR_FLAG`                 DECIMAL(2, 0)                            DEFAULT NULL COMMENT '是否重要',
    `SHOW_FLAG`                  DECIMAL(2, 0)                            DEFAULT NULL COMMENT '是否显示',
    `MOD_FLAG`                   DECIMAL(2, 0)                            DEFAULT NULL COMMENT '是否可修改',
    `PARAM_TYPE`                 VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '使用的入参类型',
    `PARAM_PATH`                 VARCHAR(500) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '使用的入参取值路径',
    `PARAM_KEY`                  VARCHAR(500) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '使用的入参取值路径',
    `PARAM_MAP_KEY`              VARCHAR(500) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT 'MAP类型入参取值',
    `ATTR_ID`                    BIGINT(16) COMMENT '值域属性值ID',
    `ATTR_NBR`                   VARCHAR(50) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '记录属性编码',
    `VERIF_VALUE`                VARCHAR(500) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '校验的值',
    `VERIF_RESULT`               varchar(10) COLLATE utf8mb4_bin COMMENT '校验的结果',
    `STATUS_CD`                  VARCHAR(10) COLLATE UTF8MB4_BIN NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`               DECIMAL(16, 0)                           DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`               DECIMAL(16, 0)                           DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`                DATETIME                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                DATETIME                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                DATETIME                                 DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                     VARCHAR(2000) COLLATE UTF8MB4_BIN        DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`VERIF_BATCH_DETAIL_ID`),
    KEY                          `PK_VERIF_BATCH_ID` (`VERIF_BATCH_ID`) USING BTREE
) ENGINE=INNODB AUTO_INCREMENT=2022013 DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='数据校验规则明细信息表';


CREATE TABLE `verif_column_rel`
(
    `VERIF_COLUMN_REL_ID` BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_RULE_DICT_ID`  BIGINT(16) NOT NULL COMMENT '规则字典表主键',
    `RULE_DICT_NBR`       VARCHAR(100) NOT NULL COMMENT '规则序号',
    `VERIF_COLUMN_NAME`   VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '校验的项目的列名称',
    `REL_COLUMN_ST`       VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第一个关联的项目列名称',
    `REL_COLUMN_ND`       VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第二个关联的项目列名称',
    `REL_COLUMN_RD`       VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第三个关联的项目列名称',
    `REL_COLUMN_TH`       VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第四个关联的项目列名称',
    `REL_COLUMN_FTH`      VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第五个关联的项目列名称',
    `REL_TYPE`            VARCHAR(20) COLLATE UTF8MB4_BIN   DEFAULT NULL COMMENT '关系类型',
    `RANGE_ATTR_ID`       BIGINT(16) COMMENT '范围值类型对应的属性值ID',
    `RANGE_ATTR_NBR`      VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '范围值类型对应的属性值NBR',
    `RANGE_NOT_STR`       VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '值不允许包含的字符',
    `RANGE_NEED_STR`      VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '值必须包含的字符',
    `COLUMN_VALUE_TYPE`   VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值的类型',
    `COLUMN_VALUE_ST`     VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_ND`     VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_RD`     VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_TH`     VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_FTH`    VARCHAR(40) COLLATE UTF8MB4_BIN   DEFAULT NULL COMMENT '项目的参照值',
    `WHOLE_NUMBER_FLAG`   VARCHAR(2) COLLATE UTF8MB4_BIN    DEFAULT NULL COMMENT '是否为整数',
    `MAJOR_LEVEL`         VARCHAR(10) COLLATE UTF8MB4_BIN   DEFAULT NULL COMMENT '严重等级',
    `SHOW_SORT`           INT                               DEFAULT NULL COMMENT '顺序',
    `CREATE_STAFF`        VARCHAR(64)                       DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`        VARCHAR(64)                       DEFAULT NULL COMMENT '记录的修改员工',
    `CREATE_DATE`         DATETIME                          DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`         DATETIME                          DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`         DATETIME                          DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`              VARCHAR(2000) COLLATE UTF8MB4_BIN DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`VERIF_COLUMN_REL_ID`),
    KEY                   `PK_RULE_DICT_NBR` (`RULE_DICT_NBR`) USING BTREE,
    KEY                   `PK_VERIF_COLUMN_NAME` (`VERIF_COLUMN_NAME`) USING BTREE
) ENGINE=INNODB AUTO_INCREMENT=2022013 DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='数据校验项目关联关系表';



CREATE TABLE `precondition_column_rel`
(
    `PRECONDITION_COLUMN_REL_ID` BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_RULE_DICT_ID`         BIGINT(16) NOT NULL COMMENT '记录主键',
    `RULE_DICT_NBR`              VARCHAR(100) NOT NULL COMMENT '规则序号',
    `VERIF_COLUMN_NAME`          VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '校验的项目的列名称',
    `REL_COLUMN_ST`              VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第一个关联的项目列名称',
    `REL_COLUMN_ND`              VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第二个关联的项目列名称',
    `REL_COLUMN_RD`              VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第三个关联的项目列名称',
    `REL_COLUMN_TH`              VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第四个关联的项目列名称',
    `REL_COLUMN_FTH`             VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '第五个关联的项目列名称',
    `REL_TYPE`                   VARCHAR(20) COLLATE UTF8MB4_BIN   DEFAULT NULL COMMENT '关系类型',
    `RANGE_ATTR_ID`              BIGINT(16) COMMENT '范围值类型对应的属性值ID',
    `RANGE_ATTR_NBR`             VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '范围值类型对应的属性值NBR',
    `RANGE_NOT_STR`              VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '值不允许包含的字符',
    `RANGE_NEED_STR`             VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '值必须包含的字符',
    `COLUMN_VALUE_TYPE`          VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值的类型',
    `COLUMN_VALUE_ST`            VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_ND`            VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_RD`            VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_TH`            VARCHAR(100) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_FTH`           VARCHAR(40) COLLATE UTF8MB4_BIN   DEFAULT NULL COMMENT '项目的参照值',
    `WHOLE_NUMBER_FLAG`          VARCHAR(2) COLLATE UTF8MB4_BIN    DEFAULT NULL COMMENT '是否为整数',
    `MAJOR_LEVEL`                VARCHAR(10) COLLATE UTF8MB4_BIN   DEFAULT NULL COMMENT '严重等级',
    `SHOW_SORT`                  INT                               DEFAULT NULL COMMENT '顺序',
    `PRECONDITION`               VARCHAR(250) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '前置条件',
    `PRECONDITION_NAME`          VARCHAR(250) COLLATE UTF8MB4_BIN  DEFAULT NULL COMMENT '前置条件说明',
    `CREATE_STAFF`               VARCHAR(64)                       DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`               VARCHAR(64)                       DEFAULT NULL COMMENT '记录的修改员工',
    `CREATE_DATE`                DATETIME                          DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                DATETIME                          DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                DATETIME                          DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                     VARCHAR(2000) COLLATE UTF8MB4_BIN DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`PRECONDITION_COLUMN_REL_ID`),
    KEY                          `PK_RULE_DICT_NBR` (`RULE_DICT_NBR`) USING BTREE,
    KEY                          `PK_VERIF_COLUMN_NAME` (`VERIF_COLUMN_NAME`) USING BTREE
) ENGINE=INNODB AUTO_INCREMENT=2022013 DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='数据校验项目前置条件关联关系表';


CREATE TABLE `med_iaaa_dx_dict`
(
    `MED_IAAA_DX_DICT_ID` BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `DATA_VERSION`        VARCHAR(10) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '数据版本',
    `DATA_YEAR`           VARCHAR(10) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '年度',
    `DIAG_CODE`           VARCHAR(100) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '诊断代码',
    `DIAG_NAME`           VARCHAR(250) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '诊断名称',
    `CODE_TYPE`           VARCHAR(10) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '编码分类名称1000，正常；2000灰码',
    `DIAG_CTLG`           VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '诊断目录编码',
    `DIAG_CTLG_NAME`      VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '诊断目录名称',
    `STATUS_CD`           VARCHAR(10) COLLATE UTF8MB4_BIN NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`        VARCHAR(64)                              DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`        VARCHAR(64)                              DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`         DATETIME                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`         DATETIME                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`         DATETIME                                 DEFAULT NULL COMMENT '记录修改的时间',
    PRIMARY KEY (`MED_IAAA_DX_DICT_ID`)
) ENGINE=INNODB AUTO_INCREMENT=100 DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='医保疾病诊断编码表';



CREATE TABLE `med_iaaa_oper_dict`
(
    `MED_IAAA_OPER_DICT_ID` BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `DATA_VERSION`          VARCHAR(10) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '数据版本',
    `DATA_YEAR`             VARCHAR(10) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '年度',
    `OPERATION_CODE`        VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '手术编码',
    `OPERATION_NAME`        VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '手术名称',
    `OPER_TYPE_CODE`        VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '手术类型编码',
    `OPER_TYPE_NAME`        VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '手术类型名称',
    `ANAES_FLAG`            VARCHAR(32) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '是否需要麻醉',
    `ANAES_FLAG_NAME`       VARCHAR(32) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '是否需要麻醉名称',
    `SIGN_SHADOW_FLAG`      VARCHAR(32) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '是否标记阴影',
    `SIGN_SHADOW_FLAG_NAME` VARCHAR(32) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '是否标记阴影名称',
    `SUBORDER_CODE`         VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '亚目编码',
    `SUBORDER_NAME`         VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '亚目名称',
    `CATEGORY_CODE`         VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '类目编码',
    `CATEGORY_NAME`         VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '类目名称',
    `CODE_TYPE`             VARCHAR(10) COLLATE UTF8MB4_BIN          DEFAULT NULL COMMENT '编码分类名称1000，正常；2000灰码',
    `OPER_CTLG`             VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '手术操作目录编码',
    `OPER_CTLG_NAME`        VARCHAR(256) COLLATE UTF8MB4_BIN         DEFAULT NULL COMMENT '手术操作目录名称',
    `STATUS_CD`             VARCHAR(10) COLLATE UTF8MB4_BIN NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`          VARCHAR(64)                              DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`          VARCHAR(64)                              DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`           DATETIME                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`           DATETIME                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`           DATETIME                                 DEFAULT NULL COMMENT '记录修改的时间',
    PRIMARY KEY (`MED_IAAA_OPER_DICT_ID`)
) ENGINE=INNODB AUTO_INCREMENT=100 DEFAULT CHARSET=UTF8MB4 COLLATE=UTF8MB4_BIN COMMENT='医保手术编码表';


CREATE TABLE `verif_batch_his`
(
    `VERIF_BATCH_HIS_ID`   bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_BATCH_ID`       bigint(16) NOT NULL COMMENT '记录正表主键',
    `OBJ_ID`               varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的主键',
    `OBJ_NBR`              varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的序号',
    `OBJ_OTHER_ID`         varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键属性',
    `OBJ_OTHER_NBR`        varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键序号',
    `VERIF_RULE_DICT_ID`   bigint(16) NOT NULL COMMENT '记录规则主键',
    `RULE_DICT_NBR`        varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '规则序号',
    `APPLY_METHOD`         varchar(50) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '使用的方法名称',
    `EN_COLUMN_NAME`       varchar(100) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '列英文名',
    `CN_COLUMN_NAME`       varchar(100) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '列中文名',
    `MAIN_TIPS_MSG`        varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要规则提示信',
    `MAIN_VERIF_RULE_TYPE` varchar(100) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '首要规则类型',
    `MAIN_VERIF_RULE_NAME` varchar(200) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '首要规则类型名称',
    `MAIN_RULE_CTLG`       varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要项目类别',
    `MAIN_RULE_CTLG_NAME`  varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要项目类别名称',
    `MAIN_INFO_CTLG`       varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要信息分类',
    `MAIN_INFO_CTLG_NAME`  varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要信息分类名称',
    `VERIF_BATCH_SCORE`    decimal(6, 2)                             DEFAULT NULL COMMENT '计算总分',
    `ITEM_COUNT`           int(11) DEFAULT NULL COMMENT '校验项目总数',
    `VERIF_VALUE`          varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '校验的值',
    `STATUS_CD`            varchar(10) COLLATE utf8mb4_bin  NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`         decimal(16, 0)                            DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`         decimal(16, 0)                            DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`          datetime                                  DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`          datetime                                  DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`          datetime                                  DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`               varchar(2000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '备注信息',
    `DUMP_DATE`            datetime                                  DEFAULT NULL COMMENT '历史转储时间',
    `DUMP_STAFF`           varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '历史转储员工',
    PRIMARY KEY (`VERIF_BATCH_HIS_ID`),
    KEY                    `PK_VERIF_BATCH_ID` (`VERIF_BATCH_ID`) USING BTREE,
    KEY                    `PK_OBJ_ID` (`OBJ_ID`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=59 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='数据校验结果历史表';



CREATE TABLE `verif_batch_detail_his`
(
    `VERIF_BATCH_DETAIL_HIS_ID`  bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_BATCH_DETAIL_ID`      bigint(16) NOT NULL COMMENT '记录正表主键',
    `VERIF_BATCH_ID`             bigint(16) NOT NULL COMMENT '校验批次主键',
    `VERIF_RULE_DICT_ID`         bigint(16) NOT NULL COMMENT '记录规则主键',
    `RULE_DICT_NBR`              varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '规则序号',
    `APPLY_METHOD`               varchar(50) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '使用的方法名称',
    `PRECONDITIONS`              varchar(250) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '前置条件',
    `PRECONDITIONS_NAME`         varchar(250) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '前置条件说明',
    `EN_COLUMN_NAME`             varchar(100) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '列英文名',
    `CN_COLUMN_NAME`             varchar(100) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '列中文名',
    `TIPS_MSG`                   varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '规则提示信',
    `VERIF_RULE_TYPE`            varchar(100) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '规则类型',
    `VERIF_RULE_NAME`            varchar(200) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '规则类型名称',
    `RULE_CTLG`                  varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '项目类别',
    `RULE_CTLG_NAME`             varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '项目类别名称',
    `INFO_CTLG`                  varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '信息分类',
    `INFO_CTLG_NAME`             varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '信息分类名称',
    `INFO_CTLG_TOTAL_SCORE`      decimal(3, 2)                             DEFAULT NULL COMMENT '信息分类总分',
    `RULE_CTLG_TOTAL_SCORE`      decimal(3, 2)                             DEFAULT NULL COMMENT '信息分类下同项目权重总分',
    `RULE_CTLG_LAST_SCORE`       decimal(3, 2)                             DEFAULT NULL COMMENT '信息分类下同项目权重最后减到截至的分数',
    `RULE_ITEM_SCORE`            decimal(3, 2)                             DEFAULT NULL COMMENT '每项扣除的分数',
    `RULE_ITEM_TOTAL_SCORE`      decimal(3, 2)                             DEFAULT NULL COMMENT '相同项扣除的总分数，针对编码，病情等数组类型',
    `RULE_ITEM_TOTAL_LAST_SCORE` decimal(3, 2)                             DEFAULT NULL COMMENT '相同项扣除的剩余分数，针对编码，病情等数组类型',
    `MAJOR_LEVEL`                varchar(10) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '严重等级',
    `SAME_ITEM`                  varchar(50) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '同类项目编码',
    `LESS_SCORE`                 decimal(3, 2)                             DEFAULT NULL COMMENT '扣除分数',
    `SHOW_SORT`                  int(11) DEFAULT NULL COMMENT '显示顺序',
    `MAJOR_FLAG`                 decimal(2, 0)                             DEFAULT NULL COMMENT '是否重要',
    `SHOW_FLAG`                  decimal(2, 0)                             DEFAULT NULL COMMENT '是否显示',
    `MOD_FLAG`                   decimal(2, 0)                             DEFAULT NULL COMMENT '是否可修改',
    `PARAM_TYPE`                 varchar(50) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '使用的入参类型',
    `PARAM_PATH`                 varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '使用的入参取值路径',
    `PARAM_KEY`                  varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '使用的入参取值路径',
    `PARAM_MAP_KEY`              varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT 'MAP类型入参取值',
    `ATTR_ID`                    bigint(16) DEFAULT NULL COMMENT '值域属性值ID',
    `ATTR_NBR`                   varchar(50) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录属性编码',
    `VERIF_VALUE`                varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '校验的值',
    `VERIF_RESULT`               varchar(10) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '校验的结果',
    `STATUS_CD`                  varchar(10) COLLATE utf8mb4_bin  NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`               decimal(16, 0)                            DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`               decimal(16, 0)                            DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`                datetime                                  DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                datetime                                  DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                datetime                                  DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                     varchar(2000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '备注信息',
    `DUMP_DATE`                  datetime                                  DEFAULT NULL COMMENT '历史转储时间',
    `DUMP_STAFF`                 varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '历史转储员工',
    PRIMARY KEY (`VERIF_BATCH_DETAIL_HIS_ID`),
    KEY                          `PK_VERIF_BATCH_DETAIL_ID` (`VERIF_BATCH_DETAIL_ID`) USING BTREE,
    KEY                          `PK_VERIF_BATCH_ID` (`VERIF_BATCH_ID`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4935 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='数据校验规则明细信息历史表';

CREATE TABLE `verif_code_rule_dict`
(
    `VERIF_CODE_RULE_DICT_ID`  bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `CODE_RULE_NBR`            varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '规则序号',
    `MAJOR_SUB_CODE_ITEM`      varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '关键亚码目',
    `MAJOR_SUB_CODE_ITEM_TYPE` varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '关键亚码目类型',
    `MAJOR_SUB_CODE_ITEM_REL`  varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '关键亚码目关系',
    `VERIF_OTHER_DIAG`         varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '其他诊断',
    `VERIF_OTHER_DIAG_TYPE`    varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断类型',
    `VERIF_OTHER_DIAG_REL`     varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断关系',
    `VERIF_OPER_CODE`          varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '手术编码',
    `VERIF_OPER_CODE_TYPE`     varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术编码类型',
    `VERIF_OPER_CODE_REL`      varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术编码关系',
    `VERIF_OPER_NAME`          varchar(256) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '手术编码',
    `VERIF_CONDITION`          varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '附加条件1',
    `VERIF_CONDITION_TYPE`     varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '附加条件1类型',
    `VERIF_CONDITION_REL`      varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '附加条件1关系',
    `VERIF_CONDITION_ND`       varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '附加条件2',
    `VERIF_CONDITION_RD`       varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '附加条件3',
    `MAJOR_DIAG_FALG`          varchar(8) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '是否主要诊断',
    `VERIF_WRONG_TYPE`         varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '错误类型',
    `VERIF_WRONG_NAME`         varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '错误名称',
    `TIPS_MSG`                 varchar(512) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '规则提示信',
    `BACK_CONDIT`              varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '编码提示',
    `SHOW_SORT`                int(11) DEFAULT NULL COMMENT '显示顺序',
    `STATUS_CD`                varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态',
    `CREATE_STAFF`             varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`             varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`              datetime                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`              datetime                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`              datetime                                 DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                   varchar(500) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`VERIF_CODE_RULE_DICT_ID`),
    KEY                        `PK_MAJOR_SUB_CODE_ITEM` (`MAJOR_SUB_CODE_ITEM`) USING BTREE,
    KEY                        `PK_VERIF_OTHER_DIAG` (`VERIF_OTHER_DIAG`) USING BTREE,
    KEY                        `PK_MAJOR_DIAG_FALG` (`MAJOR_DIAG_FALG`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=499 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='数据编码校验规则信息表';

CREATE TABLE `verif_code_batch`
(
    `VERIF_CODE_BATCH_ID`     bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `OBJ_ID`                  varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的主键',
    `OBJ_NBR`                 varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的序号',
    `OBJ_OTHER_ID`            varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键属性',
    `OBJ_OTHER_NBR`           varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键序号',
    `VERIF_CODE_RULE_DICT_ID` bigint(16) DEFAULT NULL COMMENT '记录规则主键',
    `MAIN_TIPS_MSG`           varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要规则提示信息',
    `MAIN_VERIF_WRONG_TYPE`   varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '错误类型',
    `MAIN_VERIF_WRONG_NAME`   varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '错误名称',
    `MAIN_DIAG_CODE`          varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '主要诊断编码',
    `MAIN_DIAG_NAME`          varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '主要诊断名称',
    `OTHER_DIAG_CODE`         varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断编码',
    `OTHER_DIAG_NAME`         varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断名称',
    `OPER_CODE`               varchar(256) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术编码',
    `OPER_NAME`               varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术名称',
    `ITEM_COUNT`              int(11) DEFAULT NULL COMMENT '校验项目总数',
    `VERIF_VALUE`             varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '校验的值',
    `VERIF_VALUE_TYPE`        varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '校验的值类型',
    `STATUS_CD`               varchar(10) COLLATE utf8mb4_bin  NOT NULL DEFAULT '1000' COMMENT '记录状态',
    `CREATE_STAFF`            varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`            varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`             datetime                                  DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`             datetime                                  DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`             datetime                                  DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                  varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`VERIF_CODE_BATCH_ID`),
    KEY                       `PK_OBJ_ID` (`OBJ_ID`) USING BTREE,
    KEY                       `PK_OBJ_NBR` (`OBJ_NBR`) USING BTREE,
    KEY                       `PK_VERIF_RULE_DICT_ID` (`VERIF_CODE_RULE_DICT_ID`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='数据编码校验结果表';

CREATE TABLE `verif_code_batch_his`
(
    `VERIF_CODE_BATCH_HIS_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_CODE_BATCH_ID`     bigint(16) NOT NULL COMMENT '记录正表主键',
    `OBJ_ID`                  varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的主键',
    `OBJ_NBR`                 varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的序号',
    `OBJ_OTHER_ID`            varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键属性',
    `OBJ_OTHER_NBR`           varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键序号',
    `VERIF_CODE_RULE_DICT_ID` bigint(16) NOT NULL COMMENT '记录规则主键',
    `MAIN_TIPS_MSG`           varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要规则提示信息',
    `MAIN_VERIF_WRONG_TYPE`   varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '错误类型',
    `MAIN_VERIF_WRONG_NAME`   varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '错误名称',
    `MAIN_DIAG_CODE`          varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '主要诊断编码',
    `MAIN_DIAG_NAME`          varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '主要诊断名称',
    `OTHER_DIAG_CODE`         varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断编码',
    `OTHER_DIAG_NAME`         varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断名称',
    `OPER_CODE`               varchar(256) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术编码',
    `OPER_NAME`               varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术名称',
    `ITEM_COUNT`              int(11) DEFAULT NULL COMMENT '校验项目总数',
    `VERIF_VALUE`             varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '校验的值',
    `VERIF_VALUE_TYPE`        varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '校验的值类型',
    `STATUS_CD`               varchar(10) COLLATE utf8mb4_bin  NOT NULL DEFAULT '1000' COMMENT '记录状态',
    `CREATE_STAFF`            varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`            varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`             datetime                                  DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`             datetime                                  DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`             datetime                                  DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                  varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '备注信息',
    `DUMP_DATE`               datetime                                  DEFAULT NULL COMMENT '历史转储时间',
    `DUMP_STAFF`              varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '历史转储员工',
    PRIMARY KEY (`VERIF_CODE_BATCH_HIS_ID`),
    KEY                       `PK_VERIF_CODE_BATCH_ID` (`VERIF_CODE_BATCH_ID`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=78 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='数据编码校验结果历史表'

CREATE TABLE `verif_code_batch_detail`
(
    `VERIF_CODE_BATCH_DETAIL_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_CODE_BATCH_ID`        bigint(16) NOT NULL COMMENT '数据编码校验结果表主键',
    `OBJ_ID`                     varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的主键',
    `OBJ_NBR`                    varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的序号',
    `OBJ_OTHER_ID`               varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键属性',
    `OBJ_OTHER_NBR`              varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键序号',
    `VERIF_CODE_RULE_DICT_ID`    bigint(16) NOT NULL COMMENT '记录规则表主键',
    `TIPS_MSG`                   varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要规则提示信息',
    `VERIF_WRONG_TYPE`           varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '错误类型',
    `VERIF_WRONG_NAME`           varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '错误名称',
    `MAIN_DIAG_CODE`             varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '主要诊断编码',
    `MAIN_DIAG_NAME`             varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '主要诊断名称',
    `OTHER_DIAG_CODE`            varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断编码',
    `OTHER_DIAG_NAME`            varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断名称',
    `OPER_CODE`                  varchar(256) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术编码',
    `OPER_NAME`                  varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术名称',
    `VERIF_VALUE`                varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '校验的值',
    `VERIF_VALUE_TYPE`           varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '校验的值类型',
    `SHOW_SORT`                  int(11) DEFAULT NULL COMMENT '显示顺序',
    `STATUS_CD`                  varchar(10) COLLATE utf8mb4_bin  NOT NULL DEFAULT '1000' COMMENT '记录状态',
    `CREATE_STAFF`               varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`               varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`                datetime                                  DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                datetime                                  DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                datetime                                  DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                     varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`VERIF_CODE_BATCH_DETAIL_ID`),
    KEY                          `PK_OBJ_ID` (`OBJ_ID`) USING BTREE,
    KEY                          `PK_OBJ_NBR` (`OBJ_NBR`) USING BTREE,
    KEY                          `PK_VERIF_CODE_RULE_DICT_ID` (`VERIF_CODE_RULE_DICT_ID`) USING BTREE,
    KEY                          `PK_VERIF_RULE_DICT_ID` (`VERIF_CODE_BATCH_ID`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=78 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='数据编码校验结果明细表';

CREATE TABLE `verif_code_batch_detail_his`
(
    `VERIF_CODE_BATCH_DETAIL_HIS_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_CODE_BATCH_DETAIL_ID`     bigint(16) NOT NULL COMMENT '记录正表主键',
    `VERIF_CODE_BATCH_ID`            bigint(16) NOT NULL COMMENT '数据编码校验结果表主键',
    `OBJ_ID`                         varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的主键',
    `OBJ_NBR`                        varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据的序号',
    `OBJ_OTHER_ID`                   varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键属性',
    `OBJ_OTHER_NBR`                  varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '校验数据其他关键序号',
    `VERIF_CODE_RULE_DICT_ID`        bigint(16) NOT NULL COMMENT '记录规则表主键',
    `TIPS_MSG`                       varchar(1000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '首要规则提示信息',
    `VERIF_WRONG_TYPE`               varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '错误类型',
    `VERIF_WRONG_NAME`               varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '错误名称',
    `MAIN_DIAG_CODE`                 varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '主要诊断编码',
    `MAIN_DIAG_NAME`                 varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '主要诊断名称',
    `OTHER_DIAG_CODE`                varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断编码',
    `OTHER_DIAG_NAME`                varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '其他诊断名称',
    `OPER_CODE`                      varchar(256) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术编码',
    `OPER_NAME`                      varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '手术名称',
    `VERIF_VALUE`                    varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '校验的值',
    `VERIF_VALUE_TYPE`               varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '校验的值类型',
    `SHOW_SORT`                      int(11) DEFAULT NULL COMMENT '显示顺序',
    `STATUS_CD`                      varchar(10) COLLATE utf8mb4_bin  NOT NULL DEFAULT '1000' COMMENT '记录状态',
    `CREATE_STAFF`                   varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`                   varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`                    datetime                                  DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                    datetime                                  DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                    datetime                                  DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                         varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '备注信息',
    `DUMP_DATE`                      datetime                                  DEFAULT NULL COMMENT '历史转储时间',
    `DUMP_STAFF`                     varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '历史转储员工',
    PRIMARY KEY (`VERIF_CODE_BATCH_DETAIL_HIS_ID`),
    KEY                              `PK_VERIF_CODE_RULE_DICT_ID` (`VERIF_CODE_BATCH_DETAIL_ID`) USING BTREE,
    KEY                              `PK_VERIF_RULE_DICT_ID` (`VERIF_CODE_BATCH_ID`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=78 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='数据编码校验结果明细历史表';

CREATE TABLE `verif_audit_rule_dict`
(
    `VERIF_AUDIT_RULE_DICT_ID`        bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `RULE_DICT_NBR`                   varchar(100) COLLATE utf8mb4_bin NOT NULL COMMENT '规则序号',
    `APPLY_METHOD`                    varchar(50) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '使用的方法名称',
    `PRECONDITIONS`                   varchar(256) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '前置条件',
    `PRECONDITIONS_NAME`              varchar(256) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '前置条件说明',
    `EN_COLUMN_NAME`                  varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '列英文名',
    `CN_COLUMN_NAME`                  varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '列中文名',
    `TIPS_MSG`                        varchar(1024) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '规则提示信',
    `FIRST_AUDIT_TYPE_CODE`           varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '一级违规类型编码',
    `FIRST_AUDIT_TYPE_NAME`           varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '一级违规类型名称',
    `SECOND_AUDIT_TYPE_CODE`          varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '一级违规类型编码',
    `SECOND_AUDIT_TYPE_NAME`          varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '一级违规类型名称',
    `VERIF_AUDIT_RULE_DICT_CODE`      varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '审核规则代码',
    `VERIF_AUDIT_RULE_DICT_NAME`      varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '审核规则名称',
    `AUDIT_NATURE_CODE`               varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '规则性质代码',
    `AUDIT_NATURE_NAME`               varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '规则性质名称',
    `HIPAYMTD_CODE`                   varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '医保支付方式代码',
    `HIPAYMTD_NAME`                   varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '医保支付方式名称',
    `USE_POSITION_CODE`               varchar(256) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '应用场景代码',
    `USE_POSITION_NAME`               varchar(256) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '应用场景名称',
    `AUDIT_CURE_TYPE_CODE`            varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '审核医疗类别代码',
    `AUDIT_CURE_TYPE_NAME`            varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '审核医疗类别名称',
    `SHOW_SORT`                       int(11) DEFAULT NULL COMMENT '显示顺序',
    `PARAM_TYPE`                      varchar(50) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '使用的入参类型',
    `VERIF_AUDIT_RULE_PRE_EXPRESSION` varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '前置规则审核表达式',
    `VERIF_AUDIT_RULE_EXPRESSION`     varchar(128) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '核心规则审核表达式',
    `DEFAULT_VALUE`                   varchar(30) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录属性规格默认取值',
    `STATUS_CD`                       varchar(10) COLLATE utf8mb4_bin  NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`                    varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`                    varchar(64) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`                     datetime                                  DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                     datetime                                  DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                     datetime                                  DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                          varchar(2000) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '备注信息',
    `EXT_ATTR_ID`                     varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '外部属性标识',
    `GRP_ATTR_NBR`                    varchar(30) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT '第二种外部属性标识',
    `PRECOND_FORMULA_MSG`             varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '前置条件计算公式',
    `COLUMN_FORMULA_MSG`              varchar(512) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '条件计算公式',
    PRIMARY KEY (`VERIF_AUDIT_RULE_DICT_ID`),
    KEY                               `PK_RULE_DICT_NBR` (`RULE_DICT_NBR`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='审核用数据校验规则信息表';

CREATE TABLE `verif_audit_column_rel`
(
    `VERIF_AUDIT_COLUMN_REL_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_AUDIT_RULE_DICT_ID`  bigint(16) NOT NULL COMMENT '规则字典表主键',
    `RULE_DICT_NBR`             varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '规则序号',
    `VERIF_COLUMN_NAME`         varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '校验的项目的列名称',
    `REL_COLUMN_ST`             varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '第一个关联的项目列名称',
    `REL_TYPE`                  varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '关系类型',
    `RULE_CLOUMN_TYPE`          varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '校验项目类型',
    `RANGE_ATTR_ID`             bigint(16) DEFAULT NULL COMMENT '范围值类型对应的属性值ID',
    `RANGE_ATTR_NBR`            varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '范围值类型对应的属性值NBR',
    `RANGE_NOT_STR`             varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '值不允许包含的值',
    `RANGE_NOT_STR_TYPE`        varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '值不允许包含的值类型',
    `RANGE_NEED_STR`            varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '值必须包含的字符',
    `COLUMN_VALUE_TYPE`         varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '项目的参照值的类型',
    `COLUMN_VALUE_TARGET`       varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_RELATION`     varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '单条规则代码标识',
    `STATIS_PERIOD_CODE`        varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '统计周期代码',
    `STATIS_PERIOD_NAME`        varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '统计周期名称',
    `SHOW_SORT`                 int(11) DEFAULT NULL COMMENT '顺序',
    `STATUS_CD`                 varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`              varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`              varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `CREATE_DATE`               datetime                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`               datetime                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`               datetime                                 DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                    varchar(1024) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`VERIF_AUDIT_COLUMN_REL_ID`),
    KEY                         `PK_RULE_DICT_NBR` (`RULE_DICT_NBR`) USING BTREE,
    KEY                         `PK_VERIF_COLUMN_NAME` (`VERIF_COLUMN_NAME`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='审核用数据校验项目关联关系表';

CREATE TABLE `verif_audit_precond_column_rel`
(
    `VERIF_AUDIT_PRECOND_COLUMN_REL_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_AUDIT_RULE_DICT_ID`          bigint(16) NOT NULL COMMENT '规则字典表主键',
    `RULE_DICT_NBR`                     varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '规则序号',
    `VERIF_COLUMN_NAME`                 varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '校验的项目的列名称',
    `REL_COLUMN_ST`                     varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '第一个关联的项目列名称',
    `REL_TYPE`                          varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '关系类型',
    `RULE_CLOUMN_TYPE`                  varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '校验项目类型',
    `RANGE_ATTR_ID`                     bigint(16) DEFAULT NULL COMMENT '范围值类型对应的属性值ID',
    `RANGE_ATTR_NBR`                    varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '范围值类型对应的属性值NBR',
    `RANGE_NOT_STR`                     varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '值不允许包含的值',
    `RANGE_NOT_STR_TYPE`                varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '值不允许包含的值类型',
    `RANGE_NEED_STR`                    varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '值必须包含的字符',
    `COLUMN_VALUE_TYPE`                 varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '项目的参照值的类型',
    `COLUMN_VALUE_TARGET`               varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '项目的参照值',
    `COLUMN_VALUE_RELATION`             varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '单条规则代码标识',
    `STATIS_PERIOD_CODE`                varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '统计周期代码',
    `STATIS_PERIOD_NAME`                varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '统计周期名称',
    `SHOW_SORT`                         int(11) DEFAULT NULL COMMENT '顺序',
    `STATUS_CD`                         varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`                      varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`                      varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录的修改员工',
    `CREATE_DATE`                       datetime                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                       datetime                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                       datetime                                 DEFAULT NULL COMMENT '记录修改的时间',
    `REMARK`                            varchar(2000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`VERIF_AUDIT_PRECOND_COLUMN_REL_ID`),
    KEY                                 `PK_RULE_DICT_NBR` (`RULE_DICT_NBR`) USING BTREE,
    KEY                                 `PK_VERIF_COLUMN_NAME` (`VERIF_COLUMN_NAME`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='审核用数据校验项目前置条件关联关系表';

CREATE TABLE `verif_audit_medical_package`
(
    `VERIF_AUDIT_MEDICAL_PACKAGE_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `VERIF_AUDIT_RULE_DICT_ID`       bigint(16) NOT NULL COMMENT '记录审核规则表主键',
    `RULE_DICT_NBR`                  varchar(100) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '规则序号',
    `VERIF_FOREIGN_KEY_ID`           bigint(16) DEFAULT NULL COMMENT '记录关联使用数据主键',
    `SERIAL_NO`                      varchar(10) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '序号',
    `REL_TYPE`                       varchar(20) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '关系类型',
    `MEDICAL_PAGE_CODE_A`            varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '医疗数据包A编号',
    `MEDICAL_PAGE_NAME_A`            varchar(256) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '医疗数据包A名称',
    `MEDICAL_PAGE_CODE_B`            varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '医疗数据包B编号',
    `MEDICAL_PAGE_NAME_B`            varchar(256) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '医疗数据包B名称',
    `MEDICAL_PAGE_CODE_C`            varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '医疗数据包C编号',
    `MEDICAL_PAGE_NAME_C`            varchar(256) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '医疗数据包C名称',
    `STATIS_PERIOD_OUTPATIENT_CODE`  varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '门诊统计周期代码',
    `STATIS_PERIOD_OUTPATIENT_NAME`  varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '门诊统计周期名称',
    `STATIS_PERIOD_INPATIENT_CODE`   varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '住院统计周期代码',
    `STATIS_PERIOD_INPATIENT_NAME`   varchar(128) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT '住院统计周期名称',
    `AUDIT_PURSUANT`                 varchar(1024) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT '政策依据',
    `MEDICAL_PAGE_NUM_A`             varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '医疗数据包A计数',
    `MEDICAL_PAGE_NUM_B`             varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '医疗数据包B计数',
    `STATUS_CD`                      varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000' COMMENT '记录状态。ATTR_NBR=SYS-0004',
    `CREATE_STAFF`                   varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录创建的员工',
    `UPDATE_STAFF`                   varchar(64) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT '记录修改的员工',
    `CREATE_DATE`                    datetime                                 DEFAULT NULL COMMENT '记录创建的时间',
    `STATUS_DATE`                    datetime                                 DEFAULT NULL COMMENT '记录状态修改的时间',
    `UPDATE_DATE`                    datetime                                 DEFAULT NULL COMMENT '记录修改的时间',
    PRIMARY KEY (`VERIF_AUDIT_MEDICAL_PACKAGE_ID`),
    KEY                              `PK_RULE_DICT_NBR` (`RULE_DICT_NBR`) USING BTREE,
    KEY                              `PK_VERIF_AUDIT_RULE_DICT_ID` (`VERIF_AUDIT_RULE_DICT_ID`) USING BTREE,
    KEY                              `PK_VERIF_FOREIGN_KEY_ID` (`VERIF_FOREIGN_KEY_ID`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='审核用医疗数据包关系表';

INSERT INTO `verif_code_rule_dict`
VALUES ('1', null, 'E14.4', 'A1000', null, null, 'A0000', null, '99.1700', 'A1000', null, '注射胰岛素', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议明确糖尿病具体分型，E14一般不应作为出院诊断，应编码至更特异的糖尿病并发症编码E10.4（胰岛素依赖型糖尿病伴有神经的并发症）', null, null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E14.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('2', null, 'E14.5', 'A1000', null, null, 'A0000', null, '99.1700', 'A1000', null, '注射胰岛素', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议明确糖尿病具体分型，E14一般不应作为出院诊断，应编码至更特异的糖尿病并发症编码E10.5（胰岛素依赖型糖尿病伴有周围循环并发症）', null, null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E14.5');
INSERT INTO `verif_code_rule_dict`
VALUES ('3', null, 'E14.6', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '1000', '强制错误', '提示：建议明确糖尿病具体分型，E14一般不应作为出院诊断，应编码至更特异的糖尿病并发症编码E11.6（非胰岛素依赖型糖尿病伴有其他特指的并发症）', null, null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E14.6');
INSERT INTO `verif_code_rule_dict`
VALUES ('4', null, 'E14.1', 'A1000', null, null, 'A0000', null, '99.1700', 'A1000', null, '注射胰岛素', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议明确糖尿病具体分型，E14一般不应作为出院诊断，应编码至更特异的糖尿病并发症编码E10.1（胰岛素依赖型糖尿病伴有酮症酸中毒）', null, null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E14.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('5', null, 'D64.9', 'A1000', null, 'C/D', 'A2000', null, null, 'A0000', null, '', '其他诊断包含有C或D开头的ICD10编码', null,
        null, null, null, '', '2000', '疑似错误', '提示：贫血若与肿瘤有关，建议新增或补充编码至D48.9+D63.0*（肿瘤引起的贫血）', 'C或D', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D64.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('6', null, 'J94.8', 'A1000', null, 'C', 'A1000', null, null, 'A0000', null, '', '其他诊断包含有C开头的ICD10编码', null,
        null, null, null, '', '2000', '疑似错误', '提示：建议明确病因，若胸腔积液由恶性肿瘤导致，应编码至C78.2（恶性胸腔积液）', 'C', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J94.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('7', null, 'I21.9', 'A1000', null, 'I11.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议合并编码至I13.2（高血压心脏和肾脏同时伴有（充血性）心力衰竭和肾衰竭', 'I11.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I21.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('8', null, 'E11', 'A1100', null, '存在两个及以上', 'A4000', null, null, 'A0000', null, '', '其他诊断包含有两个及以上的ICD10编码',
        null, null, null, null, '', '2000', '疑似错误', '提示：存在多个糖尿病伴随或并发症，建议增加编码至E11.7（2型糖尿病伴多个并发症）', '存在两个及以上', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E11');
INSERT INTO `verif_code_rule_dict`
VALUES ('9', null, 'E11.9', 'A1000', null, 'E11.1/E11.2/E11.3/E11.4/E11.5/E11.6/E11.7/E11.8', 'A2100', null, null,
        'A0000', null, '', '', null, null, null, null, '', '2000', '疑似错误', '提示：若其他诊断中对糖尿病的伴随症有更详细的记录，建议省略编码E11.9',
        'E11.1/2/3/4/5/6/7/8', null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E11.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('10', null, 'D64.9', 'A1000', null, 'N18.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：慢性肾脏病终末期伴有肾型贫血时，应编码至N18.0+D63.8*（慢性肾脏病5期贫血）', 'N18.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D64.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('11', null, 'O06.3', 'A1000', null, '026.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：流产患者建议补充O26.9孕周作为附加编码；O06在医院中原则不应该被使用，请训责明确流产目的的编码', '026.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O06.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('12', null, 'N85.8', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '',
        '住院科室为妇产科', null, null, null, null, '', '2000', '疑似错误',
        '提示：第十五章为强烈优先章，若流产患者此次“瘢痕子宫”收到产科治疗及关注，建议编码至O34.2（妊娠合并瘢痕子宫）', '产科病人', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N85.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('13', null, 'E14.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议明确糖尿病的具体分型，应编码至更特异的糖尿病并发症E11.2（非胰岛素依赖型糖尿病伴有肾的并发症）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E14.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('14', null, 'D64.9', 'A1000', null, 'K92.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议明确病因，若为出血导致，建议编码至D62（急性出血性贫血）', 'K92.2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D64.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('15', null, 'D64.9', 'A1000', null, 'D61.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：其他诊断中有更特异编码时，主要诊断应选择至D60-D64.8更特异性的亚目编码', 'D61.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D64.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('16', null, 'I61.9', 'A1000', null, 'S', 'A1000', null, null, 'A0000', null, '', '其他诊断包含有S开头的ICD10编码', null,
        null, null, null, '', '1000', '强制错误', '提示：应明确病因，若与损伤有关，建议编码至S06.8（创伤性颅内出血）', 'S存在', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I61.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('17', null, 'I62.0', 'A1000', null, 'S', 'A1000', null, null, 'A0000', null, '', '其他诊断包含有S开头的ICD10编码', null,
        null, null, null, '', '1000', '强制错误', '提示：应明确病因，若与损伤有关，建议编码至S06.5（创伤性硬膜下出血）', 'S存在', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I62.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('18', null, 'I86.4', 'A1000', null, 'K74.6', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若与肝硬化有关，应编码至K74.6+I98.2*（肝硬化伴食管胃底静脉曲张）', 'K74.6', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I86.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('19', null, 'I85.9', 'A1000', null, 'K74.6', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若与肝硬化有关，应编码至K74.6+I98.2*（肝硬化伴食管胃底静脉曲张）', 'K74.6', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I85.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('20', null, 'R16.1', 'A1000', null, 'D73.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：脾大为脾功能亢进必有的临床表现，建议省略此症状编码', 'D73.1', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'R16.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('21', null, 'I37.1', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若为风湿性，应编码至I09.8（其他特指的风湿性心脏病）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I37.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('22', null, 'J44.1', 'A1000', null, 'J47.x', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若伴有急性下呼吸道感染，建议编码至J44.0（慢性阻塞性肺病伴有急性下呼吸感染）', 'J47.x', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J44.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('23', null, 'R18.x', 'A1000', null, 'C', 'A1000', null, null, 'A0000', null, '', '其他诊断包含有C开头的ICD10编码', null,
        null, null, null, '', '2000', '疑似错误', '提示：若腹水与恶性肿瘤有关，建议编码至C78.6（恶性腹水）', 'C', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'R18.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('24', null, 'I65', 'A1100', null, 'I66', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：存在多根颅内血管的狭窄和闭塞，建议新增编码至I66.4（多个和双侧大脑动脉闭塞和狭窄）', 'I66', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I65');
INSERT INTO `verif_code_rule_dict`
VALUES ('25', null, 'I11.9', 'A1000', null, 'I50', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若心力衰竭若与高血压有关，建议编码至I11.0（高血压心脏病伴有（充血性）心力衰竭）', 'I50', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I11.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('26', null, 'K62.3', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '',
        '住院科室为妇产科', null, null, null, null, '', '1000', '强制错误', '提示：第十五章为强烈优先章，建议编码至O99.6，必要时该编码可作为附加编码进行说明', '产科病人',
        null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K62.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('27', null, 'I84.2', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '',
        '住院科室为妇产科', null, null, null, null, '', '1000', '强制错误', '提示：第十五章为强烈优先章，建议编码至O87.2或O22.4，必要时该编码可作为附加编码进行说明',
        '产科病人', null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I84.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('28', null, 'I38.x', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若为风湿性，应编码至I09.1（瓣膜风湿性心内膜疾病）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I38.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('29', null, 'I34.0', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若为风湿性，应编码至I05.1（风湿性二尖瓣关闭不全）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I34.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('30', null, 'N73', 'A1100', null, 'A05.02/A50.03/0502/5003', 'C1100', null, null, 'A0000', null, '', '住院科室为妇产科',
        null, null, null, null, '', '2000', '疑似错误', '提示：若N73为流产、异位妊娠和葡萄胎妊娠后，建议编码至O08.0，必要时该编码可作为附加编码进行补充说明', '流产病人',
        null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N73');
INSERT INTO `verif_code_rule_dict`
VALUES ('31', null, 'K66.0', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '',
        '住院科室为妇产科', null, null, null, null, '', '1000', '强制错误', '提示：第十五章为强烈优先章，建议编码至O99.6，必要时该编码可作为附加编码进行说明', '产科病人',
        null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K66.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('32', null, 'O34.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若瘢痕子宫对产程和分娩造成影响，需转换编码至O65.5（子宫瘢痕引起的梗阻性分娩）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O34.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('33', null, 'D64.9', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1100', null, null, 'A0000', null, '',
        '住院科室为妇产科', null, null, null, null, '', '2000', '疑似错误', '提示：建议明确贫血病因，若为异位妊娠引起，建议编码至O08.1,必要时该编码可作为附加编码进行补充说明',
        '流产病人', null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D64.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('34', null, 'R57.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确病因，编码至A41.9（脓毒性休克）', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'R57.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('35', null, 'E79.0', 'A1000', null, 'M10.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：应明确与痛风的伴随关系，若作为其临床表现，建议省略编码E79.0（高尿酸血症）', 'M10.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E79.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('36', null, 'C', 'B1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：同一解剖系统内，当存在两个及以上不同部位的肿瘤时，建议若不明确原发部位，应编码至该系统的交搭跨越肿瘤C26.8或C26.9；若为复合癌，应编码至C97', null, null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '存在两个C部位');
INSERT INTO `verif_code_rule_dict`
VALUES ('37', null, 'I61.1', 'A1000', null, 'S', 'A1000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '1000', '强制错误', '提示：应明确病因，若与损伤有关，建议编码至S06.8（创伤性颅内出血）', 'S存在', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'I61.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('38', null, 'J30.4', 'A1000', null, 'J45.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：若变应性鼻炎伴有哮喘，建议修正编码至K45.0（主要为变应性哮喘）', 'J45.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J30.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('39', null, 'D64.9', 'A1000', null, '新生儿', 'C1200', null, null, 'A0000', null, '', '病人为新生儿，根据存在新生儿年龄或体重判断',
        null, null, null, null, '', '1000', '强制错误', '提示：应明确发病时期，若起源于围生期，建议编码P61.4（新生儿贫血）', '新生儿', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D64.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('40', null, 'K57.1', 'A1000', null, 'K63.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：伴随并发症疾病编码未被正确使用，建议合并编码至K57.0（小肠憩室病伴有穿孔和脓肿）', 'K63.1', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K57.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('41', null, 'Z51.1', 'A1000', null, 'D61.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：对血液及造血类的非恶性肿瘤所进行的足疗程化疗，应编码至Z51.2（化学治疗）', 'D61.1', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'Z51.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('42', null, 'B59.x', 'A1000', null, 'B24.x', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，建议若与HIV相关，应编码至更特异的HIV疾病编码B20.6（人类免疫缺陷病毒【HIV】病造成的卡式肺囊虫肺炎【肺孢子虫病】）', 'B24.x', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'B59.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('43', null, 'J94.8', 'A1000', null, 'S', 'A1000', null, null, 'A0000', null, '', '其他诊断包含有S开头的ICD10编码', null,
        null, null, null, '', '2000', '疑似错误', '提示：应明确病因，若与损伤有关，应编码至S27.8（创伤性胸腔积液）', 'S存在', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J94.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('44', null, 'J93.9', 'A1000', null, 'S', 'A1000', null, null, 'A0000', null, '', '其他诊断包含有S开头的ICD10编码', null,
        null, null, null, '', '2000', '疑似错误', '提示：应明确病因，若与损伤有关，应编码至S27.0（创伤性气胸）', 'S存在', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J93.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('45', null, 'A16.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若肺结核经细菌学或组织学所证实，应编码至A15.0-A15.3/A16.0', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'A16.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('46', null, 'J47.x', 'A1000', null, 'A16.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若支气管扩张作为结核的近期并发症，建议合并编码至A15-A16', 'A16.2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J47.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('47', null, 'K83.0', 'A1000', null, 'K80.5', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：若伴有胆石症，应合并编码至K80.3（胆管结石伴有胆管炎）', 'K80.5', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K83.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('48', null, 'K83.1', 'A1000', null, 'K80.5/K80.2', 'A2100', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：若胆管梗阻与胆石症相关，建议合并编码至K80更特异的亚目', 'K80.5/K80.2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K83.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('49', null, 'D73.5', 'A1000', null, 'S', 'A1000', null, null, 'A0000', null, '', '其他诊断包含有S开头的ICD10编码', null,
        null, null, null, '', '1000', '强制错误', '提示：应明确病因，若与损伤有关，建议编码至S36.0（脾损伤）', 'S存在', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D73.5');
INSERT INTO `verif_code_rule_dict`
VALUES ('50', null, 'P61.4', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若与早产有关，应编码至P61.2(早产性贫血）', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'P61.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('51', null, 'P59.8', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：因明确病理性黄疸的发病类型，调整主诊至更特异的情况', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'P59.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('52', null, 'I49.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：建议明确心律失常的病因或具体类型，调整主要诊断至更特异的编码', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I49.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('53', null, 'I25.103', 'A1200', null, 'I20/I21', 'A2200', null, null, 'A0000', null, '', '', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：其他诊断中存在严重程度更高的，对本次住院影响更大的疾病编码I20，建议重新选择主要诊断', 'I20/I21', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I25.103');
INSERT INTO `verif_code_rule_dict`
VALUES ('54', null, 'I35.1', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若为风湿性，应编码至I06', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'I35.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('55', null, 'I09.9', 'A1000', null, 'I07', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已有明确的风湿性心脏病时，建议省略编码I09.9（未特指的风湿性心脏病）', 'I07', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I09.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('56', null, 'E11', 'A1100', null, 'E10', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '1000', '强制错误', '提示：糖尿病的不同类型不能同时存在', 'E10', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'E11');
INSERT INTO `verif_code_rule_dict`
VALUES ('57', null, 'J44.9', 'A1000', null, 'J98.4', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若伴有急性下呼吸道感染，建议编码至J44.0（慢性阻塞性肺病伴有急性下呼吸感染）', 'J98.4', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J44.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('58', null, 'I38.x', 'A1000', null, 'I34.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已有明确的风湿性瓣膜疾患时，建议省略编码I38（瓣膜未特指的心内膜炎）', 'I34.1', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I38.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('59', null, 'C34.9', 'A1000', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已开展肺和支气管的手术及操作时，应明确肿瘤具体发病部位', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'C34.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('60', null, 'J18.9', 'A1000', null, 'M32.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若与狼疮有关，应编码至M32.1+J99.1*（狼疮性肺炎）', 'M32.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J18.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('61', null, 'Z51.800x095', 'A1300', null, null, 'A0000', null, '无手术', 'B9000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：建议明确方式，若为非口服药物，需补充99.28（抗肿瘤免疫治疗）相关操作', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'Z51.800x095');
INSERT INTO `verif_code_rule_dict`
VALUES ('62', null, 'Z51.8', 'A1000', null, 'Z51.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议考虑治疗方式与花费情况，选择Z51.0（放疗）作为主要诊断', 'Z51.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'Z51.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('63', null, 'K81.9', 'A1000', null, 'K80.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：若胆囊炎伴有胆石症，应合并编码至K80', 'K80.2', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'K81.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('64', null, 'Z51.1', 'A1000', null, null, 'A0000', null, '无手术', 'B9000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确方式，若为非口服药物，需补充对应的操作编码', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'Z51.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('65', null, 'D61.9', 'A1000', null, 'Z51.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若为化疗药物引起，建议编码至D61.1（化疗后骨髓抑制）', 'Z51.1', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'D61.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('66', null, 'Z51.801', 'A1200', null, null, 'A0000', null, '无手术', 'B9000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确治疗方式，若为非口服靶向药物，需补充99.28（肿瘤靶向治疗）相关操作', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'Z51.801');
INSERT INTO `verif_code_rule_dict`
VALUES ('67', null, 'J47.x00', 'A1200', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若伴有相关的感染，建议调整编码至J47（支气管扩张伴感染）', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'J47.x00');
INSERT INTO `verif_code_rule_dict`
VALUES ('68', null, 'T30.2', 'A1000', null, 'T31-T32', 'B2000', null, null, 'A0000', null, '', '不包括：T31-T32的编码', null,
        null, null, null, '', '2000', '疑似错误', '提示：建议按照九分法，补充累计体表的烧伤或腐蚀伤的面积编码T31-T32', 'T31-T32无', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'T30.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('69', null, 'M06.9', 'A1000', null, 'M31.8', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：存在多种结缔组织疾患，建议增加编码至M35.1（重叠综合征）', 'M31.8', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'M06.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('70', null, 'D70.x', 'A1000', null, 'D61.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：作为化疗后骨髓抑制的临床表现，三系减少建议省略编码', 'D61.1', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'D70.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('71', null, 'H16.2', 'A1000', null, 'M35.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若与舍格伦综合征有关，应编码至M35.0+H19.3*', 'M35.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'H16.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('72', null, 'Z51.0', 'A1000', null, null, 'A0000', null, '无手术', 'B9000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确治疗方式，补充放疗相关操作', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'Z51.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('73', null, 'I85.9', 'A1000', null, 'K74.3', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若食管静脉曲张与原发性胆汁型肝硬化相关，建议编码至K74.3+I98.2*（原发性胆汁型肝硬化伴食管静脉曲张）', 'K74.3', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I85.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('74', null, 'I63.9', 'A1000', null, 'I66.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确病因，新增或调整编码至I63.5（大脑动脉狭窄脑梗死）', 'I66.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I63.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('75', null, 'O99.008', 'A1200', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议选择O99.0下具体扩展码，或选择性附加编码D50-D64说明贫血的类型或严重程度', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O99.008');
INSERT INTO `verif_code_rule_dict`
VALUES ('76', null, 'O99.500', 'A1200', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议选择O99.5下具体扩展码，或选择性附加编码J00-J99以说明疾病的具体情况', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O99.500');
INSERT INTO `verif_code_rule_dict`
VALUES ('77', null, 'O34.100x001', 'A1300', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：建议补充肿瘤部位编码D25-D26，用于妙思更具体的临床解剖细节', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O34.100x001');
INSERT INTO `verif_code_rule_dict`
VALUES ('78', null, 'Z37', 'A1100', null, 'O26.9', 'B1000', null, null, 'A0000', null, '', '不包括：O26.9的编码', null, null,
        null, null, '', '2000', '疑似错误', '提示：已分娩患者建议补充O26.9孕周作为附加编码', 'O26.9无', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'Z37');
INSERT INTO `verif_code_rule_dict`
VALUES ('79', null, 'C20', 'A1100', null, 'C16', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：同一解剖系统内，当存在两个及以上不同部位的肿瘤时，建议若不明确原发部位，应编码至该系统的交搭跨越肿瘤C26.8或C26.9；若为复合癌，应编码至C97', 'C16', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'C20');
INSERT INTO `verif_code_rule_dict`
VALUES ('80', null, 'C18', 'A1100', null, 'C17', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：同一解剖系统内，当存在两个及以上不同部位的肿瘤时，建议若不明确原发部位，应编码至该系统的交搭跨越肿瘤C26.8或C26.9；若为复合癌，应编码至C97', 'C17', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'C18');
INSERT INTO `verif_code_rule_dict`
VALUES ('81', null, 'C50.9', 'A1000', null, null, 'A0000', null, '有手术及操作', 'A9100', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：在已开展乳房的手术及操作时，应明确肿瘤具体发病部位。', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'C50.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('82', null, 'C11.9', 'A1000', null, null, 'A0000', null, '有手术及操作', 'A9100', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：在已开展鼻咽的手术及操作时，应明确肿瘤具体发病部位。', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'C11.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('83', null, 'E04.1', 'A1000', null, '4', 'C2000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '1000', '强制错误', '提示：囊肿/结节/肿物等患者入院病情不能为“4”', '入院病情为4', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'E04.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('84', null, 'I63.9', 'A1000', null, 'I65.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确颈动脉是否为脑梗死的责任血管，新增或调整编码至I63.2（入脑前动脉未特指的闭塞或狭窄引起的脑梗死）', 'I65.2', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I63.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('85', null, 'E04.1', 'A1000', null, 'E05.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：伴随并发症的疾病编码未被正确使用，应明确甲状腺是否伴有毒性，若有，应合并编码至E05.1（甲状腺毒症伴有毒性单个甲状腺结节）', 'E05.9', null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E04.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('86', null, 'K80.2', 'A1000', null, 'K83.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：伴随并发症的疾病编码未被正确使用，应合并编码至K80.1（胆囊结石伴有其他胆囊炎）', 'K83.1', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K80.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('87', null, 'K81.0', 'A1000', null, 'K80.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：若胆囊炎伴有胆石症，应合并编码至K80', 'K80.2', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'K81.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('88', null, 'K81.9', 'A1000', null, 'K80.5', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：伴随并发症的疾病编码未被正确使用，应合并编码至K80.4（胆管结石伴有胆囊炎）', 'K80.5', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K81.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('89', null, 'I27.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确肺心病性质，若为急性应编码至I26.0（肺栓塞提及急性肺源性心脏病）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I27.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('90', null, 'K92.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：建议明确上消化道出血的病因或部位，细化主要诊断编码', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'K92.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('91', null, 'K21.900x003', 'A1300', null, 'K20.x/K21.0', 'A2100', null, null, 'A0000', null, '', '', null, null,
        null, null, '', '1000', '强制错误', '提示：若伴有食管炎，应合并编码至K21.0（胃-食管反流性疾病伴有食管炎）', 'K20.x/K21.0', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K21.900x003');
INSERT INTO `verif_code_rule_dict`
VALUES ('92', null, 'C67.9', 'A1000', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已开展膀胱的手术及操作时，应明确肿瘤具体发病部位', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'C67.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('93', null, 'N13.2', 'A1000', null, 'N20.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若为同侧患者，建议合并编码至N13.2（肾盂积水伴有肾和输尿管结石梗阻）', 'N20.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N13.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('94', null, 'N48.9', 'A1000', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已开展阴茎手术及操作时，应明确肿物的具体性质，必要时调整主要诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N48.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('95', null, 'N13.2', 'A1000', null, 'N13.5', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若伴有肾积水且同侧患病，建议编码至N13.1（肾盂积水伴有输尿管狭窄）', 'N13.5', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N13.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('96', null, 'Q53.905', 'A1200', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已开展睾丸相关的手术及操作时，应明确睾丸的但双侧', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'Q53.905');
INSERT INTO `verif_code_rule_dict`
VALUES ('97', null, 'I63.9', 'A1000', null, 'I65.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确椎动脉是否为脑梗死的责任血管，调整编码至I63.2（入脑前动脉未特指的闭塞或狭窄引起的脑梗死）', 'I65.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I63.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('98', null, 'I63.9', 'A1000', null, 'I65.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确颈动脉是否为脑梗死的责任血管，调整编码至I63.2（入脑前动脉未特指的闭塞或狭窄引起的脑梗死）', 'I65.2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I63.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('99', null, 'I63.9', 'A1000', null, 'I66.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确大脑后动脉是否为脑梗死的责任血管，调整编码至I63.5（大脑动脉未特指的闭塞或狭窄引起的脑梗死）', 'I66.2', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I63.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('100', null, 'I63.9', 'A1000', null, 'I65.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：建议明确基底动脉是否为脑梗死的责任血管，调整编码至I63.2（入脑前动脉未特指的闭塞或狭窄引起的脑梗死）', 'I65.1', null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I63.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('101', null, 'I64.9', 'A1000', null, 'I66.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：建议明确大脑前动脉是否为脑梗死的责任血管，调整编码至I63.5（大脑动脉未特指的闭塞或狭窄引起的脑梗死）', 'I66.1', null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I64.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('102', null, 'I65', 'B2000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：存在多根入脑前血管的狭窄和闭塞，建议新增编码I65.3（多个和双侧入脑前动脉的闭塞和狭窄）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '多个I65存在');
INSERT INTO `verif_code_rule_dict`
VALUES ('103', null, 'I66', 'B2100', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：存在多根颅内血管的狭窄和闭塞，建议新增编码至I66.4（多个和双侧大脑动脉闭塞和狭窄）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '多个I66存在');
INSERT INTO `verif_code_rule_dict`
VALUES ('104', null, 'G45.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确疾病的病因或严重程度，选择对应的脑血管疾患作为主要诊断', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'G45.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('105', null, 'C67.9', 'A1000', null, 'C64.x', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：同一解剖系统内，当存在两个及以上不同部位的肿瘤时，建议若不明确原发部位，应编码至该系统的交搭跨越肿瘤C68.8或C68.9；若为复合癌，应编码至C97',
        'C64.x', null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'C67.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('106', null, 'I50.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：心功能分级为严重程度附加编码，建议选择心力衰竭或阶段性病因作为主要诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I50.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('107', null, 'I35.8', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若为风湿性，应编码至I06.-', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'I35.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('108', null, 'I34.8', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若为风湿性，应编码至I05.-', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'I34.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('109', null, 'N76', 'A1100', null, 'A05.02/A50.03/0502/5003', 'C1100', null, null, 'A0000', null, '', '', null,
        null, null, null, '', '2000', '疑似错误',
        '提示：若N76为流产及时并发症，建议编码至O03-O07共用亚目的0或5；若为过时并发症，应编码至O08.0，必要时该编码可作为附加编码进行补充说明', '流产病人', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N76');
INSERT INTO `verif_code_rule_dict`
VALUES ('110', null, 'O04', 'A1100', null, 'O26.9', 'B1000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：流产患者建议补充O26.9孕周作为附加编码', '无O26.9', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'O04');
INSERT INTO `verif_code_rule_dict`
VALUES ('111', null, 'R57.1', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1100', null, null, 'A0000', null, '', '',
        null, null, null, null, '', '2000', '疑似错误', '提示：若为流产（异位妊娠）过度出血导致，应编码至O08.1，必要时可补充O08.3以附加说明', '流产病人', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'R57.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('112', null, 'R77.8', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '', '',
        null, null, null, null, '', '1000', '强制错误', '提示：第十五为强烈优先章，若为产前检查异常建议编码至O28，必要时该编码可作为附加编码进行补充说明', '产科病人', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'R77.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('113', null, 'F31.9', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '', '',
        null, null, null, null, '', '1000', '强制错误', '提示：第十五章为强烈优先章，建议编码至O99.3，必要时改变吗可作为附加编码进行补充说明', '产科病人', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'F31.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('114', null, 'O82.9', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '', '',
        null, null, null, null, '', '1000', '强制错误', '提示：建议查看病历明确剖宫产的原因，编码至O82更特异的亚目编码', '产科病人', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O82.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('115', null, 'O82.9', 'A1000', null, '4', 'C2100', null, null, 'A0000', null, '', '入院病情不为死亡的', null, null, null,
        null, '', '1000', '强制错误', '提示：若产妇在院内生产，入院病情应为4', '入院病情为不为4', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'O82.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('116', null, 'O60.0', 'A1000', null, 'Z37', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：若患者分娩，建议编码至O60.3（早产不伴有自然临产）', 'Z37', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'O60.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('117', null, 'C15.9', 'A1000', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已开展食管的具体手术及操作时，应明确肿瘤的具体部位', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'C15.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('118', null, 'Z51.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若为恶性肿瘤的对症治疗，建议编码至Z51其他亚目', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'Z51.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('119', null, 'I35.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若为风湿性，应编码至I06.-', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'I35.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('120', null, 'I69.1', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：疾病的后遗症编码一般不作为主要诊断，应以本次治疗的主要临床表现为主要诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I69.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('121', null, 'S27', 'B2200', null, null, 'A0000', null, null, 'A0000', null, '', '包括多个S27的诊断编码', null, null,
        null, null, '', '2000', '疑似错误', '提示：存在多种胸内脏器损伤且无法区分重程度时，建议补充综合编码至S27.7（胸内多处器官损伤）', null, null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '多个S27存在');
INSERT INTO `verif_code_rule_dict`
VALUES ('122', null, 'O03', 'A1100', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '1000', '强制错误', '提示：流产患者建议补充O26.9孕周作为附加编码', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'O03');
INSERT INTO `verif_code_rule_dict`
VALUES ('123', null, 'O03', 'A1100', null, 'Z37', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：流产不应编码分娩结局', 'Z37', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'O03');
INSERT INTO `verif_code_rule_dict`
VALUES ('124', null, 'O03', 'A1100', null, '有新生儿体重', 'C6000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：有新生儿出生体重时，建议核对此编码使用的合理性', '有新生儿体重', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'O03');
INSERT INTO `verif_code_rule_dict`
VALUES ('125', null, 'O42.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：应明确胎膜早破的具体时间，编码至O42更特异的亚目编码', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'O42.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('126', null, 'M51.2', 'A1000', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：应明确手术适应症，建议调整编码至具体的并发症或伴随疾病M51.0;M51.1', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'M51.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('127', null, 'S90.9', 'A1000', null, 'S90.3', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：其他诊断中有更特异编码时，主要诊断应选择S90更特异的亚目编码', 'S90.3', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'S90.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('128', null, 'S90', 'A1100', null, 'S92/S82', 'A2200', null, null, 'A0000', null, '', '', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：主要诊断选择错误，其他诊断中存在比浅表损伤严重程度更高，对本次住院影响最大的疾病编码', 'S92/S82', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'S90');
INSERT INTO `verif_code_rule_dict`
VALUES ('129', null, 'O04.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：流产患者建议补充O26.9孕周作为附加编码', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'O04.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('130', null, 'E11.9', 'A1000', null, '无其他E码', 'B3000', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：建议明确治疗目的，若为单纯调糖，应编码至E11.6（2型糖尿病伴血糖控制不佳）', '无其他E码', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E11.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('131', null, 'H26.9', 'A1000', null, 'E', 'A1000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若与糖尿病有关，应编码至糖尿病的伴随疾病编码（E10-E14）.3+H28.0*', 'E码', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'H26.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('132', null, 'O80', 'A1100', null, 'O71/O70', 'A2200', null, null, 'A0000', null, '', '', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：当含有可分类至产科的其他诊断时，建议O80作为附加编码', 'O71/O70', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O80');
INSERT INTO `verif_code_rule_dict`
VALUES ('133', null, 'M17.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：主要诊断为特指的笼统表述，建议产看病历明确膝关节病的单双侧及病因，编码至M17更特异的亚目编码', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'M17.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('134', null, 'S32.0', 'A1000', null, 'M', 'A1000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确腰椎压缩性骨折的病因，若没有高能量损伤等外力因素，建议编码至M80（骨质疏松性骨折）', 'M存在', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'S32.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('135', null, 'O24.3', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：主要诊断为未特指的笼统表述，建议查看病历明确原有糖尿病的类型，编码至O24.0或O24.1或O24.2', null, null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O24.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('136', null, 'N83.1', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '', '',
        null, null, null, null, '', '1000', '强制错误', '提示：第十五章为强烈优先章，建议编码至O34.8，必要时该编码作为附加编码进行补充说明', '产科病人', null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N83.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('137', null, 'N90.9', 'A1000', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：在已开展外阴的手术及操作时，应明确肿物的具体性质，如有必要请重新选择主要诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N90.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('138', null, 'I69.3', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：疾病的后遗症编码一般不作为主要诊断，应以本次治疗的主要临床表现为主要诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I69.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('139', null, 'I50.9', 'A1000', null, 'P', 'A1000', null, null, 'A0000', null, '', '包含有P开头的诊断编码', null, null,
        null, null, '', '1000', '强制错误', '提示：应明确起病时期，若起源于围生期，应编码至P29.4（新生儿短暂性心肌缺血）', '新生儿P码', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I50.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('140', null, 'S29.9', 'A1000', null, 'S20.0-S29.8', 'A2300', null, null, 'A0000', null, '', '', null, null,
        null, null, '主要诊断', '1000', '强制错误', '提示：其他诊断中存在更特异的编码，主要诊断应选择至S20.0-S29.8更特异的亚目编码', 'S20.0-S29.8存在', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'S29.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('141', null, 'R42.x', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：头晕（眩晕）原则上不应作为主要诊断，建议明确病因，如有必要重新选择诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'R42.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('142', null, 'J18.0', 'A1000', null, 'A49.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：应明确病因，若与葡萄球菌感染有关，应编码至J15.2（葡萄球菌性肺炎）', 'A49.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J18.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('143', null, 'K56.7', 'A1000', null, 'K56.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：其他诊断中有更特异的编码时，主要诊断应选择K56更特异的亚目编码', 'K56.2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K56.7');
INSERT INTO `verif_code_rule_dict`
VALUES ('144', null, 'S00.9', 'A1000', null, 'S00.8', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：其他诊断中有更特异编码时，主要诊断应选择S00更特异的亚目编码', 'S00.8', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'S00.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('145', null, 'R05.x', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：咳嗽原则上不应该作为主要诊断，建议明确病因，如有必要请重新选择诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'R05.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('146', null, 'J18', 'A1100', null, 'B34.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若与腺病毒感染有关，应编码至J121.0（腺病毒肺炎）', 'B34.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J18');
INSERT INTO `verif_code_rule_dict`
VALUES ('147', null, 'K56.7', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若为手术导致，建议编码至K91.3（手术后肠梗阻）', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'K56.7');
INSERT INTO `verif_code_rule_dict`
VALUES ('148', null, 'Z34', 'A1100', null, 'O', 'A1000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：在有明确的产科并发症时，建议优先选择疾病诊断作为主诊', 'O存在', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'Z34');
INSERT INTO `verif_code_rule_dict`
VALUES ('149', null, 'J04.0', 'A1000', null, 'J38.6', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议合并编码至J05.0（急性梗阻性喉炎【哮吼】）', 'J38.6', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J04.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('150', null, 'I60.9', 'A1000', null, 'P', 'A1000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：应明确病因，若非创伤性，应编码至P10.3或P52.5', '新生儿P码', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'I60.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('151', null, 'J40', 'A1100', null, '15', 'C5000', null, null, 'A0000', null, '', '病人年龄为15岁以下', null, null, null,
        null, '', '1000', '强制错误', '提示：15岁以下儿童一般应编码至J20（急性支气管炎）', '15岁以下', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J40');
INSERT INTO `verif_code_rule_dict`
VALUES ('152', null, 'O21.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议明确妊娠剧吐的时期，编码至O21.0或O21.1', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'O21.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('153', null, 'Z37', 'A1100', null, 'O26.9', 'B1000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：已分娩患者建议补充O26.9孕周作为附加编码', 'O26.9无', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'Z37');
INSERT INTO `verif_code_rule_dict`
VALUES ('154', null, 'I27.9', 'A1000', null, '4', 'C2000', null, null, 'A0000', null, '', '入院病情为死亡的', null, null, null,
        null, '', '1000', '强制错误', '提示：慢性病患者入院病情不能为“4”', '入院病情为4', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'I27.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('155', null, 'C78.7', 'A1000', null, '4', 'C2000', null, null, 'A0000', null, '', '入院病情为死亡的', null, null, null,
        null, '', '1000', '强制错误', '提示：肿瘤患者的入院病情不能为“4”', '入院病情为4', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'C78.7');
INSERT INTO `verif_code_rule_dict`
VALUES ('156', null, 'I10.x', 'A1000', null, '4', 'C2000', null, null, 'A0000', null, '', '入院病情为死亡的', null, null, null,
        null, '', '1000', '强制错误', '提示：慢性病患者入院病情不能为“4”', '入院病情为4', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'I10.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('157', null, 'R16.0', 'A1000', null, 'R16.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：应合并编码至R16.2（肝脾大）', 'R16.1', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'R16.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('158', null, 'E78.0', 'A1000', null, 'E78.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：修正编码为E78.2（混合性高脂血症）', 'E78.1', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'E78.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('159', null, 'J18.0', 'A1000', null, '新生儿', 'C1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确发病时期，若起源于围生期，建议编码P23（先天性肺炎）或P24（新生儿吸入综合症），若为后天性可不做修改', '新生儿', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J18.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('160', null, 'I61.0', 'A1000', null, 'S', 'A1000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若与损伤有关，建议修正编码为S06.8（创伤性颅内出血）', 'S存在', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I61.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('161', null, 'P', 'A2000', null, 'O', 'A1000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '1000', '强制错误', '提示：新生儿疾患不应与母亲同病历，应新建新生儿病例', 'O存在', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'P');
INSERT INTO `verif_code_rule_dict`
VALUES ('162', null, 'T81.4', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1000', null, null, 'A0000', null, '', '',
        null, null, null, null, '', '1000', '强制错误', '提示：若操作并发症发生在产褥期，建议编码至O90（产褥期并发症）', '产科病人', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'T81.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('163', null, 'L89.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：主要诊断为未特指的笼统表述，建议查看病历明确原有褥疮的分期，编码至L89更特异的亚目编码', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'L89.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('164', null, 'O71.4', 'A1000', null, 'O70.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：在伴有会阴裂伤时，应合并编码至O70.-', 'O70.9', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'O71.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('165', null, 'T92.1', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：疾病的后遗症编码一般不作为主要诊断，应以本次治疗的主要临床表现为主要诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'T92.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('166', null, 'P59.9', 'A1000', null, 'P07.3', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：应明确病因，若与早产有关，应编码至P59.0（与早产有关的新生儿黄疸）', 'P07.3', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'P59.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('167', null, 'J06.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确上呼吸道感染的原因，若为流感引起，建议重新选择', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'J06.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('168', null, 'R56', 'A1100', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：建议明确病因，以导致惊厥的病因为主诊', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'R56');
INSERT INTO `verif_code_rule_dict`
VALUES ('169', null, 'K92.2', 'A1000', null, 'K22.6', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：在已有明确出血的部位或性质时，建议省略编码K92.2（上消化道出血）', 'K22.6', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K92.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('170', null, 'E11.4', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议明确糖尿病的具体分型，应编码至更特异的糖尿病并发症E11.4（非胰岛素依赖型糖尿病伴有神经的并发症）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E11.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('171', null, 'Z51', 'A1100', null, 'Z85或原发肿瘤', 'B4100', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：建议补充肿瘤的原发情况，若原发肿瘤已被切除（根治），应补充Z85（恶性肿瘤个人史）或肿瘤术后状态', 'Z85或原发肿瘤', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'Z51');
INSERT INTO `verif_code_rule_dict`
VALUES ('172', null, '不是国家临床版的编码/医保版的编码', 'C1000', null, null, 'A0000', null, null, 'A0000', null, '',
        '诊断编码不在国家版和医保版编码范围内', null, null, null, null, '', '1000', '强制错误', '提示：该疾病编码不标准，请规范填写编码', null, null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '不是国家临床版的编码/医保版的编码');
INSERT INTO `verif_code_rule_dict`
VALUES ('173', null, 'O82.0', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议明确剖宫产适应症，如有必要重新选择', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'O82.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('174', null, 'N70.1/Z30.2', 'C2000', null, null, 'A0000', null, '66.39', 'A2000', null, '', '', null, null,
        null, null, '', '2000', '疑似错误', '提示：应明确开展输卵管闭合术的目的，病补充相关适应症N70.1(输卵管积水）或Z30.2（绝育）', null, null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '无N70.1或Z30.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('175', null, 'N72.x', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：第十五章为强烈优先章，建议编码至O23.5或O75.3或O85或O86，必要时该编码可作为附加编码进行补充说明', null, null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N72.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('176', null, 'O26.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：O26.9不应作为主要诊断', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'O26.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('177', null, '', 'A0000', null, null, 'A0000', null, '54.49', 'A2000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：应明确是否存在与腹膜粘连的相关诊断，若存在请补充；若为腔镜下手术，建议编码至54.51（腹腔镜下腹膜粘连松解术）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '');
INSERT INTO `verif_code_rule_dict`
VALUES ('178', null, 'I27.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：建议核对病历明确慢性肺心病的病因，若由慢性阻塞性肺病导致，建议优先以治疗动态（急性）疾病的copd为主要诊断', null, null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I27.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('179', null, '*编码', 'C3000', null, null, 'A0000', null, null, 'A0000', null, '', '包含有带*的诊断编码', null, null, null,
        null, '', '1000', '强制错误', '星号编码不能单独填写在出院诊断编码', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', '*编码');
INSERT INTO `verif_code_rule_dict`
VALUES ('180', null, 'E13', 'A1100', null, 'E11', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：糖尿病的不同类型不能同时存在', 'E11', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'E13');
INSERT INTO `verif_code_rule_dict`
VALUES ('181', null, 'D64.900x005', 'A1300', null, 'N18.8', 'A1200', null, null, 'A0000', null, '', '', null, null,
        null, null, '', '1000', '强制错误', '提示：慢性肾脏病（非终末期）伴有贫血时，应编码至N18.810+D63.8*（慢性肾脏病贫血）', 'N18.8', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D64.900x005');
INSERT INTO `verif_code_rule_dict`
VALUES ('182', null, 'J96.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：建议明确病因，呼吸衰竭一般不应作为主要诊断，如有必要请重新选择', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J96.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('184', null, 'I09.9', 'A1000', null, 'I05', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：建议明确瓣膜病变的部位和性质，选择更特异的编码作为主要诊断', 'I05', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I09.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('185', null, 'M06.9', 'A1000', null, 'M35.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：存在多种结缔组织疾患，建议增加编码至M35.1（重叠综合征）', 'M35.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'M06.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('186', null, 'J94.8', 'A1000', null, 'A16.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：应明确病因，若与结核相关，应编码至结核性胸腔积液', 'A16.2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J94.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('187', null, '病理形态学编码', 'C4000', null, '无肿瘤编码', 'B4000', null, null, 'A0000', null, '', '存在肿瘤形态学编码', null, null,
        null, null, '', '1000', '强制错误', '提示：肿瘤（良性）形态学编码，无固定搭配的肿瘤部位编码', '无肿瘤编码', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '病理形态学编码');
INSERT INTO `verif_code_rule_dict`
VALUES ('188', null, 'R68.8', 'A1000', null, '4', 'C3000', null, null, 'A0000', null, '', '入院病情为死亡的', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：死亡患者主要诊断入院病情一般不能为“4”', '死亡', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'R68.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('189', null, 'K40.9', 'A1000', null, '14', 'C4000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：儿童一般为斜疝，建议编码至腹股沟斜疝', '儿童', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'K40.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('190', null, 'I69.3', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '入院病情为死亡的', null, null, null,
        null, '', '1000', '强制错误', '提示：后遗症患者入院病情不能为“4”', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'I69.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('191', null, 'N13.0/N13.1/N13.2/N13.3/N13.4/N13.5', 'B3000', null, 'N39.0', 'A1200', null, null, 'A0000', null,
        '', '', null, null, null, null, '', '2000', '疑似错误', '提示：若梗阻性尿路病伴有感染，建议修正编码为N13.6（肾积脓）', 'N39.0', null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N13.0/1/2/3/4/5');
INSERT INTO `verif_code_rule_dict`
VALUES ('192', null, 'O72.0', 'A1000', null, 'O04', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议核对病历明确入院目的，分娩以及产褥期的情况不能与流产同时存在', 'O04', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O72.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('193', null, 'I44/I45/I46/I47/I48/I49', 'C5000', null, null, 'A0000', null, '37.78', 'A2000', null, '', '',
        null, null, null, null, '', '2000', '疑似错误', '提示：请明确起搏器置入的操作适应症，建议补充编码I44-I49（严重的心率失常）', null, null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '无I44/I45/I46/I47/I48/I49');
INSERT INTO `verif_code_rule_dict`
VALUES ('194', null, 'C78.7', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：有明确的继发肿瘤，建议补充肿瘤的原发情况（若广泛转移，建议补充C79.9或C80）；若原发肿瘤已被切除（根治）或无法进一步获得更多细节，应补充Z85或C80规范表达',
        null, null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'C78.7');
INSERT INTO `verif_code_rule_dict`
VALUES ('195', null, 'O32.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若O32.2进入产程后依然存在，需转换编码为O64.4（肩先露引起的梗阻性分娩）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'O32.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('196', null, 'K40.2', 'A1000', null, 'K56.7', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：若伴有肠梗阻，建议编码至K40.0（双侧腹股沟疝，伴有梗阻，不伴有坏疽）', 'K56.7', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K40.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('197', null, 'K65.9', 'A1000', null, 'K35', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：伴随并发症疾病编码未被正确使用，建议合并编码至K35.9（阑尾炎伴腹膜炎）', 'K35', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K65.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('198', null, 'R64', 'A1100', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：若为恶性的恶病质，编码C80即可，无需编码R64', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'R64');
INSERT INTO `verif_code_rule_dict`
VALUES ('199', null, 'D62.x', 'A1000', null, 'A05.02/A50.03/0502/5003', 'C1100', null, null, 'A0000', null, '', '',
        null, null, null, null, '', '1000', '强制错误', '提示：若D62为流产、异位妊娠和葡萄胎妊娠后并发症，建议i巴拿马至O08.1，必要时该编码可作为附加编码进行补充说明',
        '流产病人', null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'D62.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('200', null, 'K65.0', 'A1000', null, 'K35', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：伴随并发症的疾病编码未被正确使用，建议合并编码至K35.0（急性阑尾炎伴有弥漫性腹膜炎）', 'K35', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K65.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('201', null, 'J33.9', 'A1000', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已开展鼻的手术及操作时，应明确鼻息肉的部位，编码至J33更特异的亚目编码', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J33.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('202', null, 'T92.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：疾病的后遗症编码一般不作为主要诊断，应以本次治疗的主要临床表现为主要诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'T92.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('203', null, 'N20', 'A1100', null, 'N39.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若梗阻性尿路病伴有感染，建议修正编码为N13.6（肾积脓）', 'N39.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N20');
INSERT INTO `verif_code_rule_dict`
VALUES ('204', null, 'I12.0', 'A1000', null, 'I11.9', 'A1200', null, 'I50.9', 'A2000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议合并编码至I13.2（高血压心脏和肾脏同时伴有（充血性）心力衰竭和肾衰竭', 'I11.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I12.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('205', null, 'B08.5', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确病因，若由肠道病毒感染引起，应补充相应病原体编码B34.1（肠道病毒）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'B08.5');
INSERT INTO `verif_code_rule_dict`
VALUES ('206', null, 'K76.0', 'A1000', null, 'K70.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：应明确病因，若脂肪肝与酒精性疾病相关，应编码至K70.0（酒精性脂肪肝）', 'K70.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'K76.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('207', null, 'R04', 'A1100', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null, '',
        '2000', '疑似错误', '提示：建议明确鼻出血的病因或选择更严重的疾病诊断', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'R04');
INSERT INTO `verif_code_rule_dict`
VALUES ('208', null, 'N94.8', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '病人性别为男性', null, null, null,
        null, '', '1000', '强制错误', '提示：若患者为男性，建议修改编码至K65.0（男性盆腔炎）', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N94.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('209', null, 'R10.4', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：腹痛一般不应作为主要诊断，建议明确病因，如有必要请重新选择主诊', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'R10.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('210', null, 'E05.9', 'A1000', null, 'E04.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议修正编码为E05.2（甲状腺毒症伴有毒性多结节状腺肿）', 'E04.2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E05.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('211', null, 'E05.9', 'A1000', null, 'E04.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议修正编码为E05.1(甲状腺毒症伴有毒性单个甲状腺结节）', 'E04.1', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E05.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('212', null, 'K22.3', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：应明确病因，若与损伤有关，建议编码至S27.8（食管异物穿孔）', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'K22.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('213', null, 'R31.x', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：建议明确血尿的病因或具体伴随疾病，如有必要重新选择主诊', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'R31.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('214', null, 'O36.4', 'A1000', null, 'O04', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：建议核对病历明确入院目的，并以流产作为主要诊断', 'O04', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'O36.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('215', null, 'G93.8', 'A1000', null, 'S', 'A1000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：若由外伤引起，建议编码至S06.8（创伤性颅内积气）', 'S存在', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'G93.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('216', null, 'R33.x', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：建议明确尿潴留的病因，如有必要重新选择', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'R33.x');
INSERT INTO `verif_code_rule_dict`
VALUES ('217', null, 'R40.2', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：建议明确昏迷的病因，如有必要重新选择', null, null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'R40.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('218', null, 'I25.103', 'A1200', null, null, 'A0000', null, null, 'A0000', null, '', '入院病情为死亡的', null, null,
        null, null, '', '1000', '强制错误', '提示：慢性病患者入院病情不能为“4”', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'I25.103');
INSERT INTO `verif_code_rule_dict`
VALUES ('219', null, 'H40.9', 'A1000', null, 'H40.5', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：其他诊断中有更特异的编码时，主要诊断应选择H40更特异的亚目编码', 'H40.5', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'H40.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('220', null, 'H11.9', 'A1000', null, 'H11.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '主要诊断', '1000', '强制错误', '提示：其他诊断中有更特异的编码时，主要诊断应选择H10.0-和1.8更特异的亚目编码', 'H11.0', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'H11.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('221', null, 'H11.9', 'A1000', null, null, 'A0000', null, '有手术', 'A9000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：在已开展结膜的手术及操作时，建议明确具体的疾病性质，避免潜在的分组差异', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'H11.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('222', null, 'H35.8', 'A1000', null, 'E10/E11/E12/E13/E14', 'A2200', null, null, 'A0000', null, '', '', null,
        null, null, null, '', '2000', '疑似错误', '提示：应明确病因，若与糖尿病有关，应编码至糖尿病的伴随疾病编码（E10-E14）.3+H36.0*',
        'E10/E11/E12/E13/E14', null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'H35.8');
INSERT INTO `verif_code_rule_dict`
VALUES ('223', null, 'I10', 'A1100', null, 'I50', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若心力衰竭若与高血压有关，建议编码至I11.0（高血压心脏病伴有（充血性）心力衰竭）', 'I50', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('224', null, 'I10', 'A1100', null, 'I51.4', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若未特指的心肌炎与高血压有关，建议编码至I11.9（高血压心脏病伴有充血性）心力衰竭）', 'I51.4', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('225', null, 'I10', 'A1100', null, 'I51.5', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若心肌变形与高血压有关，建议编码至I11.9（高血压心脏病伴有充血性）心力衰竭）', 'I51.5', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('226', null, 'I10', 'A1100', null, 'I51.6', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若未特指的心血管疾病与高血压有关，建议编码至I11.9（高血压心脏病伴有充血性）心力衰竭）', 'I51.6', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('227', null, 'I10', 'A1100', null, 'I51.7', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若未特指的心脏肥大与高血压有关，建议编码至I11.9（高血压心脏病伴有充血性）心力衰竭）', 'I51.7', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('228', null, 'I10', 'A1100', null, 'I51.8', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若其他不明确的心脏病与高血压有关，建议编码至I11.9（高血压心脏病伴有充血性）心力衰竭）', 'I51.8', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('229', null, 'I10', 'A1100', null, 'I51.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若未特指的心脏病与高血压有关，建议编码至I11.9（高血压心脏病伴有充血性）心力衰竭）', 'I51.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('230', null, 'I10', 'A1100', null, 'N00/N01/N02/N03/N04/N05/N06/N07', 'A2200', null, null, 'A0000', null, '',
        '', null, null, null, null, '', '2000', '疑似错误', '提示：若肾小球疾病与高血压有关，建议编码至I12.9（高血压肾脏病不伴有肾衰竭）',
        'N00/N01/N02/N03/N04/N05/N06/N07', null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40',
        'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('231', null, 'I10', 'A1100', null, 'N26', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若未特指的肾痉挛与高血压有关，建议编码至I12.9（高血压肾脏病不伴有肾衰竭）', 'N26', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('232', null, 'I10', 'A1100', null, 'N18.1/N18.2/N18.3', 'A2100', null, null, 'A0000', null, '', '', null, null,
        null, null, '', '2000', '疑似错误', '提示：若慢性肾脏病，1-3期与高血压有关，建议编码至I12.9（高血压肾脏病不伴有肾衰竭）', 'N18.1/N18.2/N18.3', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('233', null, 'I10', 'A1100', null, 'N18.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若未特指的慢性肾病（除外慢性尿毒症NOS）与高血压有关，建议编码至I12.9（高血压肾脏病不伴有肾衰竭）', 'N18.9', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('234', null, 'I10', 'A1100', null, 'N18.4/N18.5', 'A2100', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：若慢性肾脏疾病，4-5期与高血压有关，建议编码至I12.0（高血压肾脏病伴有肾衰竭）', 'N18.4/N18.5', null, '1000', null,
        null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('235', null, 'I10', 'A1100', null, 'N18.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若未特指的慢性肾病（仅限慢性尿毒症NOS）与高血压有关，建议编码至I12.0（高血压肾脏病伴有肾衰竭）', 'N18.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('236', null, 'I10', 'A1100', null, 'N19', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：若未特指的肾衰竭与高血压有关，建议编码至I12.0（高血压肾脏病伴有肾衰竭）', 'N19', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I10');
INSERT INTO `verif_code_rule_dict`
VALUES ('237', null, 'I11.0', 'A1000', null, 'I12.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：若高血压心脏病伴有（充血性）心力衰竭同时伴有高血压肾脏病伴有肾衰竭，建议编码至I13.2(高血压心脏和肾脏病同时伴有（充血性）心力衰竭和肾衰竭)',
        'I12.0', null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I11.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('238', null, 'I11.0', 'A1000', null, 'I12.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：若高血压心脏病伴有（充血性）心力衰竭同时伴有高血压肾脏病不伴有肾衰竭，建议编码至I13.0(高血压心脏和肾脏病伴有（充血性）心力衰竭)', 'I12.9',
        null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I11.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('239', null, 'I11.9', 'A1000', null, 'I12.0', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：若高血压心脏病部伴有（充血性）心力衰竭同时伴有高血压肾脏病伴有肾衰竭，建议编码至I13.1(高血压心脏和肾脏病伴有肾衰竭)', 'I12.0', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I11.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('240', null, 'I11.9', 'A1000', null, 'I12.9', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：若高血压心脏病部伴有（充血性）心力衰竭同时伴有高血压肾脏病不伴有肾衰竭，建议编码至I13.9(未特指的高血压心脏和肾脏病)', 'I12.9', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I11.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('241', null, 'I20.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '2000', '疑似错误', '提示：I20.9一般情况下不应作为填报诊断，建议明确分型。', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'I20.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('242', null, 'I24.9', 'A1000', null, 'I21/I20.0', 'B5000', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '2000', '疑似错误', '提示：I24.9一般青霞不应作为填报诊断，建议明确是否为急性心肌梗死（I21）或不稳定型心绞痛（I20.0）。', 'I21/I20.0不存在', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I24.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('243', null, 'I51.9', 'A1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误',
        '提示：心功能NYHA分级（I51.9、I50.9）和急性心肌梗死的Killip 分级（I51.9、I50.9）只能作为心力衰竭及急性心肌梗死的附加 编码，不允许作为主要诊断填报。', null, null, '1000',
        null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'I51.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('244', null, 'J04.0', 'A1000', null, 'J02', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议合并编码至J06（急性咽喉炎）', 'J02', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'J04.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('245', null, 'J35.1', 'A1000', null, 'J35.2', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议合并编码至J35.3（扁桃体肥大伴有腺样体肥大）', 'J35.2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J35.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('246', null, 'J44.8-J44.9', 'B3100', null, 'J12/J13/J14/J15/J16/J17/J18/J20/J21/J22', 'A2200', null, null,
        'A0000', null, '', '', null, null, null, null, '', '1000', '强制错误', '提示：建议合并编码至J44.0（慢性阻塞性肺疾病伴有急性下呼吸道感染）',
        'J12/J13/J14/J15/J16/J17/J18/J20/J21/J22', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'J44.8-J44.9');
INSERT INTO `verif_code_rule_dict`
VALUES ('247', null, 'J30.1/J30.2/J30.3/J30.4', 'B3200', null, 'J45.9', 'A1200', null, null, 'A0000', null, '', '',
        null, null, null, null, '', '1000', '强制错误', '提示：建议合并编码至J45.0（主要为变应性哮喘）', 'J45.9', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'J30.1-J30.4');
INSERT INTO `verif_code_rule_dict`
VALUES ('248', null, 'J85.2', 'A1000', null, 'J18', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议合并编码至J85.1（肺脓肿伴有肺炎）', 'J18', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'J85.2');
INSERT INTO `verif_code_rule_dict`
VALUES ('249', null, 'N13.3', 'A1000', null, 'N20.0/N20.1/N20.2', 'A2100', null, null, 'A0000', null, '', '', null,
        null, null, null, '', '1000', '强制错误', '提示：若肾和输尿管结石伴有肾盂积水，建议合并至N13.2(肾盂积水伴有肾和 输尿管结石梗阻)', 'N20.0/1/2', null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N13.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('250', null, 'N13.3', 'A1000', null, 'N13.504', 'A1300', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议合并编码至N13.1（肾盂积水伴有输尿管狭窄）', 'N13.504', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N13.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('251', null, 'N13.3', 'A1000', null, 'N13.500x009', 'A1300', null, null, 'A0000', null, '', '', null, null,
        null, null, '', '1000', '强制错误', '提示：建议合并编码至N13.0（肾盂积水伴有输尿管肾盂连接处梗阻）', 'N13.500x009', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N13.3');
INSERT INTO `verif_code_rule_dict`
VALUES ('252', null, 'N11.1', 'A1000', null, 'N20.0/N20.1/N20.2', 'A2100', null, null, 'A0000', null, '', '', null,
        null, null, null, '', '1000', '强制错误', '提示：建议合并编码至N20.9（结石性肾盂肾炎）', 'N20.0/1/2', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N11.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('253', null, 'N20.0', 'A1000', null, 'N20.1', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议合并编码至N20.2（肾结石伴有输尿管结石）', 'N20.1', null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'N20.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('254', null, 'N21.0', 'A1000', null, 'N30', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议合并编码至N21.0（膀胱结石）', 'N30', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'N21.0');
INSERT INTO `verif_code_rule_dict`
VALUES ('255', null, 'N21.1', 'A1000', null, 'N34', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议合并编码至N21.1（尿道结石）', 'N34', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'N21.1');
INSERT INTO `verif_code_rule_dict`
VALUES ('256', null, 'N72', 'A1100', null, 'N86', 'A1100', null, null, 'A0000', null, '', '', null, null, null, null,
        '', '1000', '强制错误', '提示：建议合并编码至N72（宫颈炎性疾病）', 'N86', null, '1000', null, null, '2023-04-28 01:21:40', null,
        '2023-04-28 01:21:40', 'N72');
INSERT INTO `verif_code_rule_dict`
VALUES ('257', null, 'N83.6', 'A1000', null, 'N89.7', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议合并编码至N89.7（阴道积血）', 'N89.7', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'N83.6');
INSERT INTO `verif_code_rule_dict`
VALUES ('258', null, 'N83.6', 'A1000', null, 'N85.7', 'A1200', null, null, 'A0000', null, '', '', null, null, null,
        null, '', '1000', '强制错误', '提示：建议合并编码至N85.7（子宫积血）', 'N85.7', null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'N83.6');
INSERT INTO `verif_code_rule_dict`
VALUES ('259', null, '入院病情为4', 'D1000', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '2000', '疑似错误', '提示：原则上“入院病情”为“4”的诊断不应作为主要诊断。', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', '入院病情为4');
INSERT INTO `verif_code_rule_dict`
VALUES ('260', null, 'Z80-Z99', 'B3300', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null, null, null,
        '主要诊断', '1000', '强制错误', '提示：家族和个人史（Z80-Z99）不应作为主要诊断', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', 'Z80-Z99');
INSERT INTO `verif_code_rule_dict`
VALUES ('261', null, '**术后', 'C3100', null, null, 'A0000', null, null, 'A0000', null, '', '包含**术后的诊断名称或编码', null, null,
        null, null, '主要诊断', '1000', '强制错误', '提示：**术后不应作为主要诊断', null, null, '1000', null, null, '2023-04-28 01:21:40',
        null, '2023-04-28 01:21:40', '**术后');
INSERT INTO `verif_code_rule_dict`
VALUES ('262', null, 'I27.900/I25.103/I49.900/I67.800x004/E14.900x001/I24.901', 'D2000', null, null, 'A0000', null,
        null, 'A0000', null, '', '判断诊断编码在国家临床版里', null, null, null, null, '主要诊断', '1000', '强制错误', '提示：“大帽子诊断”一般不作为主要诊断',
        null, null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40',
        'I27.900/I25.103/I49.900/I67.800x004/E14.900x001/I24.901(国家临床版）');
INSERT INTO `verif_code_rule_dict`
VALUES ('263', null, 'B90,B91,B92,B94', 'B3400', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null,
        null, null, '主要诊断', '1000', '强制错误', '提示：传染病和寄生虫病的后遗症（B90-B94）是类目A00-B89中疾病的后遗症，一般情况下不能作为主要编码填报。', null, null,
        '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'B90,B91,B92,B94');
INSERT INTO `verif_code_rule_dict`
VALUES ('264', null, 'B95,B96,B97,B98', 'B3400', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null,
        null, null, '主要诊断', '1000', '强制错误', '提示：细菌、病毒和其他传染性病原体（B95-B98）不允许作为主要编码。当需要标明分类于他处疾病中的传染性病原体时，可以作为附加编码填报。',
        null, null, '1000', null, null, '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'B95,B96,B97,B98');
INSERT INTO `verif_code_rule_dict`
VALUES ('265', null, 'E10/E11/E12/E13/E14', 'B3500', null, null, 'A0000', null, null, 'A0000', null, '', '', null, null,
        null, null, '', '1000', '强制错误', '提示：糖尿病伴有并发症（亚目.0-.8）和糖尿病不伴有并发症（亚目.9）不允许同时填报', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', 'E10/11/12/13/14.0-8和9');
INSERT INTO `verif_code_rule_dict`
VALUES ('266', null, '非诊断码清单（医保转码后）', 'D3000', null, null, 'A0000', null, null, 'A0000', null, '', '判断诊断编码在国家医保版里，',
        null, null, null, null, '主要诊断', '1000', '强制错误', '提示：此编码为非诊断码，原则上不应作为主要诊断', null, null, '1000', null, null,
        '2023-04-28 01:21:40', null, '2023-04-28 01:21:40', '非诊断码清单（医保转码后）');