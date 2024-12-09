/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Role;

import javax.swing.JPanel;
import model.AstroSky.EcoSystem;
import model.Enterprise.Enterprise;
import model.Organization.OrbitalDebrisManagement;
import model.Organization.Organization;
import model.UserAccount.UserAccount;
import ui.OrbitalDebrisAnalystRole.DebrisAnalystWorkAreaJPanel;

/**
 *
 * @author Lakshman
 */
public class OrbitalDebrisAnalyst extends Role{

	@Override
	public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Enterprise enterprise, EcoSystem business) {
		return new DebrisAnalystWorkAreaJPanel(userProcessContainer, account, (OrbitalDebrisManagement) organization, enterprise, business);
	}   
}