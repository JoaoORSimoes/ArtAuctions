package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class AuctionIsEmptyException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public AuctionIsEmptyException() {
		super("Leilao sem obras.\n");
	}

	public AuctionIsEmptyException(String message) {
		super(message);
	}

}
