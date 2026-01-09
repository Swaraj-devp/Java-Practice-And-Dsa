package com.nt.starPrinting;



	public class Swaraj {
	    public static void main(String[] args) {
	        String[] S = {
	            "***** ", // S
	            "*     ",
	            "***** ",
	            "    * ",
	            "***** "
	        };

	        String[] W = {
	            "*     *     * ", // W
	            "*     *     * ",
	            "*     *     * ",
	            "*     *     * ",
	            "  *   *   *   "
	        };

	        String[] A = {
	            "  ***  ", // A
	            " *   * ",
	            " ***** ",
	            "*     *",
	            "*     *"
	        };

	        String[] R = {
	            "*****  ", // R
	            "*    * ",
	            "*****  ",
	            "*   *  ",
	            "*    * "
	        };

	        String[] A2 = A; // A is repeated
	        String[] J = {
	            "    ***", // J
	            "      *",
	            "      *",
	            "*     *",
	            " ***** "
	        };

	        // Printing each letter of the word "Swaraj" line by line
	        for (int i = 0; i < S.length; i++) {
	            System.out.println(S[i] + "  " + W[i] + "  " + A[i] + "  " + R[i] + "  " + A2[i] + "  " + J[i]);
	        }
	    }
	}


