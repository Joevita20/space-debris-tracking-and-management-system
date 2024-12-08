/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Role;

import javax.swing.JPanel;
import model.AstroSky.EcoSystem;
import model.Enterprise.Enterprise;
import model.Organization.Organization;
import model.UserAccount.UserAccount;

/**
 *
 * @author Lakshman
 */
public abstract class Role {
    
	public enum RoleType{
		Admin("Admin"),
		OrbitalDebrisAnalyst("Orbital Debris Analyst"),
		MissionPlanner("Mission Planner"),
		SpaceSituationalAwarenessSpecialist("Space Situational Awareness Specialist"),
		PayloadIntegrationSpecialist("Payload Integration Specialist"), 
		RoboticsEngineer("Robotics Engineer"),
		LaunchEngineer("Launch Engineer"),
		MissionScheduler("Mission Scheduler"),
		PolicyStrategist("Policy Strategist");

		private String value;
		private RoleType(String value){
			this.value = value;
		}

		public String getValue() {
			return value;
		}

		@Override
		public String toString() {
			return value;
		}
	}

	public abstract JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization,  Enterprise enterprise, EcoSystem business);

	@Override
	public String toString() {
		return this.getClass().getName();
	}
}
