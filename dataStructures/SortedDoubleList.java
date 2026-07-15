package dataStructures;

import artAuctions.Comparator;

public class SortedDoubleList<E> extends DoubleList<E> {

	/**
	 * 
	 */
	private static final long serialVersionUID = 0L;
	
	protected Comparator<E> comparator;
	
	public SortedDoubleList(Comparator<E> comparator) {
		super();
		this.comparator = comparator;
	}
	
	public void addSort(E element) {
		if(this.isEmpty()) {
			this.addFirst(element);
		}
		else if(comparator.compare(head.getElement(), element) > 0) {
			this.addFirst(element);
		}
		else if(comparator.compare(tail.getElement(), element) < 0) {
			this.addLast(element);
		}
		else {
			DoubleListNode<E> current = head;
			while(current != null && comparator.compare(current.getElement(), element) < 0) {
				current = current.getNext();	
			}
			int position = this.find(current.getElement());
			this.addMiddle(position, element);
			
			//DoubleListNode<E> node = this.findNode(element);
			//if(comparator.compare(node.getElement(), element) > 0) {
				//this.addMiddle(this.findNode(element), element);
			}
		}
}

