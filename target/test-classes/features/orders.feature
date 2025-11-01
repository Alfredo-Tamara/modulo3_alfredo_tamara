@sanity @orders
Feature: Historial de órdenes

  Scenario: Ver historial de órdenes
    Given que estoy logueado
    And navego a "https://juice-shop.herokuapp.com/#/order-history"
    Then debo ver mi última orden
