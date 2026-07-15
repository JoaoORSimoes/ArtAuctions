package artAuctions;

import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class SystemClass implements AuctionSystem {

	static final long serialVersionUID = 1L;
	private static final int DEFAULT_CAPACITY = 100;
	
	// System variables to store and manage our system information.
	Dictionary<String, User> users;
	Dictionary<String, ArtWork> artworks;
	Dictionary<String, Auction> auctions;
	Dictionary<String, ArtWork> soldArtWorks;

	/**
	 * This is the System constructor, where variables are initialized.
	 */
	public SystemClass() {
		users = new SepChainHashTable<>(DEFAULT_CAPACITY);
		artworks = new OrderedDoubleList<>();
		auctions = new OrderedDoubleList<>();
		soldArtWorks = new OrderedDoubleList<>();
	}

	@Override
	public void addUser(String login, String name, int age, String email) throws UnderEighteenException, UserExistsException {
		if(age < 18) {
			throw new UnderEighteenException();
		}
		User u = users.find(login);
		if(u != null && u.getLogin().equals(login)) {
				throw new UserExistsException();	
		}
		users.insert(login, new UserClass(login, name, age, email));
	}

	@Override
	public void addArtist(String login, String name, String artistName, int age, String email) throws UnderEighteenException, UserExistsException {
		if(age < 18) {
			throw new UnderEighteenException();
		}
		User u = users.find(login);
		if(u != null && u.getLogin().equals(login)) {
				throw new UserExistsException();
			
		}
		users.insert(login, new ArtistClass(login, name, artistName, age, email));
	}

	@Override
	public void removeUser(String login) throws NonExistentUserException, UserHasBidsException, ArtistHasWorksException {
		User user = users.find(login);
		if(user == null || !user.getLogin().equals(login)) {
			throw new NonExistentUserException();
		}
		if(user.hasBids()) {
			throw new UserHasBidsException();
		}
		if (user instanceof Artist && this.hasWorksInAuction(user)) {
			throw new ArtistHasWorksException();
		}
		if (user instanceof Artist) {
			Iterator<Entry<String, ArtWork>> it = ((Artist) user).getWorks();
			while (it.hasNext()) {
				ArtWork work = it.next().getValue();
				artworks.remove(work.getWorkID());
				soldArtWorks.remove(work.getWorkID());
			}
		}
		users.remove(user.getLogin());
	}
	
	/**
	 * checks if any of the artist's artworks are in any of the auctions
	 * @param u
	 * @return 
	 */
	private boolean hasWorksInAuction(User u) {
		boolean found = false;
		Iterator<Entry<String, ArtWork>> artworkIt = ((Artist) u).getWorks();
		while(artworkIt.hasNext()) {
			ArtWork art = artworkIt.next().getValue();
			Iterator<Entry<String, Auction>> auctionIt = auctions.iterator();
            while (auctionIt.hasNext()) {
                Auction auction = auctionIt.next().getValue();
                Iterator<ArtWork> auctionArtworks = auction.listWorksInAuction();
                while (auctionArtworks.hasNext()) {
                    ArtWork auctionArtwork = auctionArtworks.next();
                    if (art.getWorkID().equals(auctionArtwork.getWorkID())) {
                        found = true;
                        break;
                    }
                }
            }
		}
		return found;
	}

	@Override
	public void addArtWork(String artworkID, String loginAuthor, int yearOfCreation, String artistName) throws ArtworkAlreadyExistsException, NonExistentUserException, NotAnArtistException {
		ArtWork art = artworks.find(artworkID);
		if (art != null && art.getWorkID().equals(artworkID)) {
			throw new ArtworkAlreadyExistsException();
		}
		User u = users.find(loginAuthor);
		if(u == null || !u.getLogin().equals(loginAuthor)) {
			throw new NonExistentUserException();
		}
		if (!(u instanceof Artist)) {
			throw new NotAnArtistException();
		}
		String authorName = u.getName();
		ArtWork artwork = new ArtWorkClass(artworkID, loginAuthor, yearOfCreation, artistName, authorName);
		artworks.insert(artworkID, artwork);
		((Artist) u).addArtwork(artwork);
	}
	
	

	@Override
	public User infoUser(String login) throws NonExistentUserException {
		User user = users.find(login);
		if(user == null || !user.getLogin().equals(login)) {
			throw new NonExistentUserException();
		}
		return user;
	}

	@Override
	public User infoArtist(String login) throws NonExistentUserException, NotAnArtistException {
		User artist = users.find(login);
		if(artist == null || !artist.getLogin().equals(login)) {
			throw new NonExistentUserException();
		}
		if (!(artist instanceof Artist)) {
			throw new NotAnArtistException();
		}
		return artist;
	}

	public ArtWork getArtWorkInfo(String artworkID) throws ArtworkDoesNotExistException {
		ArtWork art = artworks.find(artworkID);
		if(art == null || !art.getWorkID().equals(artworkID)){
			throw new ArtworkDoesNotExistException();
		}
		return art;
	}

	@Override
	public void createAuction(String auctionID) throws AuctionAlreadyExistsException {
		Auction auction = auctions.find(auctionID);
		if (auction != null && auction.getAuctionID().equals(auctionID)) {
			throw new AuctionAlreadyExistsException();
		}
		Auction newAuction = new AuctionClass(auctionID);
		auctions.insert(auctionID, newAuction);
	}

	@Override
	public void addArtworkToAuction(String auctionID, String artworkID, int minValue) throws NonExistentAuctionException, ArtworkDoesNotExistException {
		Auction auction = auctions.find(auctionID);
		if (auction == null || !auction.getAuctionID().equals(auctionID)) {
			throw new NonExistentAuctionException();
		}
		ArtWork art = artworks.find(artworkID);
		if(art == null || !art.getWorkID().equals(artworkID)){
			throw new ArtworkDoesNotExistException();
		}
		art.setMinValue(minValue);
		//only adds the artwork if it wasn't added before
		if(auction.getArtWork(artworkID) == null) {
			auction.addArtWorkToAuction(art);
		}
	}
	
	@Override
	public void makeBid(String auctionID, String artworkID, String userLogin, int value) throws NonExistentUserException, NonExistentAuctionException, ArtWorkNotInAuctionException, BidTooLowException {
		User user = users.find(userLogin);
		if(user == null || !user.getLogin().equals(userLogin)) {
			throw new NonExistentUserException();
		}
		Auction auction = auctions.find(auctionID);
		if (auction == null || !auction.getAuctionID().equals(auctionID)) {
			throw new NonExistentAuctionException();
		}
		ArtWork art = auction.getArtWork(artworkID);
		if (art == null) {
			throw new ArtWorkNotInAuctionException();
		}
		if (value < art.getMinValue()) {
			throw new BidTooLowException();
		}
		String workName = art.getWorkName();
		Bid newBid = new BidClass(auctionID, artworkID, workName, userLogin, value, user.getName());
		art.addBid(newBid);
		user.addBid(newBid);
	}

	public Iterator<Bid> closeAuction(String auctionID) throws NonExistentAuctionException {
		Auction auction = auctions.find(auctionID);
		if (auction == null || !auction.getAuctionID().equals(auctionID)) {
			throw new NonExistentAuctionException();
		}
		Iterator<Bid> soldBids = this.sellArtWorks(auction);
		auctions.remove(auctionID);
		return soldBids;
		
	}
	
	private Iterator<Bid> sellArtWorks(Auction auction) {
		List<Bid> bids = new DoubleList<>();
		Iterator<ArtWork> artworks = auction.listWorksInAuction();
		while(artworks.hasNext()) {
			ArtWork a = artworks.next();
			Iterator<Bid> artBids = a.listAllBids();
			int highestBidValue = 0;
	        Bid highestBid = null;
			while(artBids.hasNext()) {
				Bid bid = artBids.next();
				if(bid.getAuctionID().equals(auction.getAuctionID())) {
					this.removeBidFromUser(bid);
					this.removeBidFromArtWork(bid);
					if (bid.getValue() > highestBidValue) {
		                highestBidValue = bid.getValue();
		                highestBid = bid;
		            }
				}
			}
			if (highestBid != null) {
				bids.addLast(highestBid);
				if(highestBidValue > a.getHighestBid()) {
	            	a.setHighestBid(highestBidValue);
	            }
				soldArtWorks.insert(a.getWorkID(), a);
			}
			else{
				bids.addLast(new BidClass(null, a.getWorkID(), a.getWorkName(), null, 0, null));
			}
		}
		return bids.iterator();
	}
	
	private void removeBidFromUser(Bid bid) {
		String userLogin = bid.getLogin();
		User user = users.find(userLogin);
		user.removeBid(bid);
	}
	
	private void removeBidFromArtWork(Bid bid) {
		String artworkID = bid.getArtWorkID();
		ArtWork art = artworks.find(artworkID);
		art.removeBid(bid);
	}
	

	@Override
	public Iterator<ArtWork> listAllArtWorksInAuction(String auctionID) throws NonExistentAuctionException, AuctionIsEmptyException {
		Auction auction = auctions.find(auctionID);
		if (auction == null || !auction.getAuctionID().equals(auctionID)) {
			throw new NonExistentAuctionException();
		}
		if(auction.isEmpty()) {
			throw new AuctionIsEmptyException();
		}
		return auction.listWorksInAuction();
	}

	
	@Override
	public Iterator<Bid> listAllBids(String auctionID, String artworkID) throws NonExistentAuctionException, ArtWorkNotInAuctionException, ArtWorkHasNoBidsException {
		Auction auction = auctions.find(auctionID);
		if (auction == null || !auction.getAuctionID().equals(auctionID)) {
			throw new NonExistentAuctionException();
		}
		ArtWork art = auction.getArtWork(artworkID);
		if (art == null) {
			throw new ArtWorkNotInAuctionException();
		}
		Iterator<Bid> bids = art.listAllBids();
		List<Bid> auctionBids = new DoubleList<>();
		while (bids.hasNext()) {
			Bid bid = bids.next();
			if (bid.getAuctionID().equals(auctionID)) {
				auctionBids.addLast(bid);
			}
		}
		if (auctionBids.isEmpty()) {
			throw new ArtWorkHasNoBidsException();
		}
		return auctionBids.iterator();

	}

	@Override
	public Iterator<ArtWork> listArtWorksByValue() throws NoArtWorksSoldException {
		if(soldArtWorks.isEmpty()) {
			throw new NoArtWorksSoldException();
		}
		List<ArtWork> sortedArtWorks = new SortedDoubleList<>(new ComparatorByValue());
		Iterator<Entry<String, ArtWork>> it = soldArtWorks.iterator();
		while(it.hasNext()) {
			ArtWork art = it.next().getValue();
			((SortedDoubleList<ArtWork>) sortedArtWorks).addSort(art);
		}	
		return sortedArtWorks.iterator();
	}

	@Override
	public Iterator<Entry<String, ArtWork>> listAllArtistWorks(String login) throws NonExistentUserException, NotAnArtistException, ArtistHasNoArtworksException {
		User artist = this.users.find(login);
		if ( artist == null || !artist.getLogin().equals(login)) {
			throw new NonExistentUserException();
		}
		if (!(artist instanceof Artist)) {
			throw new NotAnArtistException();
		}
		if (!((Artist) artist).getWorks().hasNext()) {
			throw new ArtistHasNoArtworksException();
		}
		return ((Artist) artist).getWorks();
	}
	
}
