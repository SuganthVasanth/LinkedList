class Node {
	int data;
	Node next;

	Node(int val) {
		data = val;
		next = null;
	}
}

class List1 {
	Node tail, head;
	int count = 0;

	public void addFirst(int val) {
		if (head == null) {
			head = tail = new Node(val);
			count++;
			return;
		}
		Node nn = new Node(val);
		nn.next = head;
		head = nn;
		count++;
	}

	public void addLast(int val) {
		if (head == null) {
			head = tail = new Node(val);
			count++;
			return;
		}
		Node nn = new Node(val);
		tail.next = nn;
		tail = nn;
		count++;
	}

	public void printList() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
	}

	public int size() {
		return count;
	}

	public void insert(int pos, int val) {
		if (pos >= size()) {
			addLast(val);
			System.out.print("calling addLast() method ");
		}
		else if(pos<=0){
			addFirst(val);
			System.out.print("calling addFirst() method ");
		}
		else{
			count++;
			Node th=head;
			while(pos!=1){
				th=th.next;
				pos--;
			}
			Node nn=new Node(val);
			nn.next=th.next;
			th.next=nn;
		}
	}

}

class Test {
	public static void main(String[] args) {
		List1 list = new List1();
		list.addFirst(10);
		list.addFirst(60);
		list.addLast(70);
		list.addLast(66);
		list.addFirst(99);
		// System.out.print(list.head.data);
		list.printList();
		list.insert(3, 501);
		System.out.println(list.size());
		list.printList();
	}
}
