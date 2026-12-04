/* Adapte la classe DList en interface de la pile Stack */
public class DListImpStack extends DList implements Stack {
    public void push(Object o) {
        insertTail(o);
    }

    public Object pop() {
        return removeTail();
    }

    public Object top() {
        return getTail();
    }
}
