package com.ecommerce.ecommerce.suites;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.ecommerce.ecommerce.controllers.OrderControllerTest;
import com.ecommerce.ecommerce.controllers.ProductControllerTest;
import com.ecommerce.ecommerce.controllers.RatingControllerTest;
import com.ecommerce.ecommerce.controllers.UserControllerTest;

@Suite
@SelectClasses({
    UserControllerTest.class,
    ProductControllerTest.class,
    OrderControllerTest.class,
//    UserServiceTest.class
    RatingControllerTest.class
})
public class AllTestClasses {

}
