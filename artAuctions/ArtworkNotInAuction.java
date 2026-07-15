package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class ArtworkNotInAuction extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ArtworkNotInAuction() {
		super("Obra inexistente no leilao.\n");
	}

	public ArtworkNotInAuction(String message) {
		super(message);
	}
}
