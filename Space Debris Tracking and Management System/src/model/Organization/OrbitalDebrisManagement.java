/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Organization;

import java.util.ArrayList;
import model.Role.OrbitalDebrisAnalyst;
import model.Role.Role;

/**
 *
 * @author Lakshman
 */
public class OrbitalDebrisManagement extends Organization{

	public OrbitalDebrisManagement() {
		super(Organization.Type.OrbitalDebrisManagement.getValue());
	}

	@Override
	public ArrayList<Role> getSupportedRole() {
		ArrayList<Role> roles = new ArrayList();
		roles.add(new OrbitalDebrisAnalyst());
		return roles;
	}
}