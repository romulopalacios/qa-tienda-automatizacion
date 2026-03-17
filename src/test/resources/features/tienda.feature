# language: es
@regresion
Característica: Product - Store

  Esquema del escenario: Validación del precio de un producto
    Dado estoy en la página de la tienda
    Y me logueo con mi usuario "<usuario>" y clave "<clave>"
    Cuando navego a la categoria "<categoria>" y subcategoria "<subcategoria>"
    Y agrego 2 unidades del primer producto al carrito
    Entonces valido en el popup la confirmación del producto agregado
    Y valido en el popup que el monto total sea calculado correctamente
    Cuando finalizo la compra
    Entonces valido el titulo de la pagina del carrito
    Y vuelvo a validar el calculo de precios en el carrito

    Ejemplos:
      | usuario                 | clave       | categoria | subcategoria |
      # 1. Caso Exitoso
      | tu_correo_real@test.com | TuClave123  | Clothes   | Men          |
      # 2. Caso Fallido por Login
      | correo_invalido@test.com| 12345       | Clothes   | Men          |
      # 3. Caso Fallido por Categoría Inexistente
      | tu_correo_real@test.com | TuClave123  | Autos     | Men          |