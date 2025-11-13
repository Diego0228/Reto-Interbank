package org.example.retointerbank.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.FILTER_TAGS_PROPERTY_NAME; // agregado para filtrar por tags

@Suite
@IncludeEngines("cucumber")
// Apunta al directorio base de features en lugar de un feature inexistente en "search"
@SelectClasspathResource("features/compra_chaquetas.feature")
// Plugin Serenity + pretty. Se puede ajustar según necesidad de reporte.
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "io.cucumber.core.plugin.SerenityReporterParallel,pretty")
// Filtro de tags: ejecutará solo escenarios marcados con @checkout o @precio_total
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@solo")
public class CucumberTestSuite {
    // Si deseas ejecutar todos los escenarios, comenta la línea de FILTER_TAGS_PROPERTY_NAME
    // Para pasar tags dinámicamente por Maven: mvn test -Dcucumber.filter.tags="@checkout"
}