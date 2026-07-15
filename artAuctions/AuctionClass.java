package artAuctions;

import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class AuctionClass implements Auction {

	/**
	 * This is the auction class that stores the auction information.
	 */
	private static final long serialVersionUID = 1L;
	// Variables used to store and manage auctions information..
	String auctionID;
	List<ArtWork> worksInAuction;


	/**
	 * This is the Auction constructor, where variables are initialized.
	 * 
	 * @param newAuctionID
	 */
	public AuctionClass(String newAuctionID) {
		worksInAuction = new DoubleList<>();
		auctionID = newAuctionID;
	}

	@Override
	public String getAuctionID() {
		return auctionID;
	}

	public void addArtWorkToAuction(ArtWork artwork) {
		worksInAuction.addLast(artwork);
	}

	@Override
	public boolean isEmpty() {
		return worksInAuction.isEmpty();
	}

	public Iterator<ArtWork> listWorksInAuction() {
		return worksInAuction.iterator();
	}

	@Override
	public ArtWork getArtWork(String artworkID) {
		int position = this.searchArtWork(artworkID);
		if (position < 0) {
			return null;
		}
		return worksInAuction.get(position);
	}

	/**
	 * This is a private method that verifies if a certain artwork exists in the
	 * auction.
	 * 
	 * @param artworkID
	 * @return the position of the artwork in the auction list of artworks.
	 */
	private int searchArtWork(String artworkID) {
		int i = 0;
		boolean found = false;
		int result = -1;
		Iterator<ArtWork> it = worksInAuction.iterator();
		while (it.hasNext() && !found) {
			ArtWork a = it.next();
			if (a.getWorkID().equals(artworkID)) {
				found = true;
				result = i;
			} else
				i++;
		}
		return result;
	}

}
