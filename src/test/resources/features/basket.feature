@sanity @basket
Feature: Carrito y compra

  Scenario: Agregar producto al carrito y comprar
    Given que estoy logueado
    And abro la tienda
    When agrego un producto al carrito
    And realizo el checkout usando mi dirección y tarjeta guardadas
    Then debo ver la confirmación del pedido
