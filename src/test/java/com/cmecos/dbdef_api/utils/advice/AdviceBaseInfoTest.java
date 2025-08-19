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
class AdviceBaseInfoTest {

  @Mock
  private Environment environment;
  @Mock
  private I18n i18n;

  private AdviceBase adviceBase;

  @Test
  @DisplayName("AdviceBaseInfo Test. constructor with message")
  void adviceBaseInfoConstructorTest1() {
    System.out.println("AdviceBaseInfo Test. constructor with message");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd-MM-yyyy HH:mm:ss");
    // action
    adviceBase = new AdviceBaseInfo(environment, i18n, "Test message");
    // verify
    assertThat(adviceBase.getType()).isEqualTo("INFO");
    assertThat(adviceBase.getCode()).isEqualTo("200");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
    assertThat(adviceBase.getDate()).isNotNull();
  }

  @Test
  @DisplayName("AdviceBaseInfo Test. constructor with code and message")
  void adviceBaseInfoConstructorTest2() {
    System.out.println("AdviceBaseInfo Test. constructor with code and message");
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd-MM-yyyy HH:mm:ss");
    // action
    adviceBase = new AdviceBaseInfo(environment, i18n, "201", "Test message");
    // verify
    assertThat(adviceBase.getType()).isEqualTo("INFO");
    assertThat(adviceBase.getCode()).isEqualTo("201");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
    assertThat(adviceBase.getDate()).isNotNull();
  }
}