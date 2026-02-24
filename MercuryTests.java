package com.projecthcl.pom;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({ Register_Test.class, SignIn_Test.class })
public class MercuryTests {

}
