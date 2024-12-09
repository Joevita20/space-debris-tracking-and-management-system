/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.WorkQueue;

/**
 *
 * @author Lakshman
 */
public class PayloadRequest extends  WorkRequest {
	private MissionPlannerRequest request;
	private String payloadId;
	private String payloadType;
	private String availabiltiy;

	public String getAvailabiltiy() {
		return availabiltiy;
	}

	public void setAvailabiltiy(String availabiltiy) {
		this.availabiltiy = availabiltiy;
	}

	
	
	public MissionPlannerRequest getRequest() {
		return request;
	}

	public void setRequest(MissionPlannerRequest request) {
		this.request = request;
	}

	public String getPayloadId() {
		return payloadId;
	}

	public void setPayloadId(String payloadId) {
		this.payloadId = payloadId;
	}

	public String getPayloadType() {
		return payloadType;
	}

	public void setPayloadType(String payloadType) {
		this.payloadType = payloadType;
	}
	
	@Override
	public String toString() {
		return request.getRequest().getDebris().getDebrisID();
	}
	
}
