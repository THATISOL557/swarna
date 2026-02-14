package com.sscoders.swarna.repository;

import com.sscoders.swarna.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoanRepository extends JpaRepository<Loan, Integer> {
}
