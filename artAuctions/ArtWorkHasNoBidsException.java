package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class ArtWorkHasNoBidsException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ArtWorkHasNoBidsException() {
		super("Obra sem propostas.\n");
	}

	public ArtWorkHasNoBidsException(String message) {
		super(message);
	}

}
