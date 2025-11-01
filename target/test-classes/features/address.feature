@sanity @address
Feature: Gestión de direcciones

  Scenario: Agregar una dirección
    Given que estoy logueado
    And navego a "https://juice-shop.herokuapp.com/#/address/saved"
    When agrego una nueva dirección válida
    Then debo ver la dirección listada
