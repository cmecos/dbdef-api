package com.cmecos.dbdef_api.utils.log;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.mockStatic;

import org.aspectj.lang.Signature;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.slf4j.LoggerFactory;
import org.springframework.core.env.Environment;

import com.cmecos.dbdef_api.utils.advice.AdviceBase;
import com.cmecos.dbdef_api.utils.advice.AdviceBaseDebug;
import com.cmecos.dbdef_api.utils.i18n.I18n;

@ExtendWith(MockitoExtension.class)
class LogTest {

  @Mock
  private Environment environment;

  @Mock
  private I18n i18n;

  @Mock
  private Signature signature;

  private Log log;

  @BeforeEach
  void setup() throws LogException {
    // precondition
    given(environment.getProperty("app.name")).willReturn("testApp");
    // action
    log = new Log(environment);
  }

  @Test
  @DisplayName("Log Test: Log Null.")
  void logNullTest() {
    System.out.println("Log Test: Log Null.");
    try (MockedStatic<LoggerFactory> loggerFactory = mockStatic(LoggerFactory.class)) {
      // precondition
      loggerFactory.when(() -> LoggerFactory.getLogger("dbdef-api")).thenReturn(null);
      // action
      LogException e = catchThrowableOfType(LogException.class, () -> log = new Log(environment));
      // verify
      assertThat(e)
          .isInstanceOf(LogException.class)
          .hasMessageContaining("err_log_null");
    }
  }

  @Test
  @DisplayName("Log Test: LogException.")
  void logExceptionTest() {
    System.out.println("Log Test: LogException.");
    // precondition
    given(environment.getProperty("app.name")).willReturn(null);
    // action
    LogException e = catchThrowableOfType(LogException.class, () -> log = new Log(environment));
    // verify
    assertThat(e)
        .isInstanceOf(LogException.class)
        .hasMessageContaining("err_log");
  }

  @Test
  @DisplayName("Log Test: write.")
  void writeTest() {
    System.out.println("Log Test: write.");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd/MM/yyyy HH:mm:ss");
    // action
    AdviceBase adviceBase = new AdviceBaseDebug(environment, i18n, "code123", "Test message");
    log.write("PACKCAGE", "CLASS", "METHOD", adviceBase);
    // verify
    assertThat(log).isNotNull();
  }

  @Test
  @DisplayName("Log Test: write signature.")
  void writeSignatureTest() {
    System.out.println("Log Test. write signature");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd/MM/yyyy HH:mm:ss");
    given(signature.getDeclaringTypeName()).willReturn("package.class.method");
    // action
    AdviceBase adviceBase = new AdviceBaseDebug(environment, i18n, "code123", "Test message");
    log.write(signature, adviceBase);
    // verify
    assertThat(log).isNotNull();
  }

  @Test
  @DisplayName("Log Test: write adviceBase.")
  void writeAdviceTest() {
    System.out.println("Log Test: write adviceBase.");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd/MM/yyyy HH:mm:ss");
    // action
    AdviceBase adviceBase = new AdviceBaseDebug(environment, i18n, "code123", "Test message");
    log.write(adviceBase.addArgument("key", "value"));
    // verify
    assertThat(log).isNotNull();
  }
}
