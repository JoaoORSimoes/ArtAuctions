package artAuctions;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class ArtistHasWorksException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ArtistHasWorksException() {
		super("Artista com obras em leilao.\n");
	}

	public ArtistHasWorksException(String message) {
		super(message);
	}

}
