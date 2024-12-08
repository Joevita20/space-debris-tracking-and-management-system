/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Organization;

import java.util.ArrayList;
import model.Organization.Organization.Type;

/**
 *
 * @author mridu
 */
public class OrganizationDirectory {

    private ArrayList<Organization> organizationList;

    public OrganizationDirectory() {
        organizationList = new ArrayList();
    }

    public ArrayList<Organization> getOrganizationList() {
        return organizationList;
    }

	public Organization createOrganization(Type type) {
		Organization organization = null;
		
		if (type.getValue().equals(Type.MissionPlanManagement.getValue())){
			organization = new MissionPlanManagement();
			organizationList.add(organization);
		} else if (type.getValue().equals(Type.OrbitalDebrisManagement.getValue())){
			organization = new OrbitalDebrisManagement();
			organizationList.add(organization);
		} else if (type.getValue().equals(Type.PolicyManagement.getValue())){
			organization = new PolicyManagement();
			organizationList.add(organization);
		} else if (type.getValue().equals(Type.SpaceSituationalAwarenessManagement.getValue())){
			organization = new SpaceSituationalAwarenessManagement();
			organizationList.add(organization);
		}

		return organization;
	}
}
