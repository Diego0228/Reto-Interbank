# Reto Técnico Interbank - Automatización con Serenity BDD

[![Java](https://img.shields.io/badge/Java-17-orange.svg)](https://www.oracle.com/java/)
[![Serenity BDD](https://img.shields.io/badge/Serenity%20BDD-4.3.2-blue.svg)](https://serenity-bdd.info/)
[![Cucumber](https://img.shields.io/badge/Cucumber-7.31.0-green.svg)](https://cucumber.io/)

## Descripción del Proyecto

Proyecto de automatización de pruebas E2E para la tienda virtual **SHOP** (https://shop.polymer-project.org/) utilizando:
- **Serenity BDD** con el patrón **Screenplay**
- **Cucumber** para BDD con Gherkin
- **Shadow DOM handling** para elementos web complejos
- **Manejo de datos CSV** para Test Data Management (TDM)

### Aplicación bajo prueba
**SHOP** es una Progressive Web App (PWA) construida con Web Components y Polymer, que incluye:
- Shadow DOM en múltiples niveles
- Navegación dinámica
- Carrito de compras
- Proceso de checkout completo

---

##  Stack Tecnológico

| Tecnología | Versión | Propósito |
|------------|---------|-----------|
| **Java** | 17 | Lenguaje de programación |
| **Maven** | 3.6+ | Gestor de dependencias y build |
| **Serenity BDD** | 4.3.2 | Framework de automatización y reportes |
| **Cucumber** | 7.31.0 | BDD y Gherkin |
| **JUnit Platform** | 1.10.0 | Motor de ejecución de tests |
| **Selenium WebDriver** | 4.38.0 | Automatización web |
| **Apache Commons CSV** | 1.10.0 | Manejo de datos CSV |

---

## Estructura del Proyecto

```
Reto-Interbank/
├── src/
│   ├── main/java/
│   └── test/
│       ├── java/org/example/retointerbank/
│       │   ├── model/           # Modelos de datos (ChaquetaInfo)
│       │   ├── navigation/      # Utilidades de navegación (NavigateTo)
│       │   ├── questions/       # Questions de Screenplay (PrecioTotalQuestion)
│       │   ├── runners/         # Runners de Cucumber (RunCucumberTest)
│       │   ├── steps/           # Step Definitions
│       │   ├── tasks/           # Tasks de Screenplay
│       │   ├── ui/
│       │   │   ├── base/       # BasePage con utilidades comunes
│       │   │   └── *.java      # PageObjects (ShopHomePage, ShopPage)
│       │   └── utils/          # Utilidades (CsvReaderUtil)
│       └── resources/
│           ├── data/           # Archivos CSV de datos de prueba
│           ├── features/       # Archivos .feature de Cucumber
│           └── serenity.conf   # Configuración de Serenity
├── pom.xml
└── README.md
```

---

## Escenarios Implementados

### Escenario 1: Validación de Precio Total
```gherkin
Escenario: Agregar chaqueta para hombre (XL) y mujer (S) y validar el precio total
  Dado que Carlos abre la tienda SHOP
  Cuando él agrega una chaqueta de "hombre" talla "XL"
  Y él agrega una chaqueta de "mujer" talla "S"
  Entonces él verifica que el precio total debe ser "$XX.XX"
```

### Escenario 2: Proceso de Checkout
```gherkin
Escenario: Agregar chaqueta para hombre (L) y mujer (XS) y realizar el Checkout
  Dado que Lucía abre la tienda SHOP
  Cuando ella agrega una chaqueta de "hombre" talla "L"
  Y ella agrega una chaqueta de "mujer" talla "XS"
  Y ella realiza el checkout
  Entonces ella verifica que el proceso de compra finaliza correctamente
```

### Escenario 3: Pruebas Parametrizadas con CSV (Incluye Negativas)
```gherkin
Escenario: Agregar chaquetas desde CSV y validar pruebas negativas
  Dado que Roberto abre la tienda SHOP
  Cuando él agrega chaquetas desde el archivo "src/test/resources/data/chaquetas.csv"
  Entonces él verifica que solo se agregaron las chaquetas válidas
```

---

## Archivo CSV de Datos de Prueba

**Ubicación**: `src/test/resources/data/chaquetas.csv`

**Formato**:
```csv
genero,talla,precio,valida
hombre,XL,$45.00,true
mujer,S,$40.00,true
hombre,L,$43.00,true
mujer,XS,$39.00,true
hombre,ZZ,$50.00,false
mujer,YYY,$55.00,false
```

**Columnas**:
- `genero`: hombre | mujer
- `talla`: XL, L, S, XS, etc.
- `precio`: Precio unitario (para validaciones futuras)
- `valida`: true = prueba positiva | false = prueba negativa

---

## Instalación y Configuración

### Prerrequisitos
- Java JDK 17+
- Maven 3.6+
- Google Chrome (última versión)
- Git

### Pasos de Instalación

1. **Clonar el repositorio**
```bash
git clone <url-del-repositorio>
cd Reto-Interbank
```

2. **Instalar dependencias**
```bash
mvn clean install
```

3. **Verificar configuración**
```bash
mvn verify
```

---

## Ejecución de Pruebas

### Ejecutar todas las pruebas (genera reportes Serenity automáticamente)
```bash
mvn clean verify
```
Esto compila, ejecuta los escenarios Cucumber con el runner `CucumberTestSuite` y luego genera el reporte en:
```
target/site/serenity/index.html
```

### Filtrar por tags (dos formas)
1. Usando propiedad Maven (recomendado, no editar código):
```bash
mvn -Dcucumber.filter.tags="@solo" clean verify
```
(Nota: Coloca la propiedad antes de las fases para evitar que PowerShell interprete mal la cadena.)

2. Definiendo un tag fijo en el runner (edición puntual):
En `CucumberTestSuite.java` puedes agregar el atributo `tags`:
```java
@CucumberOptions(
  features = "src/test/resources/features",
  glue = "org.example.retointerbank.steps",
  plugin = {"pretty"},
  tags = "@solo"
)
```
Pero esto obliga a recompilar si cambias el filtro; por eso se recomienda el uso de `-Dcucumber.filter.tags`.

### Ejemplos de combinaciones de tags
```bash
mvn -Dcucumber.filter.tags="@solo" clean verify              # Solo escenarios con @solo
mvn -Dcucumber.filter.tags="@solo or @checkout" clean verify # Escenarios con cualquiera de los dos
mvn -Dcucumber.filter.tags="@negativo and not @solo" clean verify # Escenarios @negativo excluyendo @solo
```

### Generar solo el reporte nuevamente (sin re-ejecutar si ya hay resultados)
```bash
mvn serenity:aggregate
```

### Ver el reporte
Abrir en navegador:
```
target/site/serenity/index.html
```

### Verificar que los escenarios se detectan
Si sospechas que no se ejecutan:
1. Revisa que el feature esté en `src/test/resources/features/`.
2. Confirma que el runner es `CucumberTestSuite` y coincide con el patrón de Surefire (`*TestSuite`).
3. Ejecuta sin filtros:
```bash
mvn clean verify
```
4. Luego aplica el filtro de tags.

---

## Reportes

### Serenity Reports
Después de ejecutar las pruebas, abre el reporte:
```bash
target/site/serenity/index.html
```

**Incluye**:
- Resumen ejecutivo de pruebas
- Resultados por escenario
- Screenshots de cada paso
- Timeline de ejecución
- Cobertura de requisitos

---

## Patrón Screenplay Implementado

### Componentes Clave

**Tasks** (Alto nivel - Flujos de negocio):
- `AbrirLaTiendaTask` - Abrir la tienda
- `AgregarChaquetaTask` - Agregar producto al carrito
- `AgregarChaquetasDesdeCsvTask` - Agregar múltiples desde CSV
- `RealizarCheckoutTask` - Proceso de checkout

**Questions** (Consultas):
- `PrecioTotalQuestion` - Obtener precio total del carrito

**PageObjects** (Elementos de UI):
- `ShopHomePage` - Página principal
- `ShopPage` - Targets de elementos
- `BasePage` - Clase base con utilidades

**Navigation** (Navegación):
- `NavigateTo` - Utilidad genérica de navegación

---

## Configuración

### serenity.conf
```hocon
serenity {
    take.screenshots = AFTER_EACH_STEP
    restart.browser.for.each = feature
}

headless.mode = false
webdriver {
  driver = chrome
  base.url = "https://shop.polymer-project.org/"
  autodownload = true
  capabilities {
    browserName = "chrome"
    acceptInsecureCerts = true
    "goog:chromeOptions" {
      args = [
        "remote-allow-origins=*",
        "--start-maximized",
        "disable-infobars",
        "disable-gpu"
      ]
    }
  }
}
```

---

## Buenas Prácticas Aplicadas

### Principios SOLID
- **S**ingle Responsibility - Cada clase tiene una única responsabilidad
- **O**pen/Closed - Extensible sin modificar código existente
- **L**iskov Substitution - PageObjects intercambiables
- **I**nterface Segregation - Métodos específicos
- **D**ependency Inversion - Dependencia de abstracciones

### Código Limpio
- Nomenclatura descriptiva en español
- Separación de responsabilidades
- DRY (Don't Repeat Yourself)
- JavaDoc en clases y métodos públicos
- Manejo de excepciones apropiado

### Screenplay Pattern
- Actors (Actores con nombres y pronombres)
- Tasks (Flujos de negocio de alto nivel)
- Questions (Consultas al sistema)
- Interactions (Acciones atómicas)

### Estrategias de Testing
- Esperas explícitas (waitForPageToLoad)
- Localizadores robustos (CSS Selectors)
- Data-Driven Testing (CSV)
- Pruebas positivas y negativas
- Assertions claras y descriptivas

---

## 📋 Criterios de Evaluación Cumplidos

| Criterio | Notas                      |
|----------|----------------------------|
| Implementación Screenplay | Tasks, Questions, PageObjects correctamente estructurados |
| Calidad del código | SOLID, Clean Code, JavaDoc |
| Escenarios Gherkin | 3 escenarios claros y comprensibles |
| Manejo de CSV | TDM con Apache Commons CSV |
| Localizadores | CSS Selectors en ShopPage.java |
| Assertions | Validaciones en Questions y Steps |
| Sincronización | waitForPageToLoad, esperas explícitas |
| Reportes Serenity | Configurados y funcionales |

---

## Troubleshooting

### Error: "ChromeDriver not found"
```bash
# Serenity descargará automáticamente el driver compatible
# Si persiste, verifica que Chrome esté actualizado
```

### Error: "CSV not found"
```bash
# Verifica la ruta relativa desde el root del proyecto
# Debe ser: src/test/resources/data/chaquetas.csv
```

### Tests fallan por timeouts
```bash
# Aumenta el timeout en BasePage.java
protected static final int LONG_TIMEOUT_SECONDS = 60;
```

---

## Contacto

**Desarrollador**: Reto Interbank  
**Fecha**: Noviembre 2025  
**Versión**: 1.0

---

## 🎉 Entregables Completados

Proyecto estructurado en Serenity BDD con Screenplay  
Código fuente organizado y documentado  
3 escenarios de prueba implementados  
Manejo de datos CSV para TDM  
Pruebas negativas implementadas  
README con instrucciones claras  
Reportes de Serenity configurados  
Buenas prácticas aplicadas
