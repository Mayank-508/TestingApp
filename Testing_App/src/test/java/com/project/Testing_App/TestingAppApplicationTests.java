package com.project.Testing_App;

import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.assertj.core.data.Offset;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

@Slf4j
@SpringBootTest
class TestingAppApplicationTests {

	@BeforeAll
	static void beforeAll()
	{
		System.out.println("Initializing before all");
	}

	@BeforeEach
	void setUp()
	{
		System.out.println("this is the thing before each of them");
	}

	@Test
	void contextLoads() {

	}

	@Test
	void testNumberOne()
	{
		int a=5;
		int b=3;
		int result=addTwoNumbers(a,b);

		Assertions.assertThat(result)
				.isEqualTo(8)
				.isCloseTo(9, Offset.offset(1));
	}
	@Test
	void testDivTwoNumbers_whenDenoIsZeroThen()
	{
		int a=5;
		int b=0;


		assertThatThrownBy(()-> divTwoNumbers(a,b))
				.isInstanceOf(ArithmeticException.class);

	}

	private int divTwoNumbers(int a, int b) {
		try {
			return a/b;
		}
		catch (ArithmeticException e)
		{
			log.error(e.getLocalizedMessage());
			throw new ArithmeticException(e.getLocalizedMessage());
		}
	}

	int addTwoNumbers(int a, int b)
	{
		return a+b;
	}

	@AfterEach
	void tearDown()
	{
		log.info("Tearing down things");
	}

	@AfterAll
	static void tearDownOnce()
	{
		log.info("Tearing down the method");
	}

}
