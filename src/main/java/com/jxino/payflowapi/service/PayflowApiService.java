package com.jxino.payflowapi.service;

import com.jxino.payflowapi.domain.ProjectSummary;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class PayflowApiService {
    public ProjectSummary getSummary() {
        return new ProjectSummary(
                "PayFlow API",
                "결제 승인, 환불, 정산 내역을 관리하는 REST API 서버",
                List.of("spring-boot", "java", "rest-api", "mysql", "security", "payment"),
                List.of(
                "Payment approval and cancellation workflow",
                "Settlement history query API",
                "Basic role-based access design"
                )
        );
    }
}
