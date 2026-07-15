package artAuctions;

import java.io.Serializable;


/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public interface User extends Serializable {
	/**
	 * This method returns the user login.
	 * 
	 * @return user login.
	 */
	String getLogin();

	/**
	 * This method returns the name of the user.
	 * 
	 * @return user name.
	 */
	String getName();

	/**
	 * This method returns the age of the user.
	 * 
	 * @return user age.
	 */
	int getAge();

	/**
	 * This method returns the email of the user.
	 * 
	 * @return user email.
	 */
	String getEmail();

	/**
	 * This method is used to verify if the user has active bids.
	 * 
	 * @return true or false.
	 */
	boolean hasBids();

	/**
	 * This method is used to add a bid to the users active bids.
	 * 
	 * @param newBid
	 */
	void addBid(Bid newBid);

	/**
	 * This method remove a user bid.
	 * 
	 * @param bid
	 */
	void removeBid(Bid bid);


}
