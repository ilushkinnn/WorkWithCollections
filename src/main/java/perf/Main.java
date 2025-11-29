package perf;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        ListPerfTest perfTest = new ListPerfTest();
        
        System.out.println("=== EXTENDED Performance Comparison: ArrayList vs LinkedList ===");
        System.out.println("Testing with 1000 operations per method\n");
        
        List<ListPerfTest.Result> results = perfTest.runAllTests(1000);
        
        // Выводим полные результаты
        perfTest.printResults(results);
        
        // Выводим сравнение
        perfTest.printComparison(results);
        
        // Анализ победителей по категориям
        printWinnersAnalysis(results);
    }
    
    private static void printWinnersAnalysis(List<ListPerfTest.Result> results) {
        System.out.println("\n=== WINNERS BY CATEGORY ===");
        
        int methodsCount = results.size() / 2;
        System.out.println("\n ADD Operations:");
        printCategoryWinners(results, 0, 3, methodsCount);
        
        System.out.println("\n GET Operations:");
        printCategoryWinners(results, 3, 2, methodsCount);
        
        System.out.println("\n REMOVE Operations:");
        printCategoryWinners(results, 5, 3, methodsCount);
        
        System.out.println("\n SEARCH Operations:");
        printCategoryWinners(results, 8, 2, methodsCount);
        
        System.out.println("\n ITERATOR Operations:");
        printCategoryWinners(results, 10, 2, methodsCount);
        
        System.out.println("\n BULK Operations:");
        printCategoryWinners(results, 12, 3, methodsCount);
        
        System.out.println("\n OTHER Operations:");
        printCategoryWinners(results, 15, 4, methodsCount);
    }
    
    private static void printCategoryWinners(List<ListPerfTest.Result> results,
                                           int start, int count, int methodsCount) {
        for (int i = start; i < start + count; i++) {
            // Проверяем, чтобы не выйти за границы списка
            if (i >= results.size() || (i + methodsCount) >= results.size()) {
                break;
            }
            
            ListPerfTest.Result arrayList = results.get(i);
            ListPerfTest.Result linkedList = results.get(i + methodsCount);
            
            String winner = arrayList.timeNs < linkedList.timeNs ? "ArrayList" : "LinkedList";
            double ratio = (double) Math.max(arrayList.timeNs, linkedList.timeNs) 
                         / Math.min(arrayList.timeNs, linkedList.timeNs);
            
            System.out.printf("  %-16s: %-11s (%.1fx faster)%n", 
                    arrayList.method, winner, ratio);
        }
    }
}