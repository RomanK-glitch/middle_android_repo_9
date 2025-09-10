import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import ru.yandex.loginapp.LoginScreenState
import ru.yandex.loginapp.LoginViewModel
import kotlin.test.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class LoginViewModelTest {
    private lateinit var loginViewModel: LoginViewModel
    private val testDispatcher: TestDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        loginViewModel = LoginViewModel()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `test empty fields error`() {
        loginViewModel.login("", "")

        assertEquals(loginViewModel.state.value, LoginScreenState.EmptyFieldsError)
    }

    @Test
    fun `test invalid email error`() {
        loginViewModel.login("asdfasdfa", "1231")

        assertEquals(loginViewModel.state.value, LoginScreenState.EmailValidationError)
    }

    @Test
    fun `test loading on correct fields input`() {
        loginViewModel.login("123@qwe.ru", "123123")

        testDispatcher.scheduler.runCurrent()
        assertEquals(loginViewModel.state.value, LoginScreenState.Loading)
    }

    @Test
    fun `test successful loading`() {
        loginViewModel.login("123@qwe.ru", "123123")

        testDispatcher.scheduler.runCurrent()
        testDispatcher.scheduler.advanceTimeBy(4000)
        assertEquals(loginViewModel.state.value, LoginScreenState.Success)
    }
}