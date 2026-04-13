package com.example.api;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CronJobLogRepository extends JpaRepository<CronJobLog, Long> {
}
