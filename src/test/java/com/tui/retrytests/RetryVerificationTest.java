package com.tui.retrytests;

import com.tui.retry.RetryAnalyzer;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RetryVerificationTest {

    private int attempt = 0;

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyRetry() {
        attempt++;

        System.out.println("Test attempt: " + attempt);

        Assert.assertTrue(
            attempt >= 2,
            "Intentional failure on first attempt"
        );
    }
}
