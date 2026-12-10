package org.opendatamesh.dpds.extensions.visitorsimpl.info;

import org.opendatamesh.dpds.extensions.visitorsimpl.ExtensionVisitor;
import org.opendatamesh.dpds.model.info.ContactPoint;
import org.opendatamesh.dpds.model.info.Owner;
import org.opendatamesh.dpds.model.info.Team;
import org.opendatamesh.dpds.model.info.TeamMember;
import org.opendatamesh.dpds.visitors.info.InfoVisitor;

public class InfoExtensionVisitorImpl extends ExtensionVisitor implements InfoVisitor {

    public InfoExtensionVisitorImpl(ExtensionVisitor parent) {
        super(parent);
    }

    @Override
    public void visit(Owner owner) {
        extensionHandler.handleComponentBaseExtension(owner, Owner.class);
    }

    @Override
    public void visit(Team team) {
        extensionHandler.handleComponentBaseExtension(team, Team.class);
        if (team.getMembers() != null) {
            team.getMembers().forEach(member -> member.accept(this));
        }
    }

    @Override
    public void visit(TeamMember teamMember) {
        extensionHandler.handleComponentBaseExtension(teamMember, TeamMember.class);
    }

    @Override
    public void visit(ContactPoint contactPoint) {
        extensionHandler.handleComponentBaseExtension(contactPoint, ContactPoint.class);
    }
}
