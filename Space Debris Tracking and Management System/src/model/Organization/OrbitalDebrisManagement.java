/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Organization;

import java.util.ArrayList;
import model.Entities.Debris;
import model.Role.OrbitalDebrisAnalyst;
import model.Role.Role;

/**
 *
 * @author Lakshman
 */
public class OrbitalDebrisManagement extends Organization{
	
	ArrayList<Debris> debrisList;

	public OrbitalDebrisManagement() {
		super(Organization.Type.OrbitalDebrisManagement.getValue());
		debrisList = new ArrayList<>();
	}

	public ArrayList<Debris> getDebrisList() {
		return debrisList;
	}
	
	public Debris addDebris() {
		Debris d = new Debris();
		debrisList.add(d);
		return d;
	}

	public void setDebrisList(ArrayList<Debris> debrisList) {
		this.debrisList = debrisList;
	}

	@Override
	public ArrayList<Role> getSupportedRole() {
		ArrayList<Role> roles = new ArrayList();
		roles.add(new OrbitalDebrisAnalyst());
		return roles;
	}
}