package artAuctions;

import java.io.Serializable;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public interface Bid extends Serializable {
	/**
	 * This method returns the auction id.
	 * 
	 * @return the auction id.
	 */
	String getAuctionID();

	/**
	 * This method returns the artwork id.
	 * 
	 * @return artwork id.
	 */
	String getArtWorkID();
	
	/**
	 * This method returns the artwork name.
	 * @return
	 */
	String getWorkName();

	/**
	 * This method returns the bidder login.
	 * 
	 * @return bidder login.
	 */
	String getLogin();

	/**
	 * This method returns the value of a bid.
	 * 
	 * @return bid value.
	 */
	int getValue();

	/**
	 * This method returns the bidder name.
	 * 
	 * @return bidder name.
	 */
	String getName();

}
