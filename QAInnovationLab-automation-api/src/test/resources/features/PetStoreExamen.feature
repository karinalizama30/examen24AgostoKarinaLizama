Feature: Store

  @probando
  Scenario Outline: Crear orden
    Given pongo la URL "https://petstore.swagger.io/v2/"
    When creo orden id <id>, petId <petId>, quantity <quantity>, shipDate <shipDate>, status <status>, complete <complete>
    Then validar respuestaorder sea <statusCode>
    Examples:
      | id | petId | quantity | shipDate                   | status   | complete | statusCode |
      | 6  | 1     | 6        | "2025-08-24T16:15:57.120Z" | "placed" | "true"   | 200        |
      | 8  | 1     | 8        | "2025-08-24T16:15:57.120Z" | "placed" | "true"   | 200        |
      | 10 | 1     | 10       | "2025-08-24T16:15:57.120Z" | "placed" | "true"   | 200        |



  @probando
  Scenario Outline: Consultar order
    Given pongo la URL "https://petstore.swagger.io/v2/"
    When consulto la orden idOrden <orden>
    Then validar respuesta sea <code>
    Examples:
      | orden | code |
      | 1     | 200  |
      | 5     | 200  |
      | 6     | 200  |
      | 7     | 200  |
      | 8     | 200  |
      | 10    | 200  |