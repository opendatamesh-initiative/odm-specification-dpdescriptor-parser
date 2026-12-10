package org.opendatamesh.dpds.model.info;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.opendatamesh.dpds.extensions.ComponentBaseExtendedConverter;
import org.opendatamesh.dpds.model.DataProductVersion;
import org.opendatamesh.dpds.model.core.ComponentBase;
import org.opendatamesh.dpds.parser.Parser;
import org.opendatamesh.dpds.parser.ParserFactory;
import org.opendatamesh.dpds.visitors.info.InfoVisitor;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import static org.assertj.core.api.Assertions.assertThat;

class TeamRoundTripTest {

    private final ObjectMapper mapper = new ObjectMapper();

    @Test
    void deserializeAndSerializeDescriptorWithTeam() throws Exception {
        JsonNode root = read("data_product_descriptor_v1_1_0_with_team.json");

        Parser parser = ParserFactory.getParser();
        DataProductVersion dpv = parser.deserialize(root);

        assertThat(dpv.getDataProductDescriptor()).isEqualTo("1.1.0");
        assertThat(dpv.getInfo().getOwner().getId()).isEqualTo("john.doe@company.com");

        Team team = dpv.getInfo().getTeam();
        assertThat(team).isNotNull();
        assertThat(team.getId()).isEqualTo("sales-analytics");
        assertThat(team.getName()).isEqualTo("Sales Analytics");
        assertThat(team.getDescription()).isEqualTo("Team responsible for the sales orders data product");
        assertThat(team.getTags()).containsExactly("sales", "analytics");
        assertThat(team.getCustomProperties()).hasSize(2);
        assertThat(team.getCustomProperties().get(0).getProperty()).isEqualTo("costCenter");
        assertThat(team.getCustomProperties().get(0).getValue().asText()).isEqualTo("CC-001");
        assertThat(team.getCustomProperties().get(1).getValue().asInt()).isEqualTo(4);
        assertThat(team.getAuthoritativeDefinitions()).hasSize(1);
        assertThat(team.getAuthoritativeDefinitions().get(0).getType()).isEqualTo("teamPage");
        assertThat(team.getAdditionalProperties()).containsOnlyKeys("x-team-extension");
        assertThat(team.getMembers()).hasSize(4);

        TeamMember steward = team.getMembers().get(1);
        assertThat(steward.getUsername()).isEqualTo("jane.smith@company.com");
        assertThat(steward.getName()).isEqualTo("Jane Smith");
        assertThat(steward.getRole()).isEqualTo("data steward");
        assertThat(steward.getDateIn()).isEqualTo("2026-01-10");
        assertThat(steward.getDateOut()).isNull();
        assertThat(steward.getTags()).containsExactly("steward");
        assertThat(steward.getCustomProperties()).hasSize(1);
        assertThat(steward.getAuthoritativeDefinitions()).hasSize(1);
        assertThat(steward.getAdditionalProperties()).containsOnlyKeys("x-member-extension");

        TeamMember leaving = team.getMembers().get(2);
        assertThat(leaving.getDateOut()).isEqualTo("2026-06-30");
        assertThat(leaving.getReplacedByUsername()).isEqualTo("paul.green@company.com");

        assertSameTree(parser.serialize(dpv), root);
    }

    @Test
    void descriptorWithoutTeamStaysUnchanged() throws Exception {
        JsonNode root = read("data_product_descriptor_v1_0_0_without_team.json");

        Parser parser = ParserFactory.getParser();
        DataProductVersion dpv = parser.deserialize(root);

        assertThat(dpv.getDataProductDescriptor()).isEqualTo("1.0.0");
        assertThat(dpv.getInfo().getTeam()).isNull();
        assertThat(dpv.getInfo().getOwner().getAdditionalProperties()).containsOnlyKeys("x-owner-extension");

        JsonNode out = parser.serialize(dpv);
        assertThat(out.get("info").has("team")).isFalse();
        assertSameTree(out, root);
    }

    @Test
    void teamAndMembersAreVisitedForExtensions() throws Exception {
        JsonNode root = read("data_product_descriptor_v1_1_0_with_team.json");

        Parser parser = ParserFactory.getParser()
                .register(new TeamMemberFlagConverter())
                .register(new TeamChannelConverter());
        DataProductVersion dpv = parser.deserialize(root);

        Team team = dpv.getInfo().getTeam();
        assertThat(team.getParsedProperties().get("x-team-extension")).isInstanceOf(TeamChannel.class);
        assertThat(((TeamChannel) team.getParsedProperties().get("x-team-extension")).getChannel())
                .isEqualTo("#sales-analytics");
        assertThat(team.getMembers().get(1).getParsedProperties().get("x-member-extension"))
                .isInstanceOf(TeamMemberFlag.class);

        assertSameTree(parser.serialize(dpv), root);
    }

    @Test
    void infoVisitorVisitsTeamAndMembers() throws Exception {
        DataProductVersion dpv = ParserFactory.getParser().deserialize(read("data_product_descriptor_v1_1_0_with_team.json"));

        List<String> visited = new ArrayList<>();
        InfoVisitor visitor = new InfoVisitor() {
            @Override
            public void visit(Owner owner) {
                visited.add("owner:" + owner.getId());
            }

            @Override
            public void visit(Team team) {
                visited.add("team:" + team.getId());
                team.getMembers().forEach(member -> member.accept(this));
            }

            @Override
            public void visit(TeamMember teamMember) {
                visited.add("member:" + teamMember.getUsername());
            }

            @Override
            public void visit(ContactPoint contactPoint) {
                visited.add("contactPoint:" + contactPoint.getName());
            }
        };
        Info info = dpv.getInfo();
        info.getOwner().accept(visitor);
        info.getTeam().accept(visitor);

        assertThat(visited).containsExactly(
                "owner:john.doe@company.com",
                "team:sales-analytics",
                "member:john.doe@company.com",
                "member:jane.smith@company.com",
                "member:mark.brown@company.com",
                "member:paul.green@company.com"
        );
    }

    private JsonNode read(String resource) throws IOException {
        return mapper.readTree(Objects.requireNonNull(getClass().getResource(resource), resource));
    }

    private void assertSameTree(JsonNode actual, JsonNode expected) {
        Map<String, Object> expectedTree = mapper.convertValue(expected, new TypeReference<Map<String, Object>>() {
        });
        Map<String, Object> actualTree = mapper.convertValue(actual, new TypeReference<Map<String, Object>>() {
        });
        assertThat(actualTree).usingRecursiveComparison().isEqualTo(expectedTree);
    }

    public static class TeamChannel extends ComponentBase {
        private String channel;

        public String getChannel() {
            return channel;
        }

        public void setChannel(String channel) {
            this.channel = channel;
        }
    }

    public static class TeamMemberFlag extends ComponentBase {
    }

    private static class TeamChannelConverter implements ComponentBaseExtendedConverter<TeamChannel> {
        @Override
        public boolean supports(String key, Class<? extends ComponentBase> parentClass) {
            return parentClass == Team.class && "x-team-extension".equals(key);
        }

        @Override
        public TeamChannel deserialize(ObjectMapper defaultMapper, JsonNode jsonNode) {
            try {
                return defaultMapper.treeToValue(jsonNode, TeamChannel.class);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }

        @Override
        public JsonNode serialize(ObjectMapper defaultMapper, TeamChannel value) {
            return defaultMapper.valueToTree(value);
        }
    }

    private static class TeamMemberFlagConverter implements ComponentBaseExtendedConverter<TeamMemberFlag> {
        @Override
        public boolean supports(String key, Class<? extends ComponentBase> parentClass) {
            return parentClass == TeamMember.class && "x-member-extension".equals(key);
        }

        @Override
        public TeamMemberFlag deserialize(ObjectMapper defaultMapper, JsonNode jsonNode) {
            return new TeamMemberFlag();
        }

        @Override
        public JsonNode serialize(ObjectMapper defaultMapper, TeamMemberFlag value) {
            return defaultMapper.getNodeFactory().booleanNode(true);
        }
    }
}
