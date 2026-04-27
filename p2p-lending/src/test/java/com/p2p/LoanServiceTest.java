package com.p2p;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import com.p2p.domain.Borrower;
import com.p2p.domain.Loan;
import com.p2p.service.LoanService;

public class LoanServiceTest {

    // tc 1
    @Test
    void shouldRejectLoanWhenBorrowerNotVerified() {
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
        // Service untuk pengajuan loan
        LoanService loanService = new LoanService();
        // Jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);
        // =========================
        // Act (Action)
        // =========================
        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
    }

    // tc 2
    @Test
    void shouldRejectLoanWhenAmountIsZeroOrNegative() {
        /* red
        // Arrange
        Borrower borrower = new Borrower(true, 700);
        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(0); // amount tidak valid
    
        // Act + Assert
        assertThrows(IllegalArgumentException.class, () -> {
          loanService.createLoan(borrower, amount);
        }); 
        */
        
        // refactor
        // borrower lolos proses kyc
        Borrower borrower = new Borrower(true, 700);

        // service utk pengajuan loan
        LoanService loanService = new LoanService();

        // jumlah pinjaman tidak valid = 0
        BigDecimal amount = BigDecimal.valueOf(0);

        assertThrows(IllegalArgumentException.class, () -> {
            loanService.createLoan(borrower, amount);
        });
    }

    // tc 3
    @Test
    void shouldApproveLoanWhenCreditScoreHigh() {
        /* red
        // arrange 
        Borrower borrower = new Borrower(true, 600);
        LoanService loanService = new LoanService();
        BigDecimal amount - BigDecimal.valueOf(1000);

        // act
        Loan loan = loanService.createLoan(borrower, amount);

        // assert
        assertEquals(Loan.Status.APPROVED, loan.getStatus());
        */

        // borrower sudah lolos kyc credit score (>= 600)
        Borrower borrower = new Borrower(true, 600);
        // service utk pengajuan loan
        LoanService loanService = new LoanService();
        // jumlah pinjaman valid
        BigDecimal amount = BigDecimal.valueOf(1000);

        // borrower mengajukan loan
        Loan loan = loanService.createLoan(borrower, amount);

        // memberikan status
        assertEquals(Loan.Status.APPROVED, loan.getStatus());
    }

    // tc 4
    @Test
    void shouldRejectLoanWhenCreditScoreLow() {
        /* red
        // arrange
        Borrower borrower = new Borrower(true, 599);
        LoanService loanService = new LoanService();
        BigDecimall amount = BigDecimal.valueOf(1000);

        Loan loan = loanService.createLoan(borrower, amount);
        assertEquals(Loan.Status.REJECTED, loan.getStatus());
        */
        
        Borrower borrower = new Borrower(true, 599);

        LoanService loanService = new LoanService();
        BigDecimal amount = BigDecimal.valueOf(1000);

        Loan loan = loanService.createLoan(borrower, amount);

        assertEquals(Loan.Status.REJECTED, loan.getStatus());
    }
}