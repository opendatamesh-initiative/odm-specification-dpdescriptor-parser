package org.opendatamesh.dpds.model.core;

/**
 * Authoritative Definition Object (DPDS 1.1.0): a link to a source that provides more details on the element it
 * belongs to. Same structure as the authoritative definition of the Bitol ODCS / ODPS standards.
 */
public class AuthoritativeDefinition extends ComponentBase {

    private String url;
    private String type;
    private String description;

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
