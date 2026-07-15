package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class ArtWorkNotInAuctionException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ArtWorkNotInAuctionException() {
		super("Obra inexistente no leilao.\n");
	}

	public ArtWorkNotInAuctionException(String message) {
		super(message);
	}

}
