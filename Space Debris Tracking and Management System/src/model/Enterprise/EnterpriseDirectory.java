/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Enterprise;

import java.util.ArrayList;

/**
 *
 * @author Joevita
 */
public class EnterpriseDirectory {
    private ArrayList<Enterprise> enterpriseList;
   

    public ArrayList<Enterprise> getEnterpriseList() {
        return enterpriseList;
    }

    public void setEnterpriseList(ArrayList<Enterprise> enterpriseList) {
        this.enterpriseList = enterpriseList;
    }
    
    public EnterpriseDirectory(){
        enterpriseList=new ArrayList<Enterprise>();
    }
	
	public Enterprise findEnterprise(String name) {
		if (name == null || name.trim().isEmpty()) {
			return null; // Return null if the name is invalid
		}

		for (Enterprise enterprise : enterpriseList) {
			if (enterprise.getName().equalsIgnoreCase(name)) {
				return enterprise; // Found the enterprise with the matching name
			}
		}

		return null;
	}
    
    //Create enterprise
    public Enterprise createAndAddEnterprise(String name,Enterprise.EnterpriseType type){
	Enterprise enterprise=null;
	if(type == Enterprise.EnterpriseType.SpaceAgency){
		enterprise=new SpaceAgencyEnterprise(name);
		enterpriseList.add(enterprise);
	} 
	else if(type == Enterprise.EnterpriseType.OrbitalSolution){
		enterprise=new OrbitalSolutionEnterprise(name);
		enterpriseList.add(enterprise);
	} 
	return enterprise;
    }
}

