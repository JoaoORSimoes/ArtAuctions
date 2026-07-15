package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class BidNotTooLowException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public BidNotTooLowException() {
		super("Valor proposto abaixo do valor minimo.\n");
	}

	public BidNotTooLowException(String message) {
		super(message);
	}
}
