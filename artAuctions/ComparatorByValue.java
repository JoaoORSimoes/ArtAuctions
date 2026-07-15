package artAuctions;

public class ComparatorByValue implements Comparator<ArtWork> {
	
	public int compare(ArtWork art1, ArtWork art2) {
		int bid1 = art1.getHighestBid();
		int bid2 = art2.getHighestBid();
		
		if (bid1 > bid2) {
			return -1;
		}
		if (bid1 < bid2) {
			return 1;
		}
	    return art1.getWorkName().compareTo(art2.getWorkName());
	}

}
