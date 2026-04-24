package com.p2p;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import com.p2p.domain.Borrower;
import com.p2p.domain.Loan;
import com.p2p.service.LoanService;

public class LoanServiceTest {

    // logger
    private static final Logger logger = LogManager.getLogger(LoanServiceTest.class);

    // tc 1
    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {
        logger.info("TC 1: Menjalankan test shouldRejectLoanWhenBorrowerNotVerrified");
        //
        // =====================================================
        // SCENARIO:
        // Borrower tidak terverifikasi (KYC = false)
        // Ketika borrower mengajukan pinjaman
        // Maka sistem harus menolak dengan melempar exception
        // =====================================================
        // =========================
        // Arrange (Initial Condition)
        // =========================
        // Borrower belum lolos proses KYC
        Borrower borrower = new Borrower(false, 700);
        logger.info("TC-01: Borrower dibuat dengan KYC = false, creditScore = 700");
        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();
        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);
        logger.info("TC-01: Amount = {}", amount);
        // =========================
        // Act (Action)
        // =========================
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
        logger.info("TC 1: PASSED-Exception berhasil karena borrower tidak verified");
    }

    // tc 2
    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        logger.info("TC-02: Menjalankan test shouldRejectLoanWhenAmountIsZeroOrNegative");

        // borrower lolos proses kyc
        Borrower borrower = new Borrower(true, 700);
        logger.info("TC-02: Borrower dibuat dengan KYC = true, creditScore = 700");

        // service utk pengajuan loan
        LoanService loanService = new LoanService();

        // jumlah pinjaman tidak valid = 0
        BigDecimal amount = BigDecimal.valueOf(0);
        logger.info("TC-02: Amount = {} (tidak valid)", amount);

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
        logger.info("TC-02: PASSED - Exception berhasil dilempar karena amount = 0");
    }

    // tc 3
    @Test
    void shouldApproveLoanWhenCreditScoreHigh() {
        logger.info("TC-03: Menjalankan test shouldApproveLoanWhenCreditScoreHigh");

        // borrower sudah lolos kyc credit score (>= 600)
        Borrower borrower = new Borrower(true, 600);
        logger.info("TC-03: Borrower dibuat dengan KYC = true, creditScore = 600");
        // service utk pengajuan loan
        LoanService loanService = new LoanService();
        // jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);
        logger.info("TC-03: Amount = {}", amount);

        // borrower mengajukan loan
        Loan loan = loanService.createLoan(borrower, amount);
        logger.info("TC-03: Loan dibuat dengan status = {}", loan.getStatus());

        // memberikan status
        assertEquals(Loan.Status.APPROVED, loan.getStatus());
        logger.info("TC-03: PASSED - Loan berhasil APPROVED karena credit score >= 600");
    }

    // tc 4
    @Test
    void shouldRejectLoanWhenCreditScoreLow() {
        logger.info("TC-04: Menjalankan test shouldRejectLoanWhenCreditScoreLow");
        
        Borrower borrower = new Borrower(true, 599);
        logger.info("TC-04: Borrower dibuat dengan KYC = true, creditScore = 599");

        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);
        logger.info("TC-04: Amount = {}", amount);

        Loan loan = loanService.createLoan(borrower, amount);
        logger.info("TC-04: Loan dibuat dengan status = {}", loan.getStatus());

        assertEquals(Loan.Status.REJECTED, loan.getStatus());
        logger.info("TC-04: PASSED - Loan REJECTED karena credit score < 600");
    }
}