Feature: Login
  Para verificar que el usuario pueda iniciar sesión correctamente

  Scenario: Inicio de sesión válido
    Given el usuario está en la página de login
    When ingresa "tomsmith" y "SuperSecretPassword!"
    Then se muestra la pantalla principal