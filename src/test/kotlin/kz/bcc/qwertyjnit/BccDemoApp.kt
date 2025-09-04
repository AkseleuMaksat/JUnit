package kz.bcc.qwertyjnit

import org.junit.jupiter.api.*

class DemoApp {
    companion object {
        @JvmStatic
        @BeforeAll
        fun setupFirst() {
            println("@BeforeAll executed")
        }
        @JvmStatic
        @AfterAll
        fun tear() {
            println("@AfterAll executed")
        }
    }

    @BeforeEach
    fun setupSecond() {
        println("@BeforeEach executed")
    }

    @AfterEach
    fun tearThis() {
        println("@AfterEach executed")
    }

    @Tag("DEV")
    @Test
    fun testCalculatorOne() {
        println("======TEST ONE ADD EXECUTED=======")

        Assertions.assertEquals(8, add(4, 4))
    }

    @Tag("PROD")
    @Disabled
    @Test
    fun testCalculatorTwo() {
        println("======TEST TWO ADD EXECUTED=======")

        Assertions.assertEquals(10, add(6, 4))
    }

    private fun add(a: Int, b: Int): Int {
        return a + b
    }
}