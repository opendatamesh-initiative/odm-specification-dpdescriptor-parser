package org.opendatamesh.dpds.model.core;

import com.fasterxml.jackson.databind.JsonNode;

/**
 * Custom Property Object (DPDS 1.1.0): a key/value pair that adds a property not defined by the specification.
 * Same structure as the custom property of the Bitol ODCS / ODPS standards.
 */
public class CustomProperty extends ComponentBase {

    private String property;
    private JsonNode value;
    private String description;

    public String getProperty() {
        return property;
    }

    public void setProperty(String property) {
        this.property = property;
    }

    public JsonNode getValue() {
        return value;
    }

    public void setValue(JsonNode value) {
        this.value = value;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
