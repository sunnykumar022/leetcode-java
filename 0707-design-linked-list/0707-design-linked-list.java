class Node{
    int val;
    Node next;
    public Node(int val){
        this.val=val;

    }
}

class MyLinkedList {
    int size;
    Node head;
    public MyLinkedList() {
        head=new Node(0);
        this.size=0;
    }
    
    public int get(int index) {
        if(index<0) return -1;
        if(index>=size) return -1;
        Node cur=head;
        for(int i=0;i<=index;i++){
            cur=cur.next;
        }
        return cur.val;
    }

    
    public void addAtHead(int val) {
        addAtIndex(0,val);    
    }
    
    public void addAtTail(int val) {
        addAtIndex(size,val);
    }
    
    public void addAtIndex(int index, int val) {
        if(index< 0) return ;
        if(index>size) return;

        Node cur=head;
        size++;
        for(int i=0;i<index;i++){
            cur=cur.next;
        }
        Node newNode=new Node(val);
        newNode.next=cur.next;
        cur.next=newNode;
    }
    
    public void deleteAtIndex(int index) {
        if(index<0) return;
        if(index>=size) return;
        Node cur=head;
        for(int i=0;i<index;i++){
             cur=cur.next;
        }
        size--;
        cur.next=cur.next.next;

    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */