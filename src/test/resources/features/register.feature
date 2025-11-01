@sanity @register
Feature: Registro de usuario

  Scenario: Registrar usuario nuevo
    Given que estoy en "https://juice-shop.herokuapp.com/#/register"
    When registro un usuario con email único y password válido
    Then debo ver el mensaje "Registration completed successfully"
