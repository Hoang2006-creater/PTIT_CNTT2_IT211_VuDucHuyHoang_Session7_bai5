package com.re.session7_bai5.aspect;


import com.re.session7_bai5.exception.HighRiskException;
import com.re.session7_bai5.exception.InvalidAddressException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class TransactionAspect {

    private static final Logger logger = LoggerFactory.getLogger(TransactionAspect.class);

    @Around("execution(* com.re.session7_bai5.service.TransactionService.performTransaction(..))")
    public Object validateTransaction(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        String toWallet = (String) args[0];
        double amount = (double) args[1];

        if (amount < 0) {
            throw new IllegalArgumentException("Số tiền không được âm");
        }
        if (toWallet == null || toWallet.length() < 5) {
            throw new InvalidAddressException("Địa chỉ ví không hợp lệ");
        }
        if (amount > 10000) {
            throw new HighRiskException("Giao dịch > 10,000 USD cần duyệt thủ công");
        }

        logger.info("Thực hiện giao dịch tới ví {} với số tiền {}", toWallet, amount);

        return joinPoint.proceed();
    }
}