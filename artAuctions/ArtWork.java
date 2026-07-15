package artAuctions;

import java.io.Serializable;
import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public interface ArtWork extends Serializable {
	/**
	 * This method returns the artwork id.
	 * 
	 * @return artwork id.
	 */
	String getWorkID();

	/**
	 * This method returns the authors login.
	 * 
	 * @return author login.
	 */
	public String getAuthorLogin();

	/**
	 * This method returns the artworks author name.
	 * 
	 * @return author name.
	 */
	public String getAuthorName();

	/**
	 * This method returns the year of the artwork creation.
	 * 
	 * @return year of the artwork creation.
	 */
	public int getYear();

	/**
	 * This method returns the name given to the artwork.
	 * 
	 * @return the artwork name.
	 */
	public String getWorkName();

	/**
	 * This method verifies if an artwork has bids.
	 * 
	 * @return true or false.
	 */
	public boolean hasBids();

	/**
	 * This method adds a bid to the artwork.
	 * 
	 * @param newBid.
	 */
	public void addBid(Bid newBid);

	/**
	 * This method returns all the bids made to an artwork.
	 * 
	 * @return list of bids.
	 */
	Iterator<Bid> listAllBids();

	/**
	 * This method removes all bids of an artwork.
	 */
	void removeBid(Bid bid);

	/**
	 * This method returns the highest bid of an artwork (ranking) .
	 * 
	 * @return highest price.
	 */
	public int getHighestBid();

	/**
	 * 
	 * This method set the highest price given to a certain artwork.
	 * 
	 * @param bid
	 */
	public void setHighestBid(int bid);

	/**
	 * This method the minimum value needed to bid on this artwork.
	 * 
	 * @return minimum value.
	 */
	public int getMinValue();

	/**
	 * This method sets the minimum value needed to bid on an artwork.
	 * 
	 * @param min
	 */
	public void setMinValue(int min);

}