package priorityqueue;

import org.junit.jupiter.api.Test;
import queue.Queue;

import static org.junit.jupiter.api.Assertions.*;

public class TestPriorityQueue2 {

    @Test
    public void test(){
        PriorityQueue2<Entry> pq = new PriorityQueue2<>(5);
        pq.offer(new Entry("task1",4));
        pq.offer(new Entry("task2",3));
        pq.offer(new Entry("task3",2));
        pq.offer(new Entry("task4",5));
        pq.offer(new Entry("task5",1));
        assertFalse(pq.offer(new Entry("task6",7)));

        assertEquals("task4",pq.peek().value);
        assertEquals("task4",pq.pool().value);
        assertEquals("task1",pq.pool().value);
        assertEquals("task2",pq.pool().value);
        assertEquals("task3",pq.pool().value);
        assertEquals("task5",pq.pool().value);



    }
}
