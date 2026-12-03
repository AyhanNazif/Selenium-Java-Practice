package com.example.tests.data;

import org.example.models.UserInformation;
import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "userInfoData", parallel = true)
    public static UserInformation[] userInfo() {
        return new UserInformation[] {
                new UserInformation("", "Nazif", "7000", "First Name"),
                new UserInformation("Ayhan", "", "7000", "Last Name"),
                new UserInformation("Ayhan", "Nazif", "", "Postal Code")
        };
    }
}
