/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Role;

import javax.swing.JPanel;
import model.AstroSky.EcoSystem;
import model.Enterprise.Enterprise;
import model.Organization.Organization;
import model.Organization.SpaceSituationalAwarenessManagement;
import model.UserAccount.UserAccount;
import ui.SpaceSituationalAwarenessSpecialistRole.AwarenessSpecialistWorkAreaJPanel;

/**
 *
 * @author Lakshman
 */
public class SpaceSituationalAwarenessSpecialist extends Role{
	@Override
	public JPanel createWorkArea(JPanel userProcessContainer, UserAccount account, Organization organization, Enterprise enterprise, EcoSystem business) {
		return new AwarenessSpecialistWorkAreaJPanel(userProcessContainer, account, (SpaceSituationalAwarenessManagement)organization, enterprise, business);
	}
}