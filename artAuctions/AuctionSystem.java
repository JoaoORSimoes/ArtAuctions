package artAuctions;

import java.io.Serializable;
import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public interface AuctionSystem extends Serializable {
	/**
	 * This method is used to create and add a new user to our system.
	 * 
	 * @param login
	 * @param name
	 * @param age
	 * @param email
	 * @throws UnderEighteenException
	 * @throws UserExistsException
	 */
	void addUser(String login, String name, int age, String email) throws UnderEighteenException, UserExistsException;

	/**
	 * This method is used to add a new artist to our system.
	 * 
	 * @param login
	 * @param name
	 * @param artistName
	 * @param age
	 * @param email
	 * @throws UnderEighteenException
	 * @throws UserExistsException
	 */
	void addArtist(String login, String name, String artistName, int age, String email)
			throws UnderEighteenException, UserExistsException;

	/**
	 * This method is used to remove any type of user of our system.
	 * 
	 * @param login
	 * @throws NonExistentUserException
	 * @throws UserHasBidsException
	 * @throws ArtistHasWorksException
	 */
	void removeUser(String login) throws NonExistentUserException, UserHasBidsException, ArtistHasWorksException;

	/**
	 * This method is used to add a new artwork to our system.
	 * 
	 * @param idObra
	 * @param artistLogin
	 * @param yearOfCreation
	 * @param artistName
	 */
	void addArtWork(String idObra, String loginauthor, int yearOfCreation, String artistName)
			throws ArtworkAlreadyExistsException, NonExistentUserException, NotAnArtistException;

	/**
	 * This method is used to get all the information about a user in our system.
	 * 
	 * @param login
	 * @return
	 * @throws NonExistentUserException
	 */
	User infoUser(String login) throws NonExistentUserException;

	/**
	 * This method is used to get all the information about an artist in our system.
	 * 
	 * @param login
	 * @return
	 * @throws NonExistentUserException
	 * @throws NotAnArtistException
	 */
	User infoArtist(String login) throws NonExistentUserException, NotAnArtistException;

	/**
	 * This method is used to get all the information about an artwork that exists
	 * in our system.
	 * 
	 * @param artworkID
	 * @return
	 * @throws ArtworkDoesNotExistException
	 */
	ArtWork getArtWorkInfo(String artworkID) throws ArtworkDoesNotExistException;

	/**
	 * This method is used to create a new auction in our system.
	 * 
	 * @param auctionID
	 * @throws AuctionAlreadyExistsException
	 */
	void createAuction(String auctionID) throws AuctionAlreadyExistsException;

	/**
	 * This method is used to add an artwork to an auction in our system.
	 * 
	 * @param auctionID
	 * @param idObra
	 * @param minValue
	 * @throws NonExistentAuctionException
	 * @throws ArtworkDoesNotExistException
	 */
	void addArtworkToAuction(String auctionID, String idObra, int minValue)
			throws NonExistentAuctionException, ArtworkDoesNotExistException;

	/**
	 * This method is used to make a new bid to an artwork in a certain active
	 * auction in the system.
	 * 
	 * @param auctionID
	 * @param artworkID
	 * @param userLogin
	 * @param value
	 * @throws NonExistentUserException
	 * @throws NonExistentAuctionException
	 * @throws ArtWorkNotInAuctionException
	 * @throws BidTooLowException
	 */
	void makeBid(String auctionID, String artworkID, String userLogin, int value) throws NonExistentUserException,
			NonExistentAuctionException, ArtWorkNotInAuctionException, BidTooLowException;

	/**
	 * This method is used to close an auction in our system updating our system.
	 * 
	 * @param auctionID
	 * @throws NonExistentAuctionException
	 */
	Iterator<Bid> closeAuction(String auctionID) throws NonExistentAuctionException;

	/**
	 * This method is used to list all the artworks in a certain auction.
	 * 
	 * @param auctionID
	 * @return
	 * @throws NonExistentAuctionException
	 * @throws AuctionIsEmptyException
	 */
	Iterator<ArtWork> listAllArtWorksInAuction(String auctionID)
			throws NonExistentAuctionException, AuctionIsEmptyException;

	/**
	 * This method is used to list all works by a certain artist.
	 * @param login
	 * @return
	 * @throws NonExistentUserException
	 * @throws NotAnArtistException
	 * @throws ArtistHasNoArtworksException
	 */
	Iterator<Entry<String, ArtWork>> listAllArtistWorks(String login) throws NonExistentUserException, NotAnArtistException, ArtistHasNoArtworksException;

	
	/**
	 * This method is used to list all the bids
	 * 
	 * @param auctionID
	 * @param artworkID
	 * @return
	 * @throws NonExistentAuctionException
	 * @throws ArtworkDoesNotExistException
	 * @throws ArtWorkHasNoBidsException
	 */
	Iterator<Bid> listAllBids(String auctionID, String artworkID) throws NonExistentAuctionException, ArtWorkNotInAuctionException, ArtWorkHasNoBidsException;

	/**
	 * 
	 * @return
	 * @throws NoArtWorksSoldException
	 */
	Iterator<ArtWork> listArtWorksByValue() throws NoArtWorksSoldException;
}
