package artAuctions;

import dataStructures.*;

/**
 * @author Joao Simoes (56946) jfd.simoes@campus.fct.unl.pt
 * @author Sofia Diogo (63458) s.diogo@campus.fct.unl.pt
 */
public class ArtistClass extends UserClass implements Artist {

	/**
	 * This class is used to store and manage all the information regarding artists.
	 */
	private static final long serialVersionUID = 1L;
	// Variables to store and manage artists information.

	String artistName;
	Dictionary<String, ArtWork> works;

	/**
	 * The Artist class constructor, where variables are initialized.
	 * 
	 * @param login
	 * @param name
	 * @param artistName
	 * @param age
	 * @param email
	 */
	public ArtistClass(String login, String name, String artistName, int age, String email) {
		super(login, name, age, email);
		this.artistName = artistName;
		works = new OrderedDoubleList<>();
	}

	@Override
	public String getArtistName() {
		return artistName;
	}
	
	@Override
	public void addArtwork(ArtWork artwork) {
		works.insert(artwork.getWorkName(), artwork);
	}

	@Override
	public Iterator<Entry<String,ArtWork>> getWorks() {
		return works.iterator();
	}

}
