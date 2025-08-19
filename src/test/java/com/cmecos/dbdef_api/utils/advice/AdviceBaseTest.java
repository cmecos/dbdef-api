package com.cmecos.dbdef_api.utils.advice;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;
import org.springframework.validation.FieldError;

import com.cmecos.dbdef_api.utils.i18n.I18n;

@ExtendWith(MockitoExtension.class)
class AdviceBaseTest {

  @Mock
  private Environment environment;
  @Mock
  private I18n i18n;

  private AdviceBase adviceBase;

  @BeforeEach
  void setup() {
    // precondition
    given(environment.getProperty("app.datetime-format")).willReturn("dd-MM-yyyy HH:mm:ss");
    //given(i18n.getSource().getMessage(anyString(), any(), any())).willAnswer(invocation -> invocation.getArgument(0))
    given(i18n.getLocale()).willReturn(null);
    // action
    adviceBase = new AdviceBaseDebug(environment, i18n, "Test message");
  }

  @Test
  @DisplayName("AdviceBase Test. setup test")
  void setupTest() {
    System.out.println("AdviceBase Test. setup test");
    // action
    adviceBase.setup("DEBUG", "100", "Test message");
    // verify
    assertThat(adviceBase.getType()).isEqualTo("DEBUG");
    assertThat(adviceBase.getCode()).isEqualTo("100");
    assertThat(adviceBase.getMessage()).isEqualTo("Test message");
    assertThat(adviceBase.getDate()).isNotNull();
  }

  @Test
  @DisplayName("AdviceBase Test: addArgument test.")
  void addArgumentTest() {
    System.out.println("AdviceBase Test. addArgument test");
    // action
    adviceBase.addArgument("key", "value");
    // verify
    assertThat(adviceBase.getArgument("key")).isEqualTo("value");
  }

  @Test
  @DisplayName("AdviceBase Test: addArgument keyPos test.")
  void addArgumentKeyPosTest() {
    System.out.println("AdviceBase Test. addArgument keyPos test");
    // action
    adviceBase.addArgument("key", "value", 1);
    // verify
    assertThat(adviceBase.getArgument("key(1)")).isEqualTo("value");
  }

  @Test
  @DisplayName("AdviceBase Test: addSignatureArguments test.")
  void addSignatureArgumentsTest() {
    System.out.println("AdviceBase Test. addSignatureArguments test");
    // action
    adviceBase.addSignatureArguments(new Object[] {"value1", "value2"});
    // verify
    assertThat(adviceBase.getArgument("msg_argument(1)")).isEqualTo("value1");
    assertThat(adviceBase.getArgument("msg_argument(2)")).isEqualTo("value2");
  }

  @Test
  @DisplayName("AdviceBase Test: addValidationArguments test.")
  void addValidationArgumentsTest() {
    System.out.println("AdviceBase Test. addValidationArguments test");
    // action
    FieldError fieldError1 = new FieldError("objectName", "field1", "defaultMessage1");
    FieldError fieldError2 = new FieldError("objectName", "field2", "defaultMessage2");
    adviceBase.addValidationArguments(List.of(fieldError1, fieldError2));
    // verify
    System.out.println(adviceBase.toString());
    assertThat(adviceBase.getArgument("field1")).isEqualTo("defaultMessage1");
    assertThat(adviceBase.getArgument("field2")).isEqualTo("defaultMessage2");
  }

  @Test
  @DisplayName("AdviceBase Test. toString test")
  void testToString() {
    System.out.println("AdviceBase Test: toString test.");
    // action
    adviceBase.setup("DEBUG", "100", "Test message");
    String result = adviceBase.toString();
    // verify
    assertThat(result).isNotNull().contains("100").contains("DEBUG").contains("Test message");
  }
}
