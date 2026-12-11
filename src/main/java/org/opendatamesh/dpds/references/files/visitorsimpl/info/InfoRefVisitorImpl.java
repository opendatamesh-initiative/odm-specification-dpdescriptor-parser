package org.opendatamesh.dpds.references.files.visitorsimpl.info;

import org.opendatamesh.dpds.model.info.ContactPoint;
import org.opendatamesh.dpds.model.info.Owner;
import org.opendatamesh.dpds.model.info.Team;
import org.opendatamesh.dpds.model.info.TeamMember;
import org.opendatamesh.dpds.references.files.visitorsimpl.RefVisitor;
import org.opendatamesh.dpds.visitors.info.InfoVisitor;

public class InfoRefVisitorImpl extends RefVisitor implements InfoVisitor {

    public InfoRefVisitorImpl(RefVisitor parent) {
        super(parent);
    }

    @Override
    public void visit(Owner owner) {
        referenceFileHandler.handleComponentBaseReference(owner);
    }

    @Override
    public void visit(Team team) {
        referenceFileHandler.handleComponentBaseReference(team);
        if (team.getMembers() != null) {
            team.getMembers().forEach(member -> member.accept(this));
        }
    }

    @Override
    public void visit(TeamMember teamMember) {
        referenceFileHandler.handleComponentBaseReference(teamMember);
    }

    @Override
    public void visit(ContactPoint contactPoint) {
        referenceFileHandler.handleComponentBaseReference(contactPoint);
    }
}
