package dataStructures;  
import java.util.NoSuchElementException;

public class SepChainHashTableIterator<K extends Comparable<K>, V> implements Iterator<Entry<K, V>> {

	/**
	 * 
	 */
    private static final long serialVersionUID = 1L;
	
    private final SepChainHashTable<K, V> hashTable;
    private int counter;
    private Iterator<Entry<K, V>> currentIterator;

    public SepChainHashTableIterator(SepChainHashTable<K, V> hashTable) {
        this.hashTable = hashTable;
        this.counter= 0;
        this.rewind();
    }

    @Override
    public boolean hasNext() {
        return currentIterator != null && currentIterator.hasNext();
    }

    @Override
    public Entry<K, V> next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Entry<K, V> entry = currentIterator.next();
        if (!currentIterator.hasNext()) {
        	counter++;
        	if (counter < hashTable.maxSize) {
        		this.rewind();
            } else {
                currentIterator = null;
            }
        }
        return entry;
    }
    
	@Override
	public void rewind() {
		currentIterator = hashTable.table[counter].iterator();
    	while(counter < hashTable.maxSize && !currentIterator.hasNext()) {
    		counter++;
    		currentIterator = hashTable.table[counter].iterator();
    	}
    	currentIterator.rewind();
    }

}
