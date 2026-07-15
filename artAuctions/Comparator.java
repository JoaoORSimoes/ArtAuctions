package artAuctions;

public interface Comparator<T> {
	
	/**
	 * compares artwork
	 * @param art1
	 * @param art2
	 * @return
	 */
	int compare(T art1, T art2);

}
