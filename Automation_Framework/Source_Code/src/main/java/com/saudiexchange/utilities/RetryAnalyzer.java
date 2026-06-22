package com.saudiexchange.utilities;

import com.saudiexchange.config.ConfigReader;
import org.testng.IRetryAnalyzer;
import org.testng.ITestResult;

public class RetryAnalyzer implements IRetryAnalyzer {

    private int retryCount = 0;

    @Override
    public boolean retry(ITestResult result) {
        int maxRetry = ConfigReader.getInt("retry.count", 1);
        if (retryCount < maxRetry) {
            retryCount++;
            return true;
        }
        return false;
    }
}
