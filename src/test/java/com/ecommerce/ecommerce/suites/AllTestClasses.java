package com.ecommerce.ecommerce.suites;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

import com.ecommerce.ecommerce.controllers.CartControllerTest;
import com.ecommerce.ecommerce.controllers.CategoryControllerTest;
import com.ecommerce.ecommerce.controllers.OrderControllerTest;
import com.ecommerce.ecommerce.controllers.ProductControllerTest;
import com.ecommerce.ecommerce.controllers.RatingControllerTest;
import com.ecommerce.ecommerce.controllers.UserControllerTest;
import com.ecommerce.ecommerce.services.UserServiceTest;

@Suite
@SelectClasses({
    UserControllerTest.class,
    CategoryControllerTest.class,
    ProductControllerTest.class,
    CartControllerTest.class,
    OrderControllerTest.class,
    UserServiceTest.class,
    RatingControllerTest.class
})
public class AllTestClasses {

}
