import kz.bcc.qwertyjnit.JUnitTestSuiteDemo2
import kz.bcc.qwertyjnit.JUnitTestSuiteDemo1
import org.junit.runner.RunWith
import org.junit.runners.Suite

@RunWith(Suite::class)
@Suite.SuiteClasses(
    JUnitTestSuiteDemo1::class,
            JUnitTestSuiteDemo2::class
)
class AllTestsSuite