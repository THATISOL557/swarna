package com.sscoders.swarna.repository;

import com.sscoders.swarna.model.LoanHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanHistoryRepository extends JpaRepository<LoanHistory, Integer> {
}
