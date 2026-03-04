package SinglyLinkedList;

public class SLLDriver {
	public static void main(String[] args) {
		SinglyyLL1 sll=new SinglyyLL1();
		sll.inBegin(5);
		sll.inBegin(6);
		sll.inBegin(8);
		sll.inBegin(9);
		sll.atEnd(7);
		sll.atEnd(2);
		sll.atEnd(10);
		sll.atEnd(22);
		sll.atPos(3, 22);
		sll. printLL();
		//SinglyyLL1 sll1=new SinglyyLL1();
		sll.delAthead() ;
		sll. printLL();
		sll. afterVal(33,5);
		sll. printLL();
		sll. beforeVal(66,5);
		sll. beforeVal(69,22);
		sll.inBegin(57);
		sll. printLL();
	}
}
