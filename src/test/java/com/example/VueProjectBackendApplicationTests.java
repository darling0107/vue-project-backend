package com.example;

import com.example.service.MailService;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class VueProjectBackendApplicationTests {

    @Resource
    MailService mailService;

    @Test
    public void sendMailTest() {
        mailService.sendMail(
                "2387496530@qq.com",
                "1850018734@qq.com",
                "2387496530@qq.com",
                "【湖北工业职业技术学院教务处】关于近期学校对您的处分决定",
                "方州阳同学您好，经监控和教务巡查发现，您近期存在旷课、迟到、早退、上课刷抖音行为，\" +\n " + " \"现已通知相关辅导员，请手写5000字书面检讨，并在2024年6月1日17点前交到辅导员办公室。"
                );
    }

}
