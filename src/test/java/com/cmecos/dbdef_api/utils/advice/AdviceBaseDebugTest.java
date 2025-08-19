package com.cmecos.dbdef_api.utils.advice;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;

import com.cmecos.dbdef_api.utils.i18n.I18n;

@ExtendWith(MockitoExtension.class)
class AdviceBaseDebugTest {

  @Mock
  private Environment environment;
  @Mock
  private I18n i18n;

  private AdviceBase adviceBase;

  @Test
  @DisplayName("AdviceBaseDebug Test. constructor with message")
  void adviceBaseDebugConstructorTest1() {
    System.out.println("AdviceBaseDebug Test. constructor with message");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd-MM-yyyy HH:mm:ss");
    // action
    adviceBase = new AdviceBaseDebug(environment, i18n, "Test message");
    // verify
    assertThat(adviceBase.getType()).isEqualTo("DEBUG");
    assertThat(adviceBase.getCode()).isEqualTo("100");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
    assertThat(adviceBase.getDate()).isNotNull();
  }

  @Test
  @DisplayName("AdviceBaseDebug Test. constructor with code and message")
  void adviceBaseDebugConstructorTest2() {
    System.out.println("AdviceBaseDebug Test. constructor with code and message");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd-MM-yyyy HH:mm:ss");
    // action
    adviceBase = new AdviceBaseDebug(environment, i18n, "101", "Test message");
    // verify
    assertThat(adviceBase.getType()).isEqualTo("DEBUG");
    assertThat(adviceBase.getCode()).isEqualTo("101");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
    assertThat(adviceBase.getDate()).isNotNull();
  }
}