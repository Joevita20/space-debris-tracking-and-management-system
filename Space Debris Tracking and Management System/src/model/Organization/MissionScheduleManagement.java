/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Organization;

import java.util.ArrayList;
import model.Role.MissionScheduler;
import model.Role.Role;

/**
 *
 * @author Joevita
 */
public class MissionScheduleManagement extends Organization{
    public MissionScheduleManagement() {
        super(Organization.Type.MissionScheduleManagement.getValue());
    }
    
    @Override
    public ArrayList<Role> getSupportedRole() {
        ArrayList<Role> roles = new ArrayList();
        roles.add(new MissionScheduler());
        return roles;
    }
    
}
