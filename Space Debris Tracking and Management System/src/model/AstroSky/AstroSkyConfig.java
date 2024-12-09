/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.AstroSky;

import model.Employee.Employee;
import model.Enterprise.Enterprise;
import model.Network.Network;
import model.Organization.Organization;
import model.Role.OrbitalDebrisAnalyst;
import model.Role.Role;
import model.Role.SpaceSituationalAwarenessSpecialist;
import model.Role.SystemAdminRole;

/**
 *
 * @author Lakshman
 */
public class AstroSkyConfig {

	public static EcoSystem configure() {
		EcoSystem system = EcoSystem.getInstance();

		Network network = system.createAndAddNetwork();

		Enterprise nasa = network.getEnterpriseDirectory().createAndAddEnterprise("Nasa", Enterprise.EnterpriseType.SpaceAgency);

		Enterprise esa = network.getEnterpriseDirectory().createAndAddEnterprise("ESA", Enterprise.EnterpriseType.SpaceAgency);

		Enterprise astroscale = network.getEnterpriseDirectory().createAndAddEnterprise("Astroscale", Enterprise.EnterpriseType.OrbitalSolution);

		Enterprise spaceX = network.getEnterpriseDirectory().createAndAddEnterprise("SpaceX", Enterprise.EnterpriseType.OrbitalSolution);
		
		Organization orbitalOrg = nasa.getOrganizationDirectory().createOrganization(Organization.Type.OrbitalDebrisManagement);
		
		Organization missionOrg = nasa.getOrganizationDirectory().createOrganization(Organization.Type.MissionPlanManagement);

//		
//		Employee e = nasa.getEmployeeDirectory().createEmployee("m");
//		Employee e2 = esa.getEmployeeDirectory().createEmployee("l");
//		
//		nasa.getUserAccountDirectory().createUserAccount("m", "m", e,  new OrbitalDebrisAnalyst());
//		esa.getUserAccountDirectory().createUserAccount("l", "l", e2, new SpaceSituationalAwarenessSpecialist());
		Employee employee = system.getEmployeeDirectory().createEmployee("sysadmin");

		system.getUserAccountDirectory().createUserAccount("sysadmin", "sysadmin", employee, new SystemAdminRole());

		return system;
	}

}
