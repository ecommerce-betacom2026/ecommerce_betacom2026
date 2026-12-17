package com.ecommerce.ecommerce.suites;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.ecommerce.ecommerce.controllers.UserControllerTest;

@Suite
@SelectClasses({
    UserControllerTest.class,
//    UserServiceTest.class
})
public class AllTestClasses {

}
