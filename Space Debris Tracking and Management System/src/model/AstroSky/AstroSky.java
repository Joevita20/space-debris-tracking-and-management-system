/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.AstroSky;

import model.Users.UserDirectory;

/**
 *
 * @author Lakshman
 */
public class AstroSky {
	private UserDirectory userDirectory;
	
	public AstroSky() {
		userDirectory = new UserDirectory();
	}
	
	//Getters and Setters

	public UserDirectory getUserDirectory() {
		return userDirectory;
	}
	
}
