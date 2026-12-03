package priorityqueue;

import queue.Queue;

public class PriorityQueue1<E extends Priority> implements Queue<E> {

    Priority [] array;
    int size = 0;

    public PriorityQueue1(int capacity) {
        array = new Priority[capacity];
    }

    @Override
    public boolean offer(E value) {
        if(isFull()){
            return false;
        }
        array[size++] = value;
        return true;
    }

    private int selectMax(){
        int max = 0;
        for (int i = 0; i < size; i++){
            if(array[i].priority() > array[max].priority()){
                max = i;
            }
        }
        return max;
    }

    @Override
    public E pool() {
        if(isEmpty()){return null;}
        int max = selectMax();
        E e = (E)array[max];
        remove(max);
        return e ;
    }

    private void remove(int index){
        if(index < size - 1){
            System.arraycopy(array,index+1,array,index,size-1-index);
        }
        size--;
    }

    @Override
    public E peek() {
        if(isEmpty()){return null;}
        int max = selectMax();
        return (E)array[max];
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean isFull() {
        return size == array.length;
    }
}
