package com.nt.Addition;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class AdditionTest {

	@Test
	void testAdd() {
		 Addition sum = new Addition();
		 
		 assertEquals(5, sum.add(2, 3));
	}

}
