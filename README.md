# 🛒 Automatización de Pruebas de Regresión - Store Online

Este proyecto consiste en un Framework de Automatización robusto diseñado para validar el flujo de compra y la estabilidad de la tienda en línea [QALab Store](https://qalab.bensg.com/store). 

La misión principal es identificar defectos en la autenticación, navegación de categorías y el cálculo de precios en el carrito de compras, funcionando como una suite de regresión diaria.

## 🛠️ Tecnologías y Herramientas
* **Lenguaje:** Java 17
* **Gestor de Dependencias:** Maven
* **Framework de Pruebas:** JUnit 4
* **Automatización Web:** Selenium WebDriver (v4.41.0)
* **BDD:** Cucumber con Gherkin (en español)
* **Patrón de Diseño:** Page Object Model (POM)
* **Reportes:** ExtentReports (PDF & HTML)

## 🏗️ Arquitectura del Proyecto
Se aplicó una estructura modular para garantizar la escalabilidad y el mantenimiento del código:
* `src/test/java/page`: Contiene las clases con los localizadores (XPaths dinámicos) y acciones de cada página.
* `src/test/java/step`: Contiene la lógica que conecta los pasos de Gherkin con el código Java (incluye Hooks para manejo de driver).
* `src/test/java/runner`: Clase principal para ejecutar los escenarios de prueba.
* `src/test/resources/features`: Escenarios de prueba escritos en lenguaje natural (Gherkin).

## 🚀 Escenarios Automatizados
Se implementó un **Scenario Outline** para cubrir los siguientes casos de prueba:
1. **Caso Exitoso:** Login correcto, navegación por categorías y validación de precios en carrito.
2. **Login Fallido:** Validación de la robustez del sistema ante credenciales inválidas.
3. **Categoría Inexistente:** Validación de que el flujo se detiene correctamente si no se encuentra un producto.

## 📊 Evidencias
Al finalizar la ejecución, el framework genera automáticamente un reporte detallado en la siguiente ruta:
`test-output/Reporte_QA_Tienda.pdf`

---
**Autor:** Rómulo Palacios  
**Proyecto:** Evaluación de Automatización Web - QA Innovation Lab (NTT DATA)
