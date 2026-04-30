
public class Start {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Node tres = new Node(3);
		Node quatro = new Node(4);
		Node cinco = new Node(5);
		Node um = new Node(1);
		
		DoublyLinkedList listaTeste = new DoublyLinkedList();
		listaTeste.addFirst(tres);
		listaTeste.addLast(quatro);
		listaTeste.addFirst(cinco);

		System.out.println(listaTeste);
	
		System.out.println("inserir após o 3");
		listaTeste.addAfter(um,3 );
		System.out.println(listaTeste);
		listaTeste.remove(4);
		System.out.println(listaTeste);
		listaTeste.remove(3);
		System.out.println(listaTeste);
		listaTeste.remove(5);
		System.out.println(listaTeste);
		listaTeste.remove(1);
		System.out.println(listaTeste);
	}

}
