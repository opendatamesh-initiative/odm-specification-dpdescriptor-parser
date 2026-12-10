package org.opendatamesh.dpds.model.info;

import org.opendatamesh.dpds.model.core.AuthoritativeDefinition;
import org.opendatamesh.dpds.model.core.ComponentBase;
import org.opendatamesh.dpds.model.core.CustomProperty;
import org.opendatamesh.dpds.visitors.info.InfoVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Team Member Object (DPDS 1.1.0): a member of the data product's team and the role the member plays.
 * Same structure as the team member of the Bitol ODCS / ODPS standards.
 * <p>
 * {@code dateIn} and {@code dateOut} are kept as ISO-8601 date strings ({@code YYYY-MM-DD}) so that
 * descriptors round-trip unchanged.
 */
public class TeamMember extends ComponentBase {

    private String username;
    private String name;
    private String role;
    private String dateIn;
    private String dateOut;
    private String replacedByUsername;
    private String description;
    private List<String> tags = new ArrayList<>();
    private List<CustomProperty> customProperties = new ArrayList<>();
    private List<AuthoritativeDefinition> authoritativeDefinitions = new ArrayList<>();

    public void accept(InfoVisitor visitor) {
        visitor.visit(this);
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getDateIn() {
        return dateIn;
    }

    public void setDateIn(String dateIn) {
        this.dateIn = dateIn;
    }

    public String getDateOut() {
        return dateOut;
    }

    public void setDateOut(String dateOut) {
        this.dateOut = dateOut;
    }

    public String getReplacedByUsername() {
        return replacedByUsername;
    }

    public void setReplacedByUsername(String replacedByUsername) {
        this.replacedByUsername = replacedByUsername;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public List<CustomProperty> getCustomProperties() {
        return customProperties;
    }

    public void setCustomProperties(List<CustomProperty> customProperties) {
        this.customProperties = customProperties;
    }

    public List<AuthoritativeDefinition> getAuthoritativeDefinitions() {
        return authoritativeDefinitions;
    }

    public void setAuthoritativeDefinitions(List<AuthoritativeDefinition> authoritativeDefinitions) {
        this.authoritativeDefinitions = authoritativeDefinitions;
    }
}
