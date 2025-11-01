@sanity @payment
Feature: Métodos de pago

  Scenario: Agregar tarjeta de crédito
    Given que estoy logueado
    And navego a "https://juice-shop.herokuapp.com/#/saved-payment-methods"
    When agrego una tarjeta de pruebas válida
    Then debo ver la tarjeta guardada
