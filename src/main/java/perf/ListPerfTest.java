package perf;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class ListPerfTest {
    
    public static class Result {
        public final String listType;
        public final String method;
        public final int count;
        public final long timeNs;
        
        public Result(String listType, String method, int count, long timeNs) {
            this.listType = listType;
            this.method = method;
            this.count = count;
            this.timeNs = timeNs;
        }
    }
    
    public List<Result> runAllTests(int operationCount) {
        List<Result> results = new ArrayList<>();
        
        // Тестируем ArrayList
        results.addAll(testList("ArrayList", new ArrayList<>(), operationCount));
        
        // Тестируем LinkedList
        results.addAll(testList("LinkedList", new LinkedList<>(), operationCount));
        
        return results;
    }
    
    public List<Result> testList(String listType, List<Integer> list, int operationCount) {
        List<Result> results = new ArrayList<>();
        
        // Базовые операции
        results.add(new Result(listType, "add_end", operationCount, testAddEnd(list, operationCount)));
        results.add(new Result(listType, "add_begin", operationCount, testAddBegin(list, operationCount)));
        results.add(new Result(listType, "add_middle", operationCount, testAddMiddle(list, operationCount)));
        results.add(new Result(listType, "get_random", operationCount, testGetRandom(list, operationCount)));
        results.add(new Result(listType, "get_sequential", operationCount, testGetSequential(list, operationCount)));
        results.add(new Result(listType, "remove_end", operationCount, testRemoveEnd(list, operationCount)));
        results.add(new Result(listType, "remove_begin", operationCount, testRemoveBegin(list, operationCount)));
        results.add(new Result(listType, "remove_middle", operationCount, testRemoveMiddle(list, operationCount)));
        
        // Поиск и проверки
        results.add(new Result(listType, "contains", operationCount, testContains(list, operationCount)));
        results.add(new Result(listType, "indexOf", operationCount, testIndexOf(list, operationCount)));
        
        // Итераторы
        results.add(new Result(listType, "iterator", operationCount, testIterator(list, operationCount)));
        results.add(new Result(listType, "listIterator", operationCount, testListIterator(list, operationCount)));
        
        // Пакетные операции
        results.add(new Result(listType, "addAll", operationCount, testAddAll(list, operationCount)));
        results.add(new Result(listType, "removeAll", operationCount, testRemoveAll(list, operationCount)));
        results.add(new Result(listType, "retainAll", operationCount, testRetainAll(list, operationCount)));
        
        // Дополнительные операции
        results.add(new Result(listType, "set", operationCount, testSet(list, operationCount)));
        results.add(new Result(listType, "clear", operationCount, testClear(list, operationCount)));
        results.add(new Result(listType, "toArray", operationCount, testToArray(list, operationCount)));
        results.add(new Result(listType, "subList", operationCount, testSubList(list, operationCount)));
        
        return results;
    }
    
    private long testAddEnd(List<Integer> list, int count) {
        list.clear();
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.add(i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testAddBegin(List<Integer> list, int count) {
        list.clear();
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.add(0, i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testAddMiddle(List<Integer> list, int count) {
        list.clear();
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.add(list.size() / 2, i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testGetRandom(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.get((int) (Math.random() * list.size()));
        }
        return System.nanoTime() - startTime;
    }
    
    private long testGetSequential(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.get(i % list.size());
        }
        return System.nanoTime() - startTime;
    }
    
    private long testRemoveEnd(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            if (list.isEmpty()) break;
            list.remove(list.size() - 1);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testRemoveBegin(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            if (list.isEmpty()) break;
            list.remove(0);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testRemoveMiddle(List<Integer> list, int count) {
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            if (list.isEmpty()) break;
            list.remove(list.size() / 2);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testContains(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.contains(i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testIndexOf(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.indexOf(i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testIterator(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count / 100; i++) { // Меньше итераций т.к. проходит по всем элементам
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        return System.nanoTime() - startTime;
    }
    
    private long testListIterator(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count / 100; i++) {
            ListIterator<Integer> it = list.listIterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        return System.nanoTime() - startTime;
    }
    
    private long testAddAll(List<Integer> list, int count) {
        List<Integer> tempList = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            tempList.add(i);
        }
        
        long startTime = System.nanoTime();
        for (int i = 0; i < 10; i++) { // Меньше итераций т.к. операция тяжелая
            list.clear();
            list.addAll(tempList);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testRemoveAll(List<Integer> list, int count) {
        List<Integer> tempList = new ArrayList<>();
        for (int i = 0; i < count / 2; i++) {
            tempList.add(i);
        }
        
        long startTime = System.nanoTime();
        for (int i = 0; i < 10; i++) {
            prepareList(list, count);
            list.removeAll(tempList);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testRetainAll(List<Integer> list, int count) {
        List<Integer> tempList = new ArrayList<>();
        for (int i = count / 2; i < count; i++) {
            tempList.add(i);
        }
        
        long startTime = System.nanoTime();
        for (int i = 0; i < 10; i++) {
            prepareList(list, count);
            list.retainAll(tempList);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testSet(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count; i++) {
            list.set(i % list.size(), i);
        }
        return System.nanoTime() - startTime;
    }
    
    private long testClear(List<Integer> list, int count) {
        long totalTime = 0;
        for (int i = 0; i < 10; i++) {
            prepareList(list, count);
            long startTime = System.nanoTime();
            list.clear();
            totalTime += (System.nanoTime() - startTime);
        }
        return totalTime / 10;
    }
    
    private long testToArray(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count / 10; i++) {
            list.toArray();
        }
        return System.nanoTime() - startTime;
    }
    
    private long testSubList(List<Integer> list, int count) {
        prepareList(list, count);
        long startTime = System.nanoTime();
        for (int i = 0; i < count / 10; i++) {
            list.subList(count / 4, 3 * count / 4);
        }
        return System.nanoTime() - startTime;
    }
    
    private void prepareList(List<Integer> list, int count) {
        list.clear();
        for (int i = 0; i < count; i++) {
            list.add(i);
        }
    }
    
    public void printResults(List<Result> results) {
        System.out.println("╔═════════════╦══════════════════╦══════════════╦════════════════╗");
        System.out.println("║ List Type   ║ Method           ║ Operations   ║ Time (ns)      ║");
        System.out.println("╠═════════════╬══════════════════╬══════════════╬════════════════╣");
        
        for (Result result : results) {
            System.out.printf("║ %-11s ║ %-16s ║ %-12d ║ %-14d ║%n",
                    result.listType,
                    result.method,
                    result.count,
                    result.timeNs);
        }
        
        System.out.println("╚═════════════╩══════════════════╩══════════════╩════════════════╝");
    }
    
    public void printComparison(List<Result> results) {
        System.out.println("\n╔══════════════════╦════════════════╦════════════════╦══════════╗");
        System.out.println("║ Method           ║ ArrayList (ns) ║ LinkedList (ns)║ Ratio    ║");
        System.out.println("╠══════════════════╬════════════════╬════════════════╬══════════╣");
        
        int methodsCount = results.size() / 2;
        for (int i = 0; i < methodsCount; i++) {
            Result arrayList = results.get(i);
            Result linkedList = results.get(i + methodsCount);
            
            double ratio = (double) linkedList.timeNs / arrayList.timeNs;
            String ratioStr = String.format("%.2fx", ratio);
            
            
            System.out.printf("║ %-16s ║ %-14d ║ %-14d ║ %-8s ║%n",
                    arrayList.method,
                    arrayList.timeNs,
                    linkedList.timeNs,
                    ratioStr);
        }
        
        System.out.println("╚══════════════════╩════════════════╩════════════════╩══════════╝");
    }
}