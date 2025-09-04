package kz.bcc.qwertyjnit

import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.springframework.boot.test.context.SpringBootTest

@SpringBootTest
class QwertyJnitApplicationTests {

    @Test
    @Tag("Smoke")
    fun Test_a() {
        println("Testa has been executed")
    }

    @Test
    @Tag("Smoke")
    fun Test_b() {
        println("Testb has been executed")
    }

}
