/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.AstroSky;

import model.Employee.Employee;
import model.Enterprise.Enterprise;
import model.Network.Network;
import model.Role.OrbitalDebrisAnalyst;
import model.Role.Role;
import model.Role.SpaceSituationalAwarenessSpecialist;
import model.Role.SystemAdminRole;

/**
 *
 * @author Lakshman
 */
public class AstroSkyConfig {
	public static EcoSystem configure(){
		EcoSystem system = EcoSystem.getInstance();
		
//		Network net = system.createAndAddNetwork();
//		
//		Enterprise nasa = net.getEnterpriseDirectory().createAndAddEnterprise("Nasa", Enterprise.EnterpriseType.SpaceAgency);
//		
//		Enterprise esa = net.getEnterpriseDirectory().createAndAddEnterprise("esa", Enterprise.EnterpriseType.OrbitalSolution);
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
