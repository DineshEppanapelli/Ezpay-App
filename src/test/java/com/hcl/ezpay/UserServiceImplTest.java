package com.hcl.ezpay;
 
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
 
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
 
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
 
import com.hcl.ezpay.entity.UserEntity;
import com.hcl.ezpay.repository.UserRepository;
import com.hcl.ezpay.service.UserServiceImpl;
 
@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {
 
    @Mock
    private UserRepository userRepo;
 
    @Mock
    private PasswordEncoder passwordEncoder;
 
    @Mock
    private JavaMailSender mailSender;
 
    @InjectMocks
    private UserServiceImpl userService;
 
    private UserEntity user;
 
    @BeforeEach
    void setUp() {
 
        user = new UserEntity();
 
        user.setUserId("USER1");
        user.setUserEmail("test@gmail.com");
        user.setUserPassword("password123");
        user.setOtp("123456");
        user.setVerified(false);
        user.setRegistrationDate(LocalDate.now());
    }
 
    // ================= REGISTER =================
 
    @Test
    void registerUser_Success() {
 
        when(userRepo.existsByUserEmail(user.getUserEmail()))
                .thenReturn(false);
 
        when(passwordEncoder.encode(anyString()))
                .thenReturn("encodedPassword");
 
        when(userRepo.getNextSequenceValue())
                .thenReturn(1L);
 
        when(userRepo.save(any(UserEntity.class)))
                .thenReturn(user);
 
        boolean result = userService.registerUser(user);
 
        assertTrue(result);
 
        verify(userRepo).save(any(UserEntity.class));
    }
 
    @Test
    void registerUser_EmailExists() {
 
        when(userRepo.existsByUserEmail(user.getUserEmail()))
                .thenReturn(true);
 
        boolean result = userService.registerUser(user);
 
        assertFalse(result);
 
        verify(userRepo, never()).save(any());
    }
 
    // ================= REGISTRATION OTP VERIFY =================
 
    @Test
    void registrationVerify_Success() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        String result =
                userService.registrationVerify(
                        user.getUserEmail(),
                        "123456");
 
        assertEquals("Verified Successfully", result);
    }
 
    @Test
    void registrationVerify_InvalidOtp() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        String result =
                userService.registrationVerify(
                        user.getUserEmail(),
                        "999999");
 
        assertEquals("Invalid OTP", result);
 
        verify(userRepo).deleteById(user.getUserId());
    }
 
    // ================= LOGIN =================
 
    @Test
    void login_Success() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        when(passwordEncoder.matches(
                "password123",
                user.getUserPassword()))
                .thenReturn(true);
 
        String result =
                userService.login(
                        user.getUserEmail(),
                        "password123");
 
        assertEquals("OTP sent Successfully", result);
    }
 
    @Test
    void login_InvalidPassword() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        when(passwordEncoder.matches(
                anyString(),
                anyString()))
                .thenReturn(false);
 
        String result =
                userService.login(
                        user.getUserEmail(),
                        "wrong");
 
        assertEquals("Password Invalid", result);
    }
 
    @Test
    void login_UserNotFound() {
 
        when(userRepo.findByUserEmail(anyString()))
                .thenReturn(Optional.empty());
 
        String result =
                userService.login(
                        "abc@gmail.com",
                        "123");
 
        assertEquals(
                "Entered Email Does Not Exist!",
                result);
    }
 
    // ================= LOGIN VERIFY =================
 
    @Test
    void loginVerify_Success() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        String result =
                userService.loginVerify(
                        user.getUserEmail(),
                        "123456");
 
        assertEquals(
                "Verified Successfully",
                result);
    }
 
    @Test
    void loginVerify_InvalidOtp() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        String result =
                userService.loginVerify(
                        user.getUserEmail(),
                        "111111");
 
        assertEquals("Invalid OTP", result);
    }
 
    // ================= FORGOT PASSWORD =================
 
    @Test
    void forgotPassword_Success() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        String result =
                userService.forgotPassword(
                        user.getUserEmail());
 
        assertEquals(
                "OTP sent Successfully",
                result);
    }
 
    @Test
    void forgotPassword_UserNotFound() {
 
        when(userRepo.findByUserEmail(anyString()))
                .thenReturn(Optional.empty());
 
        String result =
                userService.forgotPassword(
                        "abc@gmail.com");
 
        assertEquals(
                "Entered Email Does Not Exist!",
                result);
    }
 
    // ================= FORGOT PASSWORD VERIFY =================
 
    @Test
    void forgetPasswordVerify_Success() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        String result =
                userService.forgetPaswwordVerify(
                        user.getUserEmail(),
                        "123456");
 
        assertEquals(
                "Verified Successfully",
                result);
    }
 
    @Test
    void forgetPasswordVerify_InvalidOtp() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        String result =
                userService.forgetPaswwordVerify(
                        user.getUserEmail(),
                        "999999");
 
        assertEquals(
                "Invalid OTP",
                result);
    }
 
    // ================= RESET PASSWORD =================
 
    @Test
    void verifyOtpAndResetPassword_Success() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        when(passwordEncoder.encode("newPassword"))
                .thenReturn("encodedNewPassword");
 
        String result =
                userService.verifyOtpAndResetPassword(
                        user.getUserEmail(),
                        "123456",
                        "newPassword");
 
        assertEquals(
                "Password Reset Successfully",
                result);
 
        verify(userRepo).save(user);
    }
 
    @Test
    void verifyOtpAndResetPassword_InvalidOtp() {
 
        when(userRepo.findByUserEmail(user.getUserEmail()))
                .thenReturn(Optional.of(user));
 
        String result =
                userService.verifyOtpAndResetPassword(
                        user.getUserEmail(),
                        "999999",
                        "newPassword");
 
        assertEquals(
                "Invalid OTP",
                result);
    }
 
    @Test
    void verifyOtpAndResetPassword_UserNotFound() {
 
        when(userRepo.findByUserEmail(anyString()))
                .thenReturn(Optional.empty());
 
        String result =
                userService.verifyOtpAndResetPassword(
                        "abc@gmail.com",
                        "123456",
                        "newPassword");
 
        assertEquals(
                "User Not Found",
                result);
    }
 
    // ================= GET ALL USERS =================
 
    @Test
    void getAllUsers_Test() {
 
        List<UserEntity> users =
                Arrays.asList(user);
 
        when(userRepo.findAll())
                .thenReturn(users);
 
        List<UserEntity> result =
                userService.getAllUsers();
 
        assertEquals(1, result.size());
 
        verify(userRepo).findAll();
    }
}
 