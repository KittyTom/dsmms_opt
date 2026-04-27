ALTER TABLE visit_info CHANGE visit_info_id visit_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
//该表未找到
ALTER TABLE sequence_config CHANGE sequence_config_id sequence_config_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';

ALTER TABLE patient_info CHANGE patient_info_id patient_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE opertion_attr CHANGE opertion_attr_id opertion_attr_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE misl_zkkb CHANGE misl_zkkb_id misl_zkkb_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE misl_operation CHANGE misl_operation_id misl_operation_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE misl_icu CHANGE misl_icu_id misl_icu_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE misl_fee CHANGE misl_fee_id misl_fee_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE misl_diag CHANGE misl_diag_id misl_diag_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE Medical_home_page CHANGE medical_home_page_id medical_home_page_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE mdedrecords_surgery_extend CHANGE mdedrecords_surgery_extend_id mdedrecords_surgery_extend_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE mdedrecords_surgery CHANGE mdedrecords_surgery_id mdedrecords_surgery_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_STANDARD_INFO CHANGE mdedrecords_standard_info_id mdedrecords_standard_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_QUALITY CHANGE mdedrecords_quality_id mdedrecords_quality_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_PATIENT CHANGE mdedrecords_patient_id mdedrecords_patient_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_PATHOLOGY CHANGE mdedrecords_pathology_id mdedrecords_pathology_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_NURSING_DAY CHANGE mdedrecords_nursing_day_id mdedrecords_nursing_day_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_JSON_INFO CHANGE mdedrecords_json_info_id mdedrecords_json_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_INFO CHANGE mdedrecords_info_id mdedrecords_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_ICU CHANGE mdedrecords_icu_id mdedrecords_icu_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_FEE_SUB CHANGE mdedrecords_fee_sub_id mdedrecords_fee_sub_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_FEE_INFO CHANGE mdedrecords_fee_info_id mdedrecords_fee_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE mdedrecords_doctor_info CHANGE mdedrecords_doctor_info_id mdedrecords_doctor_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_DISCHARGE CHANGE mdedrecords_discharge_id mdedrecords_discharge_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_BRAIN_INJURY CHANGE mdedrecords_brain_injury_id mdedrecords_brain_injury_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_BOOLD CHANGE mdedrecords_boold_id mdedrecords_boold_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE MDEDRECORDS_BABY_INFO CHANGE mdedrecords_baby_info_id mdedrecords_baby_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE mdedical_records_diag CHANGE mdedical_records_diag_id mdedical_records_diag_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE List_operation_detail CHANGE list_operation_detail_id list_operation_detail_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE List_operation CHANGE list_operation_id list_operation_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE List_fee CHANGE list_fee_id list_fee_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE lab_routine_detail CHANGE lab_routine_detail_id lab_routine_detail_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE lab_routine CHANGE lab_routine_id lab_routine_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE lab_microbio_detail CHANGE lab_microbio_detail_id lab_microbio_detail_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE lab_microbio CHANGE lab_microbio_id lab_microbio_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE kc24 CHANGE kc24_id kc24_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE kc21 CHANGE kc21_id kc21_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE insp_routine CHANGE insp_routine_id insp_routine_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE insp_pathology CHANGE insp_pathology_id insp_pathology_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE insp_mol_pathology CHANGE insp_mol_pathology_id insp_mol_pathology_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE HOMEPAGE_DIAGNOSIS_EXTEND CHANGE homepage_diagnosis_extend_id homepage_diagnosis_extend_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE home_page_dip_lot_his CHANGE home_page_dip_lot_his_id home_page_dip_lot_his_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE followup_info CHANGE followup_info_id followup_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE disease_course CHANGE disease_course_id disease_course_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE discharge_info CHANGE discharge_info_id discharge_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE discharge_diag_info CHANGE discharge_diag_info_id discharge_diag_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';



ALTER TABLE dip_source_data CHANGE dip_source_data_id dip_source_data_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE dip_core_disease_info CHANGE dip_disease_info_id dip_disease_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE dip_compre_disease_info CHANGE dip_disease_info_id dip_disease_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE dip_disease_dict CHANGE dip_disease_dict_id dip_disease_dict_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';



ALTER TABLE diag_info CHANGE diag_info_id diag_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE clinic_RT_info CHANGE clinic_rt_info_id clinic_rt_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE cl_patient CHANGE cl_patient_id cl_patient_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE cl_order CHANGE cl_order_id cl_order_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE cl_mdedrecords_diag CHANGE cl_mdedrecords_diag_id cl_mdedrecords_diag_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE cl_mdedrecords CHANGE cl_mdedrecords_id cl_mdedrecords_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE cl_fee_detail CHANGE cl_fee_detail_id cl_fee_detail_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE bill_fee_detail CHANGE bill_fee_detail_id bill_fee_detail_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_surgery_extend CHANGE behosp_surgery_extend_id behosp_surgery_extend_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_surgery_diag CHANGE behosp_surgery_diag_id behosp_surgery_diag_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_surgery CHANGE behosp_surgery_id behosp_surgery_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_records_diag CHANGE behosp_records_diag_id behosp_records_diag_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_records CHANGE behosp_records_id behosp_records_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_order CHANGE behosp_order_id behosp_order_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_nurse CHANGE behosp_nurse_id behosp_nurse_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_info CHANGE behosp_info_id behosp_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE behosp_fee_detail CHANGE behosp_fee_detail_id behosp_fee_detail_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE attr_value_source CHANGE attr_value_source_id attr_value_source_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE attr_value_rel CHANGE attr_value_rel_id attr_value_rel_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE attr_value CHANGE attr_value_id attr_value_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE attr_calc_rul CHANGE attr_calc_rul_id attr_calc_rul_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE attr_restrict_value CHANGE RESTRICT_VALUE_ID RESTRICT_VALUE_ID BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE attr_spec CHANGE ATTR_ID ATTR_ID BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE dip_disease_ctlg_nd CHANGE CTLG_ID_ST_ID CTLG_ID_ST_ID BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE dip_disease_ctlg_st CHANGE CTLG_ST_ID CTLG_ST_ID BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE home_page_dip_lot_info CHANGE home_page_dip_lot_info_id home_page_dip_lot_info_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE kc22 CHANGE kc22_id kc22_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';
ALTER TABLE misl_blood_info CHANGE misl_blood_id misl_blood_id BIGINT(16) NOT NULL AUTO_INCREMENT COMMENT '记录主键';

