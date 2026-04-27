/**   属性配置信息表 */
CREATE TABLE `attr_spec`
(
    `ATTR_ID`              decimal(16, 0)                  NOT NULL COMMENT ' 记录属性的主键 ',
    `BUSI_TYPE_ID`         decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录业务大类主键 ',
    `PAR_ATTR_ID`          decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录父级属性的标识 ',
    `ATTR_NBR`             varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 记录属性编码 ',
    `ATTR_NAME`            varchar(250) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT ' 记录属性名称 ',
    `ATTR_DESC`            varchar(2000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT ' 记录属性备注 ',
    `DEFAULT_VALUE`        varchar(30) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 记录属性规格默认取值 ',
    `VALUE_FROM`           varchar(30) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 记录属性规格取值范围之最小值 ',
    `VALUE_TO`             varchar(250) COLLATE utf8mb4_bin         DEFAULT NULL,
    `IS_UNIQUE`            decimal(2, 0)                            DEFAULT NULL COMMENT ' 记录属性值在业务对象实例中唯一。ATTR_NBR=SYS-0001 ',
    `IS_NULLABLE`          decimal(2, 0)                            DEFAULT NULL COMMENT ' 记录是否可空 ',
    `ATTR_VALUE_DATA_TYPE` varchar(4) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT ' 记录属性值数据类型。ATTR_NBR=SYS-0002 ',
    `IS_DANY_ATTR`         decimal(2, 0)                            DEFAULT NULL COMMENT ' 记录是否动态属性，动态属性在横表，静态属性在纵表。ATTR_NBR=SYS-0001 ',
    `ATTR_VALUE_TYPE`      varchar(4) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT ' 记录属性值类型.ATTR_NBR=SYS-0003 ',
    `ATTR_FORMAT`          varchar(2000) COLLATE utf8mb4_bin        DEFAULT NULL,
    `ATTR_LENGTH`          decimal(9, 0)                            DEFAULT NULL COMMENT ' 记录属性规格值长度 ',
    `STATUS_CD`            varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000 ' COMMENT ' 记录状态。ATTR_NBR=SYS-0004 ',
    `CREATE_STAFF`         decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录创建的员工 ',
    `UPDATE_STAFF`         decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录修改的员工 ',
    `CREATE_DATE`          datetime                                 DEFAULT NULL COMMENT ' 记录创建的时间 ',
    `STATUS_DATE`          datetime                                 DEFAULT NULL COMMENT ' 记录状态修改的时间 ',
    `UPDATE_DATE`          datetime                                 DEFAULT NULL COMMENT ' 记录修改的时间 ',
    `REMARK`               varchar(2000) COLLATE utf8mb4_bin        DEFAULT NULL COMMENT ' 备注信息 ',
    `UNIT_CD`              decimal(2, 0)                            DEFAULT NULL COMMENT ' 属性的单位 ',
    `EXT_ATTR_ID`          varchar(32) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 外部属性标识 ',
    `GRP_ATTR_NBR`         varchar(30) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 第二种外部属性标识 ',
    `FORMAT_MSG`           varchar(250) COLLATE utf8mb4_bin         DEFAULT NULL,
    `HAS_LINK_CTRL`        varchar(1) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT ' 本属性的属性值是否会联动其他属性（ATTR_VALUE_REL中的Z端有值）, 1
    表示存在；
    0或空表示不存在
    ',
    `PRIV_CODE`            varchar(30) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 控制属性可改的特定权限控制，如果配置为非空，标识属性的变化要求员工有对应权限，否则不允许修改 ',
    `BUSI_OBJ_NBR`         varchar(30) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 控制属性值要求在特殊数据维度范围，如果配置为非空，表示所选择的属性值必须在员工对应权限数据维度范围，否则不允许设置 ',
    `SHOW_FLAG`            decimal(2, 0)                            DEFAULT NULL COMMENT ' 前台是否显示，ATTR_NBR=SYS-0001 ',
    `MOD_FLAG`             decimal(2, 0)                            DEFAULT NULL COMMENT ' 前台是否可修改，ATTR_NBR=SYS-0001 ',
    PRIMARY KEY (`ATTR_ID`),
    KEY                    `PK_ATTR_NBR` (`ATTR_NBR`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='属性配置信息表';


/**   属性取值范围表 */

CREATE TABLE `attr_value`
(
    `ATTR_VALUE_ID`      decimal(16, 0)                   NOT NULL COMMENT ' 记录属性值的主键 ',
    `ATTR_ID`            decimal(16, 0)                   NOT NULL COMMENT ' 记录业务对象属性规格业务编码 ',
    `ATTR_VALUE_NAME`    varchar(250) COLLATE utf8mb4_bin          DEFAULT NULL,
    `ATTR_VALUE_DESC`    varchar(250) COLLATE utf8mb4_bin NOT NULL,
    `CREATE_DATE`        datetime                                  DEFAULT NULL COMMENT ' 记录的创建时间 ',
    `STATUS_DATE`        datetime                                  DEFAULT NULL COMMENT ' 状态修改的时间 ',
    `ATTR_VALUE`         varchar(500) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 记录属性值。',
    `STATUS_CD`          varchar(10) COLLATE utf8mb4_bin  NOT NULL DEFAULT '1000 ' COMMENT ' 记录状态 ',
    `UPDATE_DATE`        datetime                                  DEFAULT NULL COMMENT ' 记录的修改时间 ',
    `CREATE_STAFF`       decimal(16, 0)                            DEFAULT NULL COMMENT ' 记录的创建员工 ',
    `UPDATE_STAFF`       decimal(16, 0)                            DEFAULT NULL COMMENT ' 记录的修改员工 ',
    `attr_value_sort`    decimal(9, 0)                             DEFAULT NULL,
    `REMARK`             varchar(2000) COLLATE utf8mb4_bin         DEFAULT NULL,
    `EXT_ATTR_VALUE_ID`  varchar(32) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT ' 外部属性值标识 ',
    `GRP_ATTR_VALUE_NBR` varchar(30) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT ' 第二种外部属性值标识 ',
    PRIMARY KEY (`ATTR_VALUE_ID`),
    KEY                  `PK_ATTR_ID` (`ATTR_ID`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='属性取值范围表';


/**   属性计算规则表 */

CREATE TABLE `attr_calc_rul`
(
    `ATTR_CALC_RUL_ID` decimal(16, 0)                  NOT NULL COMMENT ' 记录属性计算规则主键 ',
    `OBJ_TYPE`         varchar(10) COLLATE utf8mb4_bin NOT NULL COMMENT ' 记录对象类型，ATTR_NBR=RUL-0002 ',
    `OBJ_ID`           decimal(16, 0)                  NOT NULL COMMENT ' 记录对象标识，销售品属性标识 ',
    `APPLY_REGION_ID`  decimal(16, 0)                  NOT NULL COMMENT ' 记录适用区域标识 ',
    `COND_TYPE`        varchar(10) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 记录条件类型，ATTR_NBR=RUL-0003 ',
    `COND_EXP_ID`      decimal(16, 0)                  NOT NULL COMMENT ' 记录条件表达式 ',
    `RESULT_TYPE`      varchar(10) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 记录结果类型，固定值或表达式。',
    `RESULT`           varchar(30) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 记录自定义结果值 ',
    `RESULT_EXP_ID`    decimal(16, 0)                  NOT NULL COMMENT ' 记录结果表达式，值通过表达式运算获取 ',
    `REMARK`           varchar(2000) COLLATE utf8mb4_bin        DEFAULT NULL,
    `STATUS_CD`        varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000 ' COMMENT ' 记录状态。',
    `STATUS_DATE`      datetime                                 DEFAULT NULL COMMENT ' 记录状态时间。',
    `CREATE_STAFF`     decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录首次创建的员工标识。',
    `CREATE_DATE`      datetime                                 DEFAULT NULL COMMENT ' 记录首次创建的时间。',
    `UPDATE_STAFF`     decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录每次修改的员工标识。',
    `UPDATE_DATE`      datetime                                 DEFAULT NULL COMMENT ' 记录每次修改的时间。',
    PRIMARY KEY (`ATTR_CALC_RUL_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='属性计算规则表';


/*** 属性的属性值的范围 **/
CREATE TABLE `attr_restrict_value`
(
    `RESTRICT_VALUE_ID` decimal(16, 0)                  NOT NULL COMMENT ' 属性约束值的主键 ',
    `RESTRICT_ID`       decimal(16, 0)                  NOT NULL COMMENT ' 属性限制主键 ',
    `ATTR_VALUE_ID`     decimal(16, 0)                  NOT NULL COMMENT ' 属性值标识 ',
    `APPLY_REGION_ID`   decimal(16, 0)                  NOT NULL COMMENT ' 适用区域标识 ',
    `STATUS_CD`         varchar(10) COLLATE utf8mb4_bin NOT NULL COMMENT ' 记录状态。ATTR_NBR=SYS-0004。',
    `CREATE_STAFF`      decimal(16, 0)                    DEFAULT NULL COMMENT ' 记录创建的员工 ',
    `UPDATE_STAFF`      decimal(16, 0)                    DEFAULT NULL COMMENT ' 记录修改的员工 ',
    `CREATE_DATE`       datetime                          DEFAULT NULL COMMENT ' 记录创建的时间 ',
    `STATUS_DATE`       datetime                          DEFAULT NULL COMMENT ' 状态修改的时间 ',
    `UPDATE_DATE`       datetime                          DEFAULT NULL COMMENT ' 记录修改的时间 ',
    `REMARK`            varchar(2000) COLLATE utf8mb4_bin DEFAULT NULL,
    PRIMARY KEY (`RESTRICT_VALUE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='描述一个属性的属性值的范围';


/*** 属性值关联关系表 **/
CREATE TABLE `attr_value_rel`
(
    `ATTR_VALUE_REL_ID` decimal(16, 0)                  NOT NULL COMMENT ' 记录属性值的主键 ',
    `A_ATTR_VALUE_ID`   decimal(16, 0)                           DEFAULT NULL COMMENT ' A端属性值标识 ',
    `Z_ATTR_VALUE_ID`   decimal(16, 0)                           DEFAULT NULL COMMENT ' Z端属性值标识 ',
    `TRANS_TYPE`        decimal(3, 0)                            DEFAULT NULL COMMENT ' 转换类型，由Z属性值联动A属性值的方式类型，0 直接联动, -
    1表达控制A端的属性不可见；
    1表达控制A端的属性可见；
    -
    2表达控制A端的属性不可改；
    2表达控制A端的属性可改；
    3表达控制A端的属性必填
    ',
    `STATUS_CD`         varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000 ' COMMENT ' 记录状态。ATTR_NBR=SYS-0004。',
    `CREATE_STAFF`      decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录创建的员工 ',
    `UPDATE_STAFF`      decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录修改的员工 ',
    `CREATE_DATE`       datetime                                 DEFAULT NULL COMMENT ' 记录创建的时间 ',
    `STATUS_DATE`       datetime                                 DEFAULT NULL COMMENT ' 状态修改的时间 ',
    `UPDATE_DATE`       datetime                                 DEFAULT NULL COMMENT ' 记录修改的时间 ',
    `REMARK`            varchar(2000) COLLATE utf8mb4_bin        DEFAULT NULL,
    `IS_DEFAULT`        decimal(1, 0)                            DEFAULT NULL COMMENT ' 是否默认，1 默认；0 不默认 ',
    `A_ATTR_ID`         decimal(16, 0)                           DEFAULT NULL COMMENT ' 被控制属性标识，与A_ATTR_VALUE_ID任意配置一个，标识被控制端 ',
    PRIMARY KEY (`ATTR_VALUE_REL_ID`),
    KEY                 `IDX_ATTR_VALUE_REL_A` (`A_ATTR_VALUE_ID`) USING BTREE,
    KEY                 `IDX_ATTR_VALUE_REL_Z` (`Z_ATTR_VALUE_ID`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='属性值关联关系表';

/*** 属性方法回调信息表 **/
CREATE TABLE `attr_value_source`
(
    `ATTR_VALUE_SOURCE_ID` decimal(16, 0)                  NOT NULL COMMENT ' 属性值取值方式标识 ',
    `ATTR_ID`              decimal(16, 0)                           DEFAULT NULL COMMENT ' 记录属性的主键 ',
    `SERVICE_URL`          varchar(200) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT ' 获取值的服务地址，调用的方法名 ',
    `CB_METHOD`            varchar(200) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT ' js回调方法名 ',
    `SERVICE_TYPE`         varchar(4) COLLATE utf8mb4_bin           DEFAULT NULL COMMENT ' 服务类型：1 : HTTP、2 : WS、3 : SOCKET、0 表达打开页面 ',
    `STATUS_CD`            varchar(10) COLLATE utf8mb4_bin NOT NULL DEFAULT '1000 ' COMMENT ' 记录状态。ATTR_NBR=SYS-0004 ',
    `STATUS_DATE`          datetime                                 DEFAULT NULL COMMENT ' 状态修改的时间 ',
    `SERVICE_PARAM`        varchar(250) COLLATE utf8mb4_bin         DEFAULT NULL COMMENT ' 调用接口或打开页面时需要传入的参数，以JSON方式表达，动态参数用#paramName#格式表达 ',
    `BTN_NAME`             varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 动态获取数据触发按钮上展现的文字信息 ',
    `apply_spec_id`        decimal(16, 0)                           DEFAULT NULL COMMENT ' 规格标识：可空，为空时不限制规格，仅通过属性规格决定查询逻辑 ',
    `apply_spec_type`      varchar(50) COLLATE utf8mb4_bin          DEFAULT NULL COMMENT ' 规格类型:可空，为空时不限制规格，仅通过属性规格决定查询逻辑 ',
    PRIMARY KEY (`ATTR_VALUE_SOURCE_ID`),
    KEY                    `idx_ATTR_ID` (`ATTR_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值';

CREATE TABLE `region_disease_rel`
(
    `REGION_DISEASE_REL_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `SERIAL_NO`             varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '序号',
    `DATA_TYPE`             varchar(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据应用类型',
    `YEAR_VERSION`          varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '年度',
    `DATA_VERSION`          varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '数据版本',
    `REGION_ID`             varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '地区',
    `REGION_CODE`           varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '地区编码',
    `REGION_NAME`           varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '地区名称',
    `DZ_TYPE`               varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '病种类型',
    `DZ_TYPE_NAME`          varchar(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种类型名称',
    `CALC_WEIGHT`           varchar(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '校正分值/病种分值RW',
    `BASIS_POINT`           varchar(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '基准点数RW',
    `DZ_WEIGHT`             varchar(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种权重RW',
    `PRIORITY_LEVEL`        varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '分组优先级别',
    `SYS_DISE_CODE`         varchar(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '系统病种编码',
    `SYS_DISE_NAME`         varchar(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '系统病种名称',
    `REGION_DISE_CODE`      varchar(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '系统病种编码',
    `REGION_DISE_NAME`      varchar(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '系统病种名称',
    `GROUP_TYPE`            varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '分组类型',
    `GROUP_CODE`            varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '分组编码',
    `GROUP_NAME`            varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '分组名称',
    `DIAG_CODE`             varchar(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断编码',
    `DIAG_NAME`             varchar(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断名称',
    `OPER_CODE`             varchar(100) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作编码',
    `OPER_NAME`             varchar(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作名称',
    `PAY_RATE`              decimal(12, 4)                   DEFAULT NULL COMMENT '费率-备用字段',
    `COST_RATE`             decimal(12, 4)                   DEFAULT NULL COMMENT '成本-备用字段',
    `BACK_ST`               decimal(12, 4)                   DEFAULT NULL COMMENT '备用字段',
    `STATUS_CD`             varchar(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据状态',
    `CREATE_STAFF`          varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`           datetime                         DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`           datetime                         DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`          varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`                varchar(512) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`REGION_DISEASE_REL_ID`),
    KEY                     `PK_SYS_DISE_CODE` (`SYS_DISE_CODE`) USING BTREE,
    KEY                     `PK_REGION_DISE_CODE` (`REGION_DISE_CODE`) USING BTREE,
    KEY                     `PK_REGION_ID` (`REGION_ID`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=1000 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='系统分组和当地分组病对照关系表';


CREATE TABLE `grouper_calc_rels`
(
    `GROUPER_CALC_RELS_ID`      bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `GROUPER_CALC_INFO_ID`      bigint(16) NOT NULL COMMENT '记录分组类型计算配置表主键',
    `REL_SORT`                  int(11) DEFAULT NULL COMMENT '排序',
    `HEAD_CAT_MULT_STATE`       varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '权重或点数头标准值生效状态',
    `HEAD_CAT_MULT`             varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '权重或点数头标准值',
    `HEAD_CAT_MULT_REL_TYPE`    varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '权重或点数头标准值关系',
    `TAIL_CAT_MULT`             varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '权重或点数尾标准值',
    `TAIL_CAT_MULT_REL_TYPE`    varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '权重或点数尾标准值关系',
    `HEAD_CAT_PERC_STATE`       varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '住院总费用与支付标准头倍数生效状态',
    `HEAD_CAT_PERC`             varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '住院总费用与支付标准头倍数',
    `HEAD_CAT_PERC_REL_TYPE`    varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '住院总费用与支付标准头倍数关系',
    `TAIL_CAT_PERC`             varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '住院总费用与支付标准尾倍数',
    `TAIL_CAT_PERC_REL_TYPE`    varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '住院总费用与支付标准尾倍数关系',
    `LOW_MULT_VALUE`            varchar(32) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '低倍率界值',
    `HIGH_MULT_VALUE`           varchar(32) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '高倍率界值',
    `LOW_MULT_FEE_REL_STATE`    varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '低倍率界值与总费用关系生效状态',
    `LOW_MULT_FEE_REL_TYPE`     varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '低倍率界值与总费用关系',
    `HIGH_MULT_FEE_REL_STATE`   varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '高倍率界值与总费用关系生效状态',
    `HIGH_MULT_FEE_REL_TYPE`    varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '高倍率界值与总费用关系',
    `LOW_FEE_REL_RATE`          varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '病例的住院总费位于低倍率的百分比',
    `HIGH_FEE_REL_RATE`         varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '病例的住院总费位于支付标准至高倍率的倍数',
    `MIDDLE_STATUS`             varchar(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '正常倍率生效类型',
    `BACK_CODE`                 varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '备份字段',
    `BACK_NAME`                 varchar(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '备份字段',
    `BACK_CODE_ST`              varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '备份字段',
    `BACK_NAME_ST`              varchar(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '备份字段',
    `BACK_CODE_ND`              varchar(50) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '备份字段',
    `BACK_NAME_ND`              varchar(250) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '备份字段',
    `HEAD_DISEASE_DAY_STATE`    varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '病种平均住院日生效状态',
    `HEAD_DISEASE_DAY`          varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '病种平均住院日头值',
    `HEAD_DISEASE_DAY_REL_TYPE` varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '与病种平均住院日头值关系',
    `TAIL_DISEASE_DAY`          varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '病种平均住院日尾值',
    `TAIL_DISEASE_DAY_REL_TYPE` varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '与病种平均住院日头值关系',
    `STATUS_CD`                 varchar(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '数据状态',
    `CREATE_STAFF`              varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '创建人',
    `CREATE_DATE`               datetime                         DEFAULT NULL COMMENT '创建时间',
    `UPDATE_DATE`               datetime                         DEFAULT NULL COMMENT '记录的修改时间',
    `UPDATE_STAFF`              varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`                    varchar(512) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '备注',
    PRIMARY KEY (`GROUPER_CALC_RELS_ID`),
    KEY                         `PK_GROUPER_CALC_INFO_ID` (`GROUPER_CALC_INFO_ID`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='分组类型计算配置扩展属性表';

CREATE TABLE `group_actual_disease`
(
    `GROUP_ACTUAL_DISEASE_ID` bigint(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键',
    `SERIAL_NO`               varchar(8) COLLATE utf8mb4_bin   DEFAULT NULL COMMENT '序号',
    `SETTLE_DICT_ID`          bigint(16) NOT NULL COMMENT '结算方式主键',
    `SETTLE_CODE`             varchar(52) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '结算方式',
    `SETTLE_NAME`             varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '结算方式名称',
    `SETTLE_TYPE_CODE`        varchar(52) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '结算方式类型编码',
    `SETTLE_TYPE_NAME`        varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '结算方式类型名称',
    `DIAG_CODE`               varchar(128) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断编码',
    `DIAG_NAME`               varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '诊断名称',
    `OPER_CODE`               varchar(128) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作编码',
    `OPER_NAME`               varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '操作名称',
    `GROUP_DISE_CODE`         varchar(128) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种编码',
    `GROUP_DISE_NAME`         varchar(256) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '病种名称',
    `GROUP_ACTUAL_STATUS`     varchar(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '病种分类',
    `STATUS_CD`               varchar(10) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录状态',
    `UPDATE_DATE`             datetime                         DEFAULT NULL COMMENT '数据更新时间(增量采集时间)',
    `CREATE_DATE`             datetime                         DEFAULT NULL COMMENT '数据创建时间',
    `CREATE_STAFF`            varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录的创建员工',
    `UPDATE_STAFF`            varchar(64) COLLATE utf8mb4_bin  DEFAULT NULL COMMENT '记录的修改员工',
    `REMARK`                  varchar(512) COLLATE utf8mb4_bin DEFAULT NULL COMMENT '备注信息',
    PRIMARY KEY (`GROUP_ACTUAL_DISEASE_ID`),
    KEY                       `PK_GROUP_DISE_CODE` (`GROUP_DISE_CODE`) USING BTREE,
    KEY                       `PK_GROUP_DISE_NAME` (`GROUP_DISE_NAME`) USING BTREE,
    KEY                       `PK_SETTLE_CODE` (`SETTLE_CODE`) USING BTREE,
    KEY                       `PK_SETTLE_NAME` (`SETTLE_NAME`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_bin COMMENT='根据实际项目支付数据配置表'
