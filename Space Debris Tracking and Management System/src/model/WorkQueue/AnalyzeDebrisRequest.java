/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.WorkQueue;

import model.Entities.Debris;
import model.UserAccount.UserAccount;

/**
 *
 * @author Lakshman
 */
public class AnalyzeDebrisRequest extends WorkRequest{
    private Debris debris;
    private String riskLevel;
    private String analysis;
    private boolean approval = false;
    private UserAccount approvedBy;

	public Debris getDebris() {
		return debris;
	}

	public void setDebris(Debris debris) {
		this.debris = debris;
	}

	public String getAnalysis() {
		return analysis;
	}

	public void setAnalysis(String analysis) {
		this.analysis = analysis;
	}

    public String getTestResult() {
        return riskLevel;
    }

    public void setTestResult(String riskLevel) {
        this.riskLevel = riskLevel;
    }
	
	@Override
	public String toString() {
		return debris.getDebrisID();
	}
    
    
}
