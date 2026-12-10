package com.tui.retry;

import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;
    private static final int MAX_RETRIES = 1;

    @Override
    public boolean retry(ITestResult result) {

        if (retryCount < MAX_RETRIES) {
            retryCount++;

            System.out.println(
                "Retrying failed test: " + result.getName()
                + " | Retry attempt: " + retryCount
            );

            return true;
        }

        return false;
    }
}
