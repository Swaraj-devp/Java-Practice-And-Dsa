//package com.nt.BackTracking;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//import java.util.List;
//
//import org.junit.jupiter.api.Test;
//
//class BackTracking02QueensTest {
//
//    @Test
//    void testSolveQueens() {
//        BackTracking02Queens queensSolver = new BackTracking02Queens();
//        
//        // Test case 1: N=4 (4-Queens)
//        List<List<String>> result = queensSolver.solveQueens(4);
//        
//        // Check if the correct number of solutions is returned for N=4
//        assertEquals(2, result.size(), "There should be 2 solutions for N=4");
//        
//        // Test case 2: N=1 (1-Queen)
//        result = queensSolver.solveQueens(1);
//        
//        // Check if there is 1 solution for N=1
//        assertEquals(1, result.size(), "There should be 1 solution for N=1");
//        
//        // Optional: Print the solutions to verify manually
//        System.out.println("4-Queens Solutions: ");
//        for (List<String> board : result) {
//            for (String row : board) {
//                System.out.println(row);
//            }
//            System.out.println();
//        }
//    }
//}
