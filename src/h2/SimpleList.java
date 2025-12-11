package h2;

public class SimpleList {
	public Node head;
	public SimpleList() {
		this.head = new Node(Integer.MIN_VALUE);
	}
	public Node getFirst() {
		if (head.next == null) {
			return null;
		}
		return head.next;
	}
	public Node getLast() {
		if (head.next == null) {
			return null;
		}
		Node current = head.next;
		while (current.next != null) {
			current = current.next;
		}
		return current;
	}
	public void append(int newValue) {
		 Node newNode = new Node(newValue);
		    Node current = head;
		    while (current.next != null) {
		        current = current.next;
		    }
		    current.next = newNode;
	}
	public Node findFirst(int value) {
		 Node current = head.next;
		  while (current != null) {
	            if (current.value == value) {
	                return current;
	            }
	            current = current.next;
	        }
	        return null;
	}
	public boolean insertAfter(int preValue, int newValue) {
		Node current = head.next;

        while (current != null && current.value != preValue) {
            current = current.next;
        }

        if (current == null) {
            return false;
        }

        Node newNode = new Node(newValue);
        newNode.next = current.next;
        current.next = newNode;

        return true;
	}
	public boolean delete(int value) {
		 Node prev = head;       
	     Node current = head.next;
	     if (value == head.value) {
	    	    return false;
	    	}

	     while (current != null && current.value != value) {
	            prev = current;
	            current = current.next;
	        }
	        if (current == null) {
	            return false;
	        }
	        prev.next = current.next;
	        return true;
	}
	
}
