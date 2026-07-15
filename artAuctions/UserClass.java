package artAuctions;

import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class UserClass implements User {

	/**
	 * This class is used to store and manage the information regarding the users in
	 * the system.
	 */
	private static final long serialVersionUID = 1L;

	String login, name, email;
	int age;
	List<Bid> bids;

	/**
	 * This is the User class constructor, where variables are initialized.
	 * 
	 * @param login
	 * @param name
	 * @param age
	 * @param email
	 */
	public UserClass(String login, String name, int age, String email) {
		this.login = login;
		this.name = name;
		this.age = age;
		this.email = email;
		bids = new DoubleList<>();
	}

	@Override
	public String getLogin() {
		return login;
	}

	@Override
	public String getName() {
		return name;
	}

	@Override
	public int getAge() {
		return age;
	}

	@Override
	public String getEmail() {
		return email;
	}

	@Override
	public boolean hasBids() {
		return !bids.isEmpty();
	}

	@Override
	public void addBid(Bid newBid) {
		bids.addLast(newBid);
	}

	@Override
	public void removeBid(Bid bid) {
		bids.remove(bid);
	}

}
