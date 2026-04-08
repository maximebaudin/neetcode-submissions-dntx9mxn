class LinkedList {

    private Node head;
    private Node tail;

    public class Node{
        public Node next;
        public int val;
    }


    public LinkedList() {
        this.head = null;
        this.tail = null;
    }

    public int get(int index) {

        //Cas liste vide
        if(this.head == null) return -1;

        int i = 0;
        Node currentNode = this.head;
        while (i <= index) {
            if(i == index) {
                return currentNode.val;
            }
            i++;
            currentNode = currentNode.next;
            if(currentNode == null) return -1;
        }
        return -1;
    }

    public void insertHead(int val) {
        Node newNode = new Node();
        newNode.val = val;
        newNode.next = this.head;

        this.head = newNode;
        if(this.tail == null) this.tail = newNode;
    }

    public void insertTail(int val) {
        Node newNode = new Node();
        newNode.val = val;

        //Cas limite : liste vide
        if(this.tail == null && this.head == null){
            this.tail = newNode;
            this.head = newNode;
            return;
        }

        this.tail.next = newNode;
        this.tail = newNode;

    }

    public boolean remove(int index) {
        
        //Cas limite : liste vide
        if(this.head == null) return false;

        //Cas limite : on supprime la head
        if(index == 0){
            this.head = this.head.next;
            return true;
        }

        int i = 0;
        Node currentNode = this.head;
        Node previousNode = null;
        while (i <= index) {

            if(i == index) {

                // currentNode à delete
                // recuperer reference precedente
                // faire pointer reference rpecedente vers reference suivante
                previousNode.next = currentNode.next;

                //Cas ou on supprime le tail
                if (currentNode.next == null) this.tail = previousNode;

                return true;
            }
            i++;

            previousNode = currentNode;
            currentNode = currentNode.next;

            if(currentNode == null) return false;
        }
        return false;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> res = new ArrayList();
        Node currentNode = this.head;
        while (currentNode != null) {
            res.add(currentNode.val);
            currentNode = currentNode.next;
        }
        return res;
    }
}
