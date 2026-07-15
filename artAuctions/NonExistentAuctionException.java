package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class NonExistentAuctionException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NonExistentAuctionException() {
		super("Leilao inexistente.\n");
	}

	public NonExistentAuctionException(String message) {
		super(message);
	}

}
