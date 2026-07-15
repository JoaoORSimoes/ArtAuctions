package artAuctions;

public class NoArtWorksSoldException extends Exception {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public NoArtWorksSoldException() {
		super("Nao existem obras ja vendidas em leilao.\n");
	}

	public NoArtWorksSoldException(String message) {
		super(message);
	}

}
