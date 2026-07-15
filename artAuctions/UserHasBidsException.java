package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class UserHasBidsException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public UserHasBidsException() {
		super("Utilizador com propostas submetidas.\n");
	}

	public UserHasBidsException(String message) {
		super(message);
	}

}
