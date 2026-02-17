/**
 *  Java program to demonstrate logical NOT operator.
 */
package com.mylogicaloperators;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating boolean variable.
        boolean flag = true;

        if (!flag) {

            // Never enter this block, because !true is false.

        }

        // Creating boolean variable.
        boolean flag1 = false;

        if (!flag1) {

            System.out.println("In if statement."); // Output: In if statement.

        }
    }
}