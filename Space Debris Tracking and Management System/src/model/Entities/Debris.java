/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Entities;

import model.WorkQueue.AnalyzeDebrisRequest;

/**
 *
 * @author Lakshman
 */

public class Debris {
	private String debrisID;
	private String coordinates; // e.g., latitude, longitude, or any coordinate system
	private double size;        // Size of the debris in meters
	private double velocity;    // Velocity in meters per second
	private String status;
	private AnalyzeDebrisRequest request;

	// Constructor
	public Debris(String debrisID, String coordinates, double size, double velocity) {
		this.debrisID = debrisID;
		this.coordinates = coordinates;
		this.size = size;
		this.velocity = velocity;
		this.status = "In Progress";
	}

	// Default constructor
	public Debris() {
		this.status = "In Progress";
	}

	// Getters and Setters
	public String getDebrisID() {
		return debrisID;
	}

	public void setDebrisID(String debrisID) {
		this.debrisID = debrisID;
	}

	public String getCoordinates() {
		return coordinates;
	}

	public void setCoordinates(String coordinates) {
		this.coordinates = coordinates;
	}

	public double getSize() {
		return size;
	}

	public void setSize(double size) {
		this.size = size;
	}

	public double getVelocity() {
		return velocity;
	}

	public void setVelocity(double velocity) {
		this.velocity = velocity;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public AnalyzeDebrisRequest getRequest() {
		return request;
	}

	public void setRequest(AnalyzeDebrisRequest request) {
		this.request = request;
	}
	
	

	// ToString method for display purposes
	@Override
	public String toString() {
		return debrisID;
	}
}
