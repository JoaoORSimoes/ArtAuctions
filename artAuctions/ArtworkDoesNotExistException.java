package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class ArtworkDoesNotExistException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ArtworkDoesNotExistException() {
		super("Obra inexistente.\n");
	}

	public ArtworkDoesNotExistException(String message) {
		super(message);
	}

}
