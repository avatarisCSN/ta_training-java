package com.epam.training.denis_siromlya.practical_task_3_3.tests;

import com.epam.training.denis_siromlya.practical_task_3_3.driver.DriverSingleton;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;

public class CommonConditions {

    protected WebDriver driver;
    protected static final String USER_NAME = "test-automation-user";
    protected static final String USER_PASSWORD = "Time4Death!";

    @BeforeEach()
    public void setUp()
    {
        driver = DriverSingleton.getDriver();
    }

    @AfterEach()
    public void stopBrowser() { DriverSingleton.closeDriver(); }
}