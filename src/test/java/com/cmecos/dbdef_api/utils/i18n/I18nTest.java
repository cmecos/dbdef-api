package com.cmecos.dbdef_api.utils.i18n;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowableOfType;
import static org.mockito.BDDMockito.given;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.core.env.Environment;

@ExtendWith(MockitoExtension.class)
class I18nTest {

  @Mock
  private Environment environment;

  private I18n i18n;

  @Test
  @DisplayName("I18n Test: init test.")
  void i18nTest() throws I18nException {
    System.out.println("I18n Test: init test.");
    // precondition
    given(environment.getProperty("app.language")).willReturn("es");
    given(environment.getProperty("app.country")).willReturn("ES");
    given(environment.getProperty("app.i18n-file")).willReturn("i18n/messages");
    given(environment.getProperty("app.charset-name")).willReturn("UTF-8");
    // action
    i18n = new I18n(environment);
    // verify
    assertThat(i18n.getSource()).isNotNull();
  }

  @Test
  @DisplayName("I18n Test: I18nException.")
  void logExceptionTest() {
    System.out.println("I18n Test: I18nException.");
    // action
    I18nException e = catchThrowableOfType(I18nException.class, () -> i18n = new I18n(environment));
    // verify
    assertThat(e)
        .isInstanceOf(I18nException.class)
        .hasMessageContaining("err_i18n");
  }
}