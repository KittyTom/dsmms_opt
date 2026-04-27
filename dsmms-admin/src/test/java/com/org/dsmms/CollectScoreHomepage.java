package com.org.dsmms;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.VerifBatch;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.service.IVerifRuleMultiService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.List;

@RunWith(SpringRunner.class)
@SpringBootTest(classes = DsmmsApplication.class)
public class CollectScoreHomepage {
    @Autowired
    private IVerifRuleMultiService verifRuleMultiService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    @Test
    public void collectScore() {
        MedicalHomePage queryMedical = new MedicalHomePage();
        queryMedical.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        queryMedical.setMedicalHomePageId(505L);
        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageVerifCodeVerifList(queryMedical);
        if (homePages.size() > 0) {
            MedicalHomePage homePage = homePages.get(0);
            VerifBatch verifBatchSQL = homePage.getVerifBatchSQL();
            Long verifBatchId = verifBatchSQL.getVerifBatchId();
            System.out.println(verifBatchSQL);
            VerifBatch b = verifRuleMultiService.collectScore(verifBatchId);
            System.out.println(b);
        }
    }

}
