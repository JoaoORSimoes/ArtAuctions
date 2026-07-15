package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class BidClass implements Bid {

	/**
	 * This is the bid class, used to store and manage information regarding bids.
	 */
	private static final long serialVersionUID = 1L;
	// Variables used to store and manage information regarding bids.
	String auctionID, artworkID, workName, login, userName;
	int value;

	/**
	 * This bid class constructor.
	 * 
	 * @param auctionID
	 * @param artworkID
	 * @param login
	 * @param value
	 * @param userName
	 */
	public BidClass(String auctionID, String artworkID, String workName, String login, int value, String userName) {
		this.auctionID = auctionID;
		this.artworkID = artworkID;
		this.workName = workName;
		this.login = login;
		this.userName = userName;
		this.value = value;
	}

	public String getAuctionID() {
		return auctionID;
	}

	public String getArtWorkID() {
		return artworkID;
	}
	
	public String getWorkName() {
		return workName;
	}

	public String getLogin() {
		return login;
	}

	public int getValue() {
		return value;
	}

	@Override
	public String getName() {
		return userName;
	}

}
