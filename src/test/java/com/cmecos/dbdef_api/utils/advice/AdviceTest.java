package com.cmecos.dbdef_api.utils.advice;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;

import com.cmecos.dbdef_api.utils.i18n.I18n;

@ExtendWith(MockitoExtension.class)
class AdviceTest {

  @Mock
  private Environment environment;

  @Mock
  private I18n i18n;

  @BeforeEach
  void setup() {
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd-MM-yyyy HH:mm:ss");
    //action
    new Advice(environment, i18n);
  }

  @Test
  @DisplayName("Advice Test: debug test.")
  void debugTest() {
    System.out.println("Advice Test. debug test");
    // action
    AdviceBase adviceBase = Advice.debug("Test message");
    // verify
    assertThat(adviceBase).isInstanceOf(AdviceBaseDebug.class);
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
  }

  @Test
  @DisplayName("Advice Test: debug code test.")
  void debugCodeTest() {
    System.out.println("Advice Test. debug code test");
    // action
    AdviceBase adviceBase = Advice.debug("code123", "Test message");
    // verify
    assertThat(adviceBase).isInstanceOf(AdviceBaseDebug.class);
    assertThat(adviceBase.getCode()).isEqualTo("code123");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
  }

  @Test
  @DisplayName("Advice Test: info test.")
  void infoTest() {
    System.out.println("Advice info. debug test");
    // action
    AdviceBase adviceBase = Advice.info("Test message");
    // verify
    assertThat(adviceBase).isInstanceOf(AdviceBaseInfo.class);
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
  }

  @Test
  @DisplayName("Advice Test: debug info test.")
  void infoCodeTest() {
    System.out.println("Advice Test. info code test");
    // action
    AdviceBase adviceBase = Advice.info("code123", "Test message");
    // verify
    assertThat(adviceBase).isInstanceOf(AdviceBaseInfo.class);
    assertThat(adviceBase.getCode()).isEqualTo("code123");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
  }

  @Test
  @DisplayName("Advice Test: warn test.")
  void warnTest() {
    System.out.println("Advice Test. warn test");
    // action
    AdviceBase adviceBase = Advice.warn("Test message");
    // verify
    assertThat(adviceBase).isInstanceOf(AdviceBaseWarn.class);
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
  }

  @Test
  @DisplayName("Advice Test: warn code test.")
  void warnCodeTest() {
    System.out.println("Advice Test. warn code test");
    // action
    AdviceBase adviceBase = Advice.warn("code123", "Test message");
    // verify
    assertThat(adviceBase).isInstanceOf(AdviceBaseWarn.class);
    assertThat(adviceBase.getCode()).isEqualTo("code123");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
  }

  @Test
  @DisplayName("Advice Test: error test.")
  void errorTest() {
    System.out.println("Advice Test. error test");
    // action
    AdviceBase adviceBase = Advice.error("Test message");
    // verify
    assertThat(adviceBase).isInstanceOf(AdviceBaseError.class);
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
  }

  @Test
  @DisplayName("Advice Test: error code test.")
  void errorCodeTest() {
    System.out.println("Advice Test. error code test");
    // action
    AdviceBase adviceBase = Advice.error("code123", "Test message");
    // verify
    assertThat(adviceBase).isInstanceOf(AdviceBaseError.class);
    assertThat(adviceBase.getCode()).isEqualTo("code123");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
  }
}