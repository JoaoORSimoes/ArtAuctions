package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class ArtistHasWorksInAuctionException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ArtistHasWorksInAuctionException() {
		super("Artista com obras em leilao.");
	}

	public ArtistHasWorksInAuctionException(String message) {
		super(message);
	}
}
