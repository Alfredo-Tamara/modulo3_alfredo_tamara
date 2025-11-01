@sanity @login
Feature: Login

  Scenario: Iniciar sesión con usuario registrado
    Given que estoy en "https://juice-shop.herokuapp.com/#/login"
    When inicio sesión con mis credenciales
    Then debo ver el nombre del usuario en la esquina superior
