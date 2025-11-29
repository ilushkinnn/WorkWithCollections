package perf;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;


public class ListPerfTestTest {

    @Test
    void sanityTest() {
        ListPerfTest tester = new ListPerfTest();
        
        // Используем var вместо конкретного типа
        var results = tester.runAllTests(100);

        Assertions.assertTrue(results.size() > 0, "Должны быть результаты");

        for (var r : results) {
            Assertions.assertTrue(r.count == 100 || r.count == 10 || r.count == 50,
                "Count должен соответствовать операции");
            Assertions.assertTrue(r.timeNs >= 0, "Время не может быть отрицательным");
            Assertions.assertNotNull(r.method);
            Assertions.assertNotNull(r.listType);
        }
    }

    @Test
    void testAllMethodsCovered() {
        ListPerfTest tester = new ListPerfTest();
        var results = tester.runAllTests(50);

        String[] expectedMethods = {
            "add_end", "add_begin", "add_middle", "get_random", "get_sequential",
            "remove_end", "remove_begin", "remove_middle", "contains", "indexOf",
            "iterator", "listIterator", "addAll", "removeAll", "retainAll",
            "set", "clear", "toArray", "subList"
        };

        for (String method : expectedMethods) {
            boolean hasArrayList = false;
            boolean hasLinkedList = false;

            for (var r : results) {
                if ("ArrayList".equals(r.listType) && method.equals(r.method)) {
                    hasArrayList = true;
                }
                if ("LinkedList".equals(r.listType) && method.equals(r.method)) {
                    hasLinkedList = true;
                }
            }

            Assertions.assertTrue(hasArrayList, "ArrayList " + method + " test missing");
            Assertions.assertTrue(hasLinkedList, "LinkedList " + method + " test missing");
        }
    }
}