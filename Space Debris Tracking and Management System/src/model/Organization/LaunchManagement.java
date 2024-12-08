/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Organization;

import java.util.ArrayList;
import model.Role.LaunchEngineer;
import model.Role.Role;

/**
 *
 * @author Joevita
 */
public class LaunchManagement extends Organization{
    public LaunchManagement() {
        super(Organization.Type.LaunchManagement.getValue());
    }
    
    @Override
    public ArrayList<Role> getSupportedRole() {
        ArrayList<Role> roles = new ArrayList();
        roles.add(new LaunchEngineer());
        return roles;
    }
    
}
