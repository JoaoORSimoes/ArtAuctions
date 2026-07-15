package artAuctions;

public class ArtistHasNoArtworksException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ArtistHasNoArtworksException() {
		super("Artista sem obras.\n");
	}

	public ArtistHasNoArtworksException(String message) {
		super(message);
	}

}