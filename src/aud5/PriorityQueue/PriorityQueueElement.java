package aud5.PriorityQueue;

public class PriorityQueueElement<T> implements Comparable<PriorityQueueElement<T>>{

    public PriorityQueueElement(T element, int priority) {
        this.element = element;
        this.priority = priority;
    }

    private T element;
    private int priority;

    public T getElement() {
        return element;
    }

    public void setElement(T element) {
        this.element = element;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "PriorityQueueElement{" +
                "element=" + element +
                ", priority=" + priority +
                '}';
    }


    @Override
    public int compareTo(PriorityQueueElement<T> o) {
        return Integer.compare(this.priority, o.priority);
    }
}
