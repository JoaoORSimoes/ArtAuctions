package artAuctions;

import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public interface Artist extends User {
	/**
	 * Returns the artist name.
	 * 
	 * @return artistic name.
	 */
	String getArtistName();

	/**
	 * 
	 * @param artwork
	 */
	void addArtwork(ArtWork artwork);
	
	/**
	 * This method list all the artist artworks.
	 * 
	 * @return list of artwroks.
	 */
	public Iterator<Entry<String,ArtWork>> getWorks();

	
}
