package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class BidTooLowException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public BidTooLowException() {
		super("Valor proposto abaixo do valor minimo.\n");
	}

	public BidTooLowException(String message) {
		super(message);
	}

}
