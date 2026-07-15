package artAuctions;

import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class ArtWorkClass implements ArtWork {

	/**
	 * This class is used to store all the information on the arwtorks.
	 */
	private static final long serialVersionUID = 1L;
	// Variables to store and manage artworks information.
	String workID, loginAuthor, workName, authorName;
	int year;
	List<Bid> bids;
	int highestPrice, minValue;
	boolean isInAuction;

	/**
	 * This is the ArtWork constructor, where variables are initialized.
	 * 
	 * @param workID
	 * @param loginAuthor
	 * @param year
	 * @param workName
	 * @param authorName
	 */
	public ArtWorkClass(String workID, String loginAuthor, int year, String workName, String authorName) {
		this.workID = workID;
		this.loginAuthor = loginAuthor;
		this.year = year;
		this.workName = workName;
		this.authorName = authorName;
		bids = new DoubleList<>();
		highestPrice = 0;
		minValue = 0;
		isInAuction = false;
	}

	public String getWorkID() {
		return workID;
	}

	public String getAuthorLogin() {
		return loginAuthor;
	}

	public int getYear() {
		return year;
	}

	public String getWorkName() {
		return workName;
	}

	@Override
	public String getAuthorName() {
		return authorName;
	}

	public Iterator<Bid> listAllBids() {
		return bids.iterator();
	}

	@Override
	public boolean hasBids() {
		return !bids.isEmpty();
	}

	@Override
	public int getHighestBid() {
		return highestPrice;
	}

	@Override
	public void setHighestBid(int bid) {
		highestPrice = bid;
	}

	@Override
	public int getMinValue() {
		return minValue;
	}

	@Override
	public void setMinValue(int min) {
		minValue = min;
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
