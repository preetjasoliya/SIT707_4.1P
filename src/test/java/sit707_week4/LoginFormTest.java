package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

public class LoginFormTest {

    private static final String CORRECT_USERNAME = "ahsan";
    private static final String CORRECT_PASSWORD = "ahsan_pass";
    private static final String CORRECT_CODE = "123456";

    private static final String WRONG_USERNAME = "preet";
    private static final String WRONG_PASSWORD = "wrong_pass";
    private static final String WRONG_CODE = "000000";

    @Test
    public void testStudentNameIsProvided() {
        String studentName = "Preet Jasoliya";
        Assert.assertNotNull("Student name must not be null", studentName);
        Assert.assertFalse("Student name must not be empty", studentName.trim().isEmpty());
    }

    @Test
    public void testStudentIdIsProvided() {
        String studentId = "s224659226";
        Assert.assertNotNull("Student ID must not be null", studentId);
        Assert.assertFalse("Student ID must not be empty", studentId.trim().isEmpty());
    }

    @Test
    public void shouldFailWhenUsernameAndPasswordAreBothEmpty() {
        LoginStatus status = LoginForm.login(null, null);

        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getErrorMsg());
    }

    @Test
    public void shouldFailWhenUsernameIsEmptyAndPasswordIsWrong() {
        LoginStatus status = LoginForm.login(null, WRONG_PASSWORD);

        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getErrorMsg());
    }

    @Test
    public void shouldFailWhenUsernameIsEmptyEvenIfPasswordIsCorrect() {
        LoginStatus status = LoginForm.login(null, CORRECT_PASSWORD);

        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Username", status.getErrorMsg());
    }

    @Test
    public void shouldFailWhenUsernameIsWrongAndPasswordIsEmpty() {
        LoginStatus status = LoginForm.login(WRONG_USERNAME, null);

        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Password", status.getErrorMsg());
    }

    @Test
    public void shouldFailWhenUsernameAndPasswordAreBothWrong() {
        LoginStatus status = LoginForm.login(WRONG_USERNAME, WRONG_PASSWORD);

        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Credential mismatch", status.getErrorMsg());
    }

    @Test
    public void shouldFailWhenUsernameIsWrongAndPasswordIsCorrect() {
        LoginStatus status = LoginForm.login(WRONG_USERNAME, CORRECT_PASSWORD);

        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Credential mismatch", status.getErrorMsg());
    }

    @Test
    public void shouldFailWhenUsernameIsCorrectButPasswordIsEmpty() {
        LoginStatus status = LoginForm.login(CORRECT_USERNAME, null);

        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Empty Password", status.getErrorMsg());
    }

    @Test
    public void shouldFailWhenUsernameIsCorrectButPasswordIsWrong() {
        LoginStatus status = LoginForm.login(CORRECT_USERNAME, WRONG_PASSWORD);

        Assert.assertFalse(status.isLoginSuccess());
        Assert.assertEquals("Credential mismatch", status.getErrorMsg());
    }

    @Test
    public void shouldLoginSuccessfullyButRejectEmptyValidationCode() {
        LoginStatus status = LoginForm.login(CORRECT_USERNAME, CORRECT_PASSWORD);

        Assert.assertTrue(status.isLoginSuccess());
        Assert.assertEquals(CORRECT_CODE, status.getErrorMsg());
        Assert.assertFalse(LoginForm.validateCode(null));
    }

    @Test
    public void shouldLoginSuccessfullyButRejectWrongValidationCode() {
        LoginStatus status = LoginForm.login(CORRECT_USERNAME, CORRECT_PASSWORD);

        Assert.assertTrue(status.isLoginSuccess());
        Assert.assertEquals(CORRECT_CODE, status.getErrorMsg());
        Assert.assertFalse(LoginForm.validateCode(WRONG_CODE));
    }

    @Test
    public void shouldLoginSuccessfullyAndAcceptCorrectValidationCode() {
        LoginStatus status = LoginForm.login(CORRECT_USERNAME, CORRECT_PASSWORD);

        Assert.assertTrue(status.isLoginSuccess());
        Assert.assertEquals(CORRECT_CODE, status.getErrorMsg());
        Assert.assertTrue(LoginForm.validateCode(CORRECT_CODE));
    }
}