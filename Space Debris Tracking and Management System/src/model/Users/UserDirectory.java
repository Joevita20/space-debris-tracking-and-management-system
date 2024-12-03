/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.Users;

import java.util.*;

/**
 *
 * @author Lakshman
 */
public class UserDirectory {
	private List<User> userList; // List to store User objects

	// Constructor
	public UserDirectory() {
		this.userList = new ArrayList<>();
	}

	// Add a new user
	public User addUser(String email, String username, String password, String role) {
		User user = new User(email, username, password, role);
		userList.add(user);
		return user;
	}

	// Remove a user by ID
	public boolean removeUser(String username) {
		return userList.removeIf(user -> user.getUsername().equals(username));
	}

	// Find a user by ID
	public User findUserByUsername(String username) {
		for (User user : userList) {
			if (user.getUsername().equals(username)) {
				return user;
			}
		}
		return null; // Return null if no user found
	}

	// List all users
	public List<User> getAllUsers() {
		return new ArrayList<>(userList); // Return a copy of the user list
	}
	
	public User AuthenticateUser(String username, String pass) {
		for (User user : userList) {
			if (user.IsValidUser(username, pass)) {
				return user;
			}
		}
		return null; //not found after going through the whole list
	 }    

	// Debugging: Display all users
	public void displayUsers() {
		for (User user : userList) {
			System.out.println(user);
		}
	}
}
