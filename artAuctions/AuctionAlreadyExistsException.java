package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class AuctionAlreadyExistsException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public AuctionAlreadyExistsException() {
		super("Leilao existente.\n");
	}

	public AuctionAlreadyExistsException(String message) {
		super(message);
	}

}
