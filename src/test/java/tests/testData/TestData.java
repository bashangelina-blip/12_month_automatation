package tests.testData;

import org.testng.annotations.DataProvider;

public class TestData {
    @DataProvider(name = "loginData")
    public static Object [][] loginData(){
        return new Object[][] {{"Anna", "+77778127899"},
        };

    }
}
