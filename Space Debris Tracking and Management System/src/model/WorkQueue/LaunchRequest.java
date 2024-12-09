/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.WorkQueue;

/**
 *
 * @author Lakshman
 */
public class LaunchRequest extends WorkRequest{
	private MissionPlannerRequest request;
	private String rocketName;
	private String launchDate;
	private String payLoadID;

	public MissionPlannerRequest getRequest() {
		return request;
	}

	public void setRequest(MissionPlannerRequest request) {
		this.request = request;
	}

	public String getRocketName() {
		return rocketName;
	}

	public void setRocketName(String rocketName) {
		this.rocketName = rocketName;
	}

	public String getLaunchDate() {
		return launchDate;
	}

	public void setLaunchDate(String launchDate) {
		this.launchDate = launchDate;
	}

	public String getPayLoadID() {
		return payLoadID;
	}

	public void setPayLoadID(String payLoadID) {
		this.payLoadID = payLoadID;
	}
	
	@Override
	public String toString() {
		return request.getRequest().getDebris().getDebrisID();
	}
	
}
