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
class AdviceBaseWarnTest {

  @Mock
  private Environment environment;
  @Mock
  private I18n i18n;

  private AdviceBase adviceBase;

  @Test
  @DisplayName("AdviceBaseWarn Test. constructor with message")
  void adviceBaseWarnConstructorTest1() {
    System.out.println("AdviceBaseWarn Test. constructor with message");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd-MM-yyyy HH:mm:ss");
    // action
    adviceBase = new AdviceBaseWarn(environment, i18n, "Test message");
    // verify
    assertThat(adviceBase.getType()).isEqualTo("WARN");
    assertThat(adviceBase.getCode()).isEqualTo("300");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
    assertThat(adviceBase.getDate()).isNotNull();
  }

  @Test
  @DisplayName("AdviceBaseWarn Test. constructor with code and message")
  void adviceBaseWarnConstructorTest2() {
    System.out.println("AdviceBaseWarn Test. constructor with code and message");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd-MM-yyyy HH:mm:ss");
    // action
    adviceBase = new AdviceBaseWarn(environment, i18n, "301", "Test message");
    // verify
    assertThat(adviceBase.getType()).isEqualTo("WARN");
    assertThat(adviceBase.getCode()).isEqualTo("301");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
    assertThat(adviceBase.getDate()).isNotNull();
  }
}