package SinglyLinkedList;
public class SinglyyLL1 {
Node head=null;
void inBegin(int data) {
Node newnode=new Node( data);
newnode.next=head;
head=newnode;
return;
}
void atEnd(int data) {
Node newnode=new Node( data);
if(head==null) {
inBegin(data);
return;
}
Node current=head;
while(current.next!=null) {
current=current.next;
}
current.next=newnode;
newnode=current;
return;
}
void atPos(int data,int pos) {
Node newnode=new Node( data);
if(pos==0 && head==null) {
inBegin(data);
}
Node current=head;
int i=1;
while (current!=null) {
if(i==pos) {
newnode.next=current.next;
current.next=newnode;
}
i++;
current=current.next;
}
return;
}
//Insert after a value

	void afterVal(int data,int val) {

		if(head==null) {

			System.out.println("LL is Empty");

			return;

		}

		Node current=head;

		while(current.next!=null && current.data!=val) {

			 current=current.next;

		}

		if(current.data==val) {

			Node newNode=new Node(data);

			newNode.next=current.next;

			current.next=newNode;

			return;

		}

		System.out.println("value  not found in LL");

	}
	
	
	
	void beforeVal(int data,int val) {

		if(head==null) {

			System.out.println("LL is Empty");

			return;

		}
		if(head.data==val) {
			inBegin(data);
			return;
		}
		Node current=head;
		while(current.next.next!=null && current.next.data!=val) {

			 current=current.next;

		}
		if(current.next!=null && current.next.data==val) {
			Node newNode=new Node(data);

			newNode.next=current.next;

			current.next=newNode;

			return;
		}
		

		if(current.next.data==val) {

			Node newNode=new Node(data);

			newNode.next=current.next;

			current.next=newNode;

			return;

		}

		System.out.println("value  not found in LL");

	}
	
	
	
void delAthead() {
head=head.next;
    return;
}
void delAtend() {
Node current=head;
while(current.next.next!=null) {
current=current.next;
}
current.next=null;

return;
}

void printLL() {
if(head==null) {
System.out.println("List is empty");
return;
}
Node current=head;
while(current.next!=null) {
System.out.print(current.data+"-------->");
current=current.next;
}
System.out.println(current.data);
}
}
