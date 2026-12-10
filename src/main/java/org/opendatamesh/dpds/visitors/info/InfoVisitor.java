package org.opendatamesh.dpds.visitors.info;

import org.opendatamesh.dpds.model.info.ContactPoint;
import org.opendatamesh.dpds.model.info.Owner;
import org.opendatamesh.dpds.model.info.Team;
import org.opendatamesh.dpds.model.info.TeamMember;

public interface InfoVisitor {
    void visit(Owner owner);

    void visit(Team team);

    void visit(TeamMember teamMember);

    void visit(ContactPoint contactPoint);
}
