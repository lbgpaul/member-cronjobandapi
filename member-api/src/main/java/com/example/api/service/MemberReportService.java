package com.example.api.service;

import com.example.api.CronJobLog;
import com.example.api.CronJobLogRepository;
import com.example.api.MemberRepository;
import org.springframework.stereotype.Service;

@Service
public class MemberReportService {
    
    private final MemberRepository memberRepository;
    private final CronJobLogRepository cronJobLogRepository;

    public MemberReportService(MemberRepository memberRepository, CronJobLogRepository cronJobLogRepository) {
        this.memberRepository = memberRepository;
        this.cronJobLogRepository = cronJobLogRepository;
    }

    public void generateDailyReport() {
        System.out.println(">>> [CronJob] 啟動複雜報表作業 Service...");
        
        // 1. 撈出所有會員資料 (展示共用 Repository)
        long totalMembers = memberRepository.count();
        
        // 2. 商業邏輯運算...
        System.out.println(">>> [CronJob] 計算完畢！今日總會員數：" + totalMembers);
        
        // 3. 紀錄到資料庫 (不再使用純 SQL，改成 JPA Entity)
        String logMessage = "Daily Report 執行成功！處理了 " + totalMembers + " 位會員資料。";
        cronJobLogRepository.save(new CronJobLog(logMessage));
        
        System.out.println(">>> [CronJob] 資料庫寫入成功。任務完成！");
    }
}
