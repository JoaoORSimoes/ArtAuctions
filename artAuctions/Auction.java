package artAuctions;

import java.io.Serializable;
import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public interface Auction extends Serializable {

	/**
	 * This method returns the auction id.
	 * 
	 * @return the auction id.
	 */
	String getAuctionID();

	/**
	 * This method adds a new artwork to the auction.
	 * 
	 * @param artwork
	 */
	void addArtWorkToAuction(ArtWork artwork);

	/**
	 * This is a boolean method to verify if the Auction is empty.
	 * 
	 * @return true or false.
	 */
	boolean isEmpty();

	/**
	 * This is an iterator used to list all the artworks in the Auction.
	 * 
	 * @return a list of the artworks in the auction.
	 */
	Iterator<ArtWork> listWorksInAuction();

	/**
	 * This method returns a certain artwork if it exists in an auction.
	 * 
	 * @param artworkID
	 * @return artwork or null.
	 */
	ArtWork getArtWork(String artworkID);


}