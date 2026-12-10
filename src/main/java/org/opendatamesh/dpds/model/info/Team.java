package org.opendatamesh.dpds.model.info;

import org.opendatamesh.dpds.model.core.AuthoritativeDefinition;
import org.opendatamesh.dpds.model.core.ComponentBase;
import org.opendatamesh.dpds.model.core.CustomProperty;
import org.opendatamesh.dpds.visitors.info.InfoVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * Team Object (DPDS 1.1.0): the team responsible for the data product and the roles of its members.
 * Same structure as the team object of the Bitol ODCS (v3.1+) / ODPS standards.
 */
public class Team extends ComponentBase {

    private String id;
    private String name;
    private String description;
    private List<TeamMember> members = new ArrayList<>();
    private List<String> tags = new ArrayList<>();
    private List<CustomProperty> customProperties = new ArrayList<>();
    private List<AuthoritativeDefinition> authoritativeDefinitions = new ArrayList<>();

    public void accept(InfoVisitor visitor) {
        visitor.visit(this);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<TeamMember> getMembers() {
        return members;
    }

    public void setMembers(List<TeamMember> members) {
        this.members = members;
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
