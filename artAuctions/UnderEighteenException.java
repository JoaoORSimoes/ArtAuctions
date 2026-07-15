package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class UnderEighteenException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UnderEighteenException() {
		super("Idade inferior a 18 anos.\n");
	}

	public UnderEighteenException(String message) {
		super(message);
	}
}
