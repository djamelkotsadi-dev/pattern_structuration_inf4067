public class DList {
    protected DNode head, tail;

    /* insere o avant pos (a la fin si pos == null) */
    public void insert(DNode pos, Object o) {
        if (pos == null) { insertTail(o); return; }
        DNode n = new DNode(o);
        n.next = pos;
        n.prev = pos.prev;
        if (pos.prev != null) pos.prev.next = n; else head = n;
        pos.prev = n;
    }

    public void remove(DNode pos) {
        if (pos == null) return;
        if (pos.prev != null) pos.prev.next = pos.next; else head = pos.next;
        if (pos.next != null) pos.next.prev = pos.prev; else tail = pos.prev;
    }

    public void insertHead(Object o) {
        DNode n = new DNode(o);
        n.next = head;
        if (head != null) head.prev = n; else tail = n;
        head = n;
    }

    public void insertTail(Object o) {
        DNode n = new DNode(o);
        n.prev = tail;
        if (tail != null) tail.next = n; else head = n;
        tail = n;
    }

    public Object removeHead() {
        if (head == null) return null;
        Object v = head.valeur;
        remove(head);
        return v;
    }

    public Object removeTail() {
        if (tail == null) return null;
        Object v = tail.valeur;
        remove(tail);
        return v;
    }

    public Object getHead() { return head == null ? null : head.valeur; }
    public Object getTail() { return tail == null ? null : tail.valeur; }
}
