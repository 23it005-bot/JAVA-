package SinglyLinkedList;

public class SinglyLL {
	Node head=null;
	void inBegin(int data) {
		Node newNode=new Node(data);
		newNode.next=head;
		head=newNode;
		return;
	}
	  void atEnd(int data) {
		  Node newnode=new Node( data);
	    	 Node current=head;
	  
		  if(head==null) {
				System.out.println("LL is empty");
				return;
		  }
	    	 while(current.next!=null) {
	    		 current=current.next;
	    	 }
	    	 current.next=newnode;
	    	 newnode=current;	
	    	 return;
	     }
	  void atPos(int pos,int data) {
	    	 if(head==null && pos!=0) {
	    		 System.out.println("cannt insert");
				  return;
			  }
		  if(pos==0) {
			  inBegin(data);
			  return;
		  }
		  int count=1;
		  Node current=head;
		  while(current.next!=null) {
			  if(count==pos) {
				  Node newNode=new Node(data);
				  newNode.next=current.next;
				  current.next=newNode;
				  return;
			  }
			  count++;
			  current=current.next;
		  }
		  System.out.println("index out of bound");
		  return;
	  }
	  void printLL() {
		if(head==null) {
			System.out.println("LL is empty");
			return;
		}
		Node current=head;
		while(current.next!=null) {
			System.out.print(current.data+" ---> ");
			current=current.next;
			}
		System.out.println(current.data);
		}
}
