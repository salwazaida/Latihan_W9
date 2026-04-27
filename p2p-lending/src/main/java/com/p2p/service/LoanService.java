package com.p2p.service;

import com.p2p.domain.*;
import java.math.BigDecimal;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoanService {

    // logger
    private static final Logger logger = LogManager.getLogger(LoanService.class);

    public Loan createLoan(Borrower borrower, BigDecimal amount) {
       logger.info("Memulai proses create loan");
        // =========================
        // VALIDASI UTAMA (TC-01)
        // =========================
        // Jika borrower belum terverifikasi,
        // maka proses harus dihentikan
        validateBorrower(borrower);

        /* green tc 2
        validateBorrower(borrower);

        // Validasi amount
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount harus lebih dari 0");
        }

        Loan loan = new Loan();    
        if (borrower.getCreditScore() >= 600) {
            loan.approve();
        } else {
            loan.reject();
        }
        return loan;
        */

        // validasi amount TC-02 (refactor)
        validateAmount(amount);
        
        Loan loan = new Loan();
        evaluateCreditScore(borrower, loan); // extract method di refactor tc 3
        logger.info("Loan berhasil dibuat dengan status: {}", loan.getStatus());

        return loan;
    }

    private void validateBorrower(Borrower borrower) {
        logger.info("Memvalidasi borrower");
        if(!borrower.canApplyLoan()) {
            logger.warn("Borrower tidak verified, melempar exception");
            throw new IllegalArgumentException("Borrower not verified");
        }
        logger.info("Borrower valid");
    }

    // validasi amount harus lebih dari 0 (refactor)
    private void validateAmount(BigDecimal amount) {
        logger.info("Memvalidasi maount: {}", amount);
        if(amount.compareTo(BigDecimal.ZERO) <= 0) {
            logger.warn("Amount tidak valid");
            throw new IllegalArgumentException("Amount must be more than 0");
        }
        logger.info("Amount valid");
    }

    // method baru hasil refactor tc 3 dan tc 4
    private void evaluateCreditScore(Borrower borrower, Loan loan) {
        logger.info("Mengevaluasi credit score: {}", borrower.getCreditScore());
        if (borrower.getCreditScore() >= 600) {
            loan.approve(); // handle tc 3
            logger.info("Credit score tinggi, loan approved");
        } else {
            loan.reject(); // handle tc 4
            logger.info("Credit score rendah, loan rejected");
        }
    }
}