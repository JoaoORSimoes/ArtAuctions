package dataStructures;  

/**
 * Separate Chaining Hash table implementation
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key, must extend comparable
 * @param <V> Generic Value 
 */
public class SepChainHashTable<K extends Comparable<K>, V> extends HashTable<K,V> { 
	

	/**
	 * Serial Version UID of the Class.
	 */
    static final long serialVersionUID = 0L;

	/**
	 * The array of dictionaries.
	 */
    protected Dictionary<K,V>[] table;


    /**
     * Constructor of an empty separate chaining hash table,
     * with the specified initial capacity.
     * Each position of the array is initialized to a new ordered list
     * maxSize is initialized to the capacity.
     * @param capacity defines the table capacity.
     */
    @SuppressWarnings("unchecked")    
    public SepChainHashTable( int capacity ) {
        int arraySize = HashTable.nextPrime((int) (1.1 * capacity));
        // Compiler gives a warning.
        table = (Dictionary<K,V>[]) new Dictionary[arraySize]; //usar uma sepchainHashTble htaux auxiliar para o rehash
        for ( int i = 0; i < arraySize; i++ )
            table[i] = new OrderedDoubleList<K,V>();
        maxSize = capacity;
        currentSize = 0;
    }                                      

 
    public SepChainHashTable( )
    {
        this(DEFAULT_CAPACITY);
    }                                                                

    /**
     * Returns the hash value of the specified key.
     * @param key to be encoded
     * @return hash value of the specified key
     */
    protected int hash( K key )
    {
        return Math.abs( key.hashCode() ) % table.length;
    } 

    @Override
    public V find( K key ) {
        return table[ this.hash(key) ].find(key);
    }

    @Override
    public V insert( K key, V value ) {
        if ( this.isFull() ) {
        		this.rehash();
        }
        Dictionary<K, V> list = table[this.hash(key)];
        if(list.isEmpty()) {
        	currentSize++;
        }
        return list.insert(key, value);   
    }
    
    
    @SuppressWarnings("unchecked")
	private void rehash() {
    	int newSize = maxSize*2;
    	Dictionary<K, V>[] newTable = (Dictionary<K, V>[]) new Dictionary[newSize];
    	 for ( int i = 0; i < newSize; i++ ) {
             newTable[i] = new OrderedDoubleList<K,V>();   
    	 }
    	 for (int i = 0; i < table.length; i++) {
    	        Dictionary<K, V> currentDictionary = table[i];
    	        Iterator<Entry<K,V >> it = currentDictionary.iterator();
    	        while(it.hasNext()) {
    	        	Entry<K, V> entry = it.next();
    	        	  K key = entry.getKey();
    	              V value = entry.getValue();
    	            int newIndex = Math.abs(key.hashCode()) % newSize;
    	            newTable[newIndex].insert(key, value);
    	        }
    	 }
    	 table = newTable;
    	 maxSize = newSize;   
    }

    @Override
    public V remove( K key ) {
    	Dictionary<K, V> list = table[this.hash(key)];
    	V value = list.remove(key);
    	if(value != null) {
    		currentSize--;
    	}
    	return value;	 
    }
    
    @Override
    public Iterator<Entry<K,V>> iterator( ) {
    	return new SepChainHashTableIterator<>(this);
    } 
   
}