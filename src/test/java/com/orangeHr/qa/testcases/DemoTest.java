package com.orangeHr.qa.testcases;

import org.testng.annotations.Test;

public class DemoTest {
	@Test
	public void testCase1() {
	System.out.println("Maven Test");
	}
	
	public void testCase2() {
	System.out.println("Maven Test2 from DemoTest class");
	}
	
}

// Class name should include 'test' word for maven test
// Method should have- @Test annotation for maven test 
// Test at beginning
