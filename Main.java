import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import dataStructures.*;
import java.util.Scanner;
import artAuctions.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class Main {
	// Commands.
	private static final String ADD_USER = "adduser";
	private static final String ADD_ARTIST = "addartist";
	private static final String REMOVE_USER = "removeuser";
	private static final String ADD_WORK = "addwork";
	private static final String INFO_USER = "infouser";
	private static final String INFO_ARTIST = "infoartist";
	private static final String INFO_WORK = "infowork";
	private static final String CREATE_AUCTION = "createauction";
	private static final String ADD_WORK_AUCTION = "addworkauction";
	private static final String BID = "bid";
	private static final String CLOSE_AUCTION = "closeauction";
	private static final String LIST_AUCTION_WORKS = "listauctionworks";
	private static final String LIST_ARTIST_WORKS = "listartistworks";
	private static final String LIST_BIDS_WORK = "listbidswork";
	private static final String LIST_ART_BY_VALUE = "listworksbyvalue";
	private static final String QUIT = "quit";
	// Messages.
	private static final String QUIT_MESSAGE = "Obrigado. Ate a proxima.";
	private static final String USER_ADDED = "Registo de utilizador executado.\n";
	private static final String ARTIST_ADDED = "Registo de artista executado.\n";
	private static final String USER_REMOVED = "Remocao de utilizador executada.\n";
	private static final String USER_INFO = "%s %s %d %s\n";
	private static final String ARTIST_INFO = "%s %s %s %d %s\n";
	private static final String ARTWORK_REGISTERED = "Registo de obra executado.\n";
	private static final String AUCTION_REGISTERED = "Registo de leilao executado.\n";
	private static final String ARTWORK_ADDED_TO_AUCTION = "Obra adicionada ao leilao.\n";
	private static final String WORK_INFO_FORMAT = "%s %s %d %d %s %s\n";
	private static final String BID_INFO = "%s %s %d\n";
	private static final String ARTWORK_INFO = "%s %s %s %s %d\n";
	private static final String ARTWORK_NO_BIDS = "%s %s sem propostas de venda.\n";
	private static final String BID_ACCEPTED = "Proposta aceite.\n";
	private static final String ARTWORK_LISTING_INFO = "%s %s %d %d %s %s\n";
	private static final String ARTIST_WORKS_LISTING = "%s %s %d %d\n";
	private static final String CLOSED_AUCTION = "Leilao encerrado.\n";

	private static final String DATA_FILE = "storedsystem.dat";

	public static void main(String[] args) {

		AuctionSystem system = load();
		Scanner in = new Scanner(System.in);
		String cmd = in.next().toLowerCase();
		while (!cmd.equals(QUIT)) {
			switch (cmd) {
			case ADD_USER:
				addUser(in, system);
				break;
			case ADD_ARTIST:
				addArtist(in, system);
				break;
			case REMOVE_USER:
				removeUser(in, system);
				break;
			case ADD_WORK:
				addWork(in, system);
				break;
			case INFO_USER:
				infoUser(in, system);
				break;
			case INFO_ARTIST:
				infoArtist(in, system);
				break;
			case INFO_WORK:
				infoWork(in, system);
				break;
			case CREATE_AUCTION:
				createAuction(in, system);
				break;
			case ADD_WORK_AUCTION:
				addWorkToAuction(in, system);
				break;
			case BID:
				bid(in, system);
				break;
			case CLOSE_AUCTION:
				closeAuction(in, system);
				break;
			case LIST_AUCTION_WORKS:
				listAuctionWorks(in, system);
				break;
			case LIST_ARTIST_WORKS:
				listArtistWorks(in, system);
				break;
			case LIST_BIDS_WORK:
				listBidsWork(in, system);
				break;
			case LIST_ART_BY_VALUE:
				listArtWorksByValue(system);
				break;
			default:
				break;
			}
			cmd = in.next().toLowerCase();
		}
		save(system);
		System.out.println("");
		System.out.println(QUIT_MESSAGE);
		in.close();
	}

	/**
	 * This command is used to add new users to our system.
	 * 
	 * @param in
	 * @param system
	 */
	private static void addUser(Scanner in, AuctionSystem system) {
		String login = in.next();
		String name = in.nextLine().trim();
		int age = in.nextInt();
		String email = in.nextLine().trim();
		try {
			System.out.println("");
			system.addUser(login, name, age, email);
			System.out.printf(USER_ADDED);
			System.out.println("");
		} catch (UnderEighteenException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		} catch (UserExistsException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		}

	}

	/**
	 * This command is used to add new artists to our system.
	 * 
	 * @param in
	 * @param system
	 */
	private static void addArtist(Scanner in, AuctionSystem system) {
		String login = in.next();
		String name = in.nextLine().trim();
		String artistName = in.nextLine();
		int age = in.nextInt();
		String email = in.nextLine().trim();
		try {
			System.out.println("");
			system.addArtist(login, name, artistName, age, email);
			System.out.printf(ARTIST_ADDED);
			System.out.println("");
		} catch (UnderEighteenException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		} catch (UserExistsException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		}

	}

	/**
	 * This command is used to remove users or artists from our system.
	 * 
	 * @param in
	 * @param system
	 */
	private static void removeUser(Scanner in, AuctionSystem system) {
		String login = in.next();
		try {
			System.out.println("");
			system.removeUser(login);
			System.out.printf(USER_REMOVED);
			System.out.println("");
		} catch (NonExistentUserException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		} catch (UserHasBidsException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		} catch (ArtistHasWorksException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		}

	}

	/**
	 * This command is used to add new artworks to our system.
	 * 
	 * @param in
	 * @param system
	 */
	private static void addWork(Scanner in, AuctionSystem system) {
		String idObra = in.next();
		String loginAuthor = in.next();
		int yearOfCreation = in.nextInt();
		String workName = in.nextLine().trim();
		try {
			System.out.println("");
			system.addArtWork(idObra, loginAuthor, yearOfCreation, workName);
			System.out.printf(ARTWORK_REGISTERED);
			System.out.println("");
		} catch (ArtworkAlreadyExistsException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		} catch (NonExistentUserException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		} catch (NotAnArtistException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		}
	}

	/**
	 * This command is used to display information about a user.
	 * 
	 * @param in
	 * @param system
	 */
	private static void infoUser(Scanner in, AuctionSystem system) {
		String login = in.next();
		try {
			System.out.println("");
			User u = system.infoUser(login);
			System.out.printf(USER_INFO, u.getLogin(), u.getName(), u.getAge(), u.getEmail());
			System.out.println("");
		} catch (NonExistentUserException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		}

	}

	/**
	 * This command is used to display information about an artist.
	 * 
	 * @param in
	 * @param system
	 */
	private static void infoArtist(Scanner in, AuctionSystem system) {
		String login = in.next();
		try {
			System.out.println("");
			User u = system.infoArtist(login);
			System.out.printf(ARTIST_INFO, u.getLogin(), u.getName(), ((Artist) u).getArtistName(), u.getAge(),
					u.getEmail());
			System.out.println("");
		} catch (NonExistentUserException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		} catch (NotAnArtistException e) {
			System.out.printf(e.getMessage());
			System.out.println("");
		}

	}

	/**
	 * This command is used to display information about an artwork.
	 * 
	 * @param in
	 * @param system
	 */
	private static void infoWork(Scanner in, AuctionSystem system) {
		String artworkID = in.nextLine().trim();
		try {
			System.out.println("");
			ArtWork work = system.getArtWorkInfo(artworkID);
			System.out.printf(WORK_INFO_FORMAT, work.getWorkID(), work.getWorkName(), work.getYear(),
					work.getHighestBid(), work.getAuthorLogin(), work.getAuthorName());
			System.out.println("");
		} catch (ArtworkDoesNotExistException e) {
			System.out.println(e.getMessage());
		}
	}

	/**
	 * This method is used to create a new auction to our system.
	 * 
	 * @param in
	 * @param system
	 */
	private static void createAuction(Scanner in, AuctionSystem system) {
		String auctionID = in.nextLine().trim();
		try {
			System.out.println("");
			system.createAuction(auctionID);
			System.out.println(AUCTION_REGISTERED);
		} catch (AuctionAlreadyExistsException e) {
			System.out.println(e.getMessage());
		}

	}

	/**
	 * This command is used to add an artwork to an auction.
	 * 
	 * @param in
	 * @param system
	 */
	private static void addWorkToAuction(Scanner in, AuctionSystem system) {
		String auctionID = in.next();
		String artworkID = in.next();
		int minValue = in.nextInt();
		try {
			System.out.println("");
			system.addArtworkToAuction(auctionID, artworkID, minValue);
			System.out.println(ARTWORK_ADDED_TO_AUCTION);
		} catch (NonExistentAuctionException e) {
			System.out.println(e.getMessage());
		} catch (ArtworkDoesNotExistException e) {
			System.out.println(e.getMessage());
		}
	}

	/**
	 * This command is used to make bid in an auction.
	 * 
	 * @param in
	 * @param system
	 */
	private static void bid(Scanner in, AuctionSystem system) {
		String auctionID = in.next();
		String artworkID = in.next();
		String userLogin = in.next();
		int value = in.nextInt();
		try {
			System.out.println("");
			system.makeBid(auctionID, artworkID, userLogin, value);
			System.out.println(BID_ACCEPTED);
		} catch (NonExistentUserException e) {
			System.out.println(e.getMessage());
		} catch (NonExistentAuctionException e) {
			System.out.println(e.getMessage());
		} catch (ArtWorkNotInAuctionException e) {
			System.out.println(e.getMessage());
		} catch (BidTooLowException e) {
			System.out.println(e.getMessage());
		}

	}

	/**
	 * This command is used to close an auction.
	 * 
	 * @param in
	 * @param system
	 */
	private static void closeAuction(Scanner in, AuctionSystem system) {
		String auctionID = in.nextLine().trim();
		try {
			System.out.println("");
			Iterator<Bid> bids = system.closeAuction(auctionID);
			System.out.printf(CLOSED_AUCTION);
			while (bids.hasNext()) {
				Bid bid = bids.next();
				if (bid.getValue() != 0) {
					System.out.printf(ARTWORK_INFO, bid.getArtWorkID(), bid.getWorkName(), bid.getLogin(), bid.getName(),
							bid.getValue());// check methods
				} else {
					System.out.printf(ARTWORK_NO_BIDS, bid.getArtWorkID(), bid.getWorkName());
				}
			}
			System.out.println("");
		} catch (NonExistentAuctionException e) {
			System.out.println(e.getMessage());
		}

	}

	/**
	 * This command is used to list all the artworks that are in an auction.
	 * 
	 * @param in
	 * @param system
	 */
	private static void listAuctionWorks(Scanner in, AuctionSystem system) {
		String auctionID = in.nextLine().trim();
		try {
			System.out.println("");
			Iterator<ArtWork> allArtWorks = system.listAllArtWorksInAuction(auctionID);
			while (allArtWorks.hasNext()) {
				ArtWork art = allArtWorks.next();
				System.out.printf(ARTWORK_LISTING_INFO, art.getWorkID(), art.getWorkName(), art.getYear(),
						art.getHighestBid(), art.getAuthorLogin(), art.getAuthorName());
			}
			System.out.println("");
		} catch (NonExistentAuctionException e) {
			System.out.println(e.getMessage());
		} catch (AuctionIsEmptyException e) {
			System.out.println(e.getMessage());
		}

	}
	
	private static void listArtistWorks(Scanner in, AuctionSystem system) {
		String login = in.nextLine().trim();
		try {
			System.out.println("");
			Iterator<Entry<String, ArtWork>> allArtistWorks = system.listAllArtistWorks(login);
			while(allArtistWorks.hasNext()) {
				ArtWork art = allArtistWorks.next().getValue();
				System.out.printf(ARTIST_WORKS_LISTING, art.getWorkID(), art.getWorkName(), art.getYear(), art.getHighestBid());
			}
			System.out.println("");
		}catch (NonExistentUserException e) {
			System.out.println(e.getMessage());
		} catch (NotAnArtistException e) {
			System.out.println(e.getMessage());
		} catch (ArtistHasNoArtworksException e) {
			System.out.println(e.getMessage());
		}

	}

	/**
	 * This command is used to list all the bids made to an certain artwork in an
	 * auction.
	 * 
	 * @param in
	 * @param system
	 */
	private static void listBidsWork(Scanner in, AuctionSystem system) {
		String auctionID = in.next();
		String artworkID = in.nextLine().trim();
		try {
			System.out.println("");
			Iterator<Bid> allBids = system.listAllBids(auctionID, artworkID);
			while (allBids.hasNext()) {
				Bid bid = allBids.next();
				System.out.printf(BID_INFO, bid.getLogin(), bid.getName(), bid.getValue());
			}
			System.out.println("");
		} catch (NonExistentAuctionException e) {
			System.out.println(e.getMessage());
		} catch (ArtWorkNotInAuctionException e) {
			System.out.println(e.getMessage());
		} catch (ArtWorkHasNoBidsException e) {
			System.out.println(e.getMessage());
		}

	}

	
	private static void listArtWorksByValue(AuctionSystem system) {
		try {
			System.out.println("");
			Iterator<ArtWork> it = system.listArtWorksByValue();
			while(it.hasNext()) {
				ArtWork art = it.next();
				System.out.printf(ARTWORK_LISTING_INFO, art.getWorkID(), art.getWorkName(), art.getYear(), art.getHighestBid(), art.getAuthorLogin(), art.getAuthorName());
			}
			System.out.println("");
		}
		catch(NoArtWorksSoldException e) {
			System.out.println(e.getMessage());
		}
	}
	
	
	/**
	 * This is used to save our systems state after we close it.
	 * 
	 * @param system
	 */
	private static void save(AuctionSystem system) {
		try {
			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE));
			oos.writeObject(system);
			oos.flush();
			oos.close();
		} catch (IOException e) {
			System.out.println("");
		}
	}

	/**
	 * This is used to load the previous state of our system.
	 * 
	 * @return
	 */
	private static AuctionSystem load() {
		AuctionSystem system = null;
		try {
			ObjectInputStream file = new ObjectInputStream(new FileInputStream(DATA_FILE));
			system = (AuctionSystem) file.readObject();
			file.close();
			return system;
		} catch (IOException e) {
			return new SystemClass();
		} catch (ClassNotFoundException e) {
			return new SystemClass();
		}
	}

}
