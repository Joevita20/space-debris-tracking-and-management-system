/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.WorkQueue;

/**
 *
 * @author Lakshman
 */
public class MissionPlannerRequest extends WorkRequest{
	private AnalyzeDebrisRequest request;
	private PayloadRequest req;

	public PayloadRequest getReq() {
		return req;
	}

	public void setReq(PayloadRequest req) {
		this.req = req;
	}
	
	public AnalyzeDebrisRequest getRequest() {
		return request;
	}

	public void setRequest(AnalyzeDebrisRequest request) {
		this.request = request;
	}
	
	@Override
	public String toString() {
		return request.getDebris().getDebrisID();
	}
	
}
