Feature: Inicio de sesión en CiberEnvíos

  @login
  Scenario: Ingreso exitoso
    Given que Ana abre CiberEnvíos
    When ingresa sus credenciales "ana" y "Cibertec123"
    Then debería ver el saludo "Hola, Ana Flores"

  @login
  Scenario Outline: Validaciones de inicio de sesión
    Given que Ana abre CiberEnvíos
    When ingresa sus credenciales "<usuario>" y "<clave>"
    Then debería ver el mensaje de error "<mensaje>"
    And debería permanecer en el login

    Examples:
      | usuario | clave       | mensaje                      |
      |         | Cibertec123 | El usuario es obligatorio    |
      | ana     |             | La contraseña es obligatoria |
      | ana     | ClaveMala1  | Credenciales inválidas       |
