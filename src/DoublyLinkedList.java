
public class DoublyLinkedList {
	private Node head = null; 
	private Node tail; 
	private int size=0; 
	
	//construtor
	public DoublyLinkedList() {
		super();
	}
	
	public void addLast(Node newNode) {
		if (size == 0) {
			head = newNode;
		} else
			tail.setNext(newNode);
		newNode.setPrevious(tail);
		tail = newNode;
		size++;
	}
	
	public Node search(int value) {
		
		Node aux = head;
		boolean notFound = true;
		while (notFound && aux != null) {
			if (aux.getValue() == value)
				notFound = false;
			else 
				aux = aux.getNext();
		}
		return aux;
	}
	
	public void addAfter(Node newNode, int value) {
		Node aux;
		aux = search(value);
		if (aux == tail) {
			addLast(newNode);
			return;
		}
		if (aux != null) {
			newNode.setPrevious(aux);
			newNode.setNext(aux.getNext());
			aux.setNext(newNode);
			newNode.getNext().setPrevious(newNode);
			size++;	
		}	
	}

	
	public void addFirst(Node newNode) {
		if (size==0)
			tail = newNode;
		else { 
			newNode.setNext(head);
			head.setPrevious(newNode);
		}
		head = newNode;
		size++;
	}

	public int getSize() {
		return size;
	}

	public String toString() {
		String toPrint = "";
		Node auxNode = head;
		for (int i = 0; i< size; i++) {
			toPrint = toPrint + auxNode.getValue() + " ";
			auxNode = auxNode.getNext();
		}	
		if (toPrint =="") toPrint="Lista vazia";
		return toPrint;
	}

	public Node getHead() {
		return head;
	}
	public void setHead(Node head) {
		this.head = head;
	}
	public Node getTail() {
		return tail;
	}
	public void setTail(Node tail) {
		this.tail = tail;
	}
	
	public void removeFirst() {
		if (size == 0) 
			return;
		
		head = head.getNext();
		if (head != null)
			head.setPrevious(null);
		size--;
		if (size == 0) 
			head = tail = null;
	}
	
	public void removeFromBack() {
	   if (size==0) 
		   return;
	   
	   tail = tail.getPrevious();
	   tail.setNext(null);	
	   size--;
	   if (size ==0) 
		   head = tail = null;	   
	}
	
	public void remove(int value) {
		if (size==0) 
			return;
		Node found = search(value);
		if (found == null)
			return;
		if (found == head) { 
			removeFirst();
			return;
		}	
		if (found == tail) {
			
			removeFromBack();
			return;
		}	
		
		Node aux = found.getPrevious();
		
		aux.setNext(found.getNext());
		size--;
	}
}