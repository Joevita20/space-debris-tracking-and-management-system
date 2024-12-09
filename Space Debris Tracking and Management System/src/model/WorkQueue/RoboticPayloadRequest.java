/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.WorkQueue;

/**
 *
 * @author Lakshman
 */
public class RoboticPayloadRequest extends WorkRequest {
	private PayloadRequest request;
	private double payloadWeight;
	private double power;
	private String material;

	public PayloadRequest getRequest() {
		return request;
	}

	public void setRequest(PayloadRequest request) {
		this.request = request;
	}

	public double getPayloadWeight() {
		return payloadWeight;
	}

	public void setPayloadWeight(double payloadWeight) {
		this.payloadWeight = payloadWeight;
	}

	public double getPower() {
		return power;
	}

	public void setPower(double power) {
		this.power = power;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}
	
	@Override
	public String toString() {
		return request.getPayloadId();
	}
	
}
