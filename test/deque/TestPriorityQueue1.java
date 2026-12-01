package deque;

import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.DeferredImportSelector;
import queue.Entry;
import queue.Priority;
import queue.PriorityQueue1;
import static org.junit.jupiter.api.Assertions.*;


public class TestPriorityQueue1 {

    @Test
    public void poll(){
        PriorityQueue1<Entry> queue = new PriorityQueue1<>(5);
        queue.offer(new Entry("task1",4));
        queue.offer(new Entry("task2",3));
        queue.offer(new Entry("task3",2));
        queue.offer(new Entry("task4",5));
        queue.offer(new Entry("task5",1));

        assertFalse(queue.offer(new Entry("task6",7)));

        assertEquals(5,queue.pool().priority());
        assertEquals(4,queue.pool().priority());
        assertEquals(3,queue.pool().priority());
        assertEquals(2,queue.pool().priority());
        assertEquals(1,queue.pool().priority());


    }
}
