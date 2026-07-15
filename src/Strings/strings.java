package Strings;

public class strings {
    public static void main(String []args){

                // ----------------------------------------------------
                // 1. STRING PRACTICE (Immutable)
                // ----------------------------------------------------
                System.out.println("--- String Operations ---");
                String str = "Hello";

                // Attempting modification creates a new object in memory
                String modifiedStr = str.concat(" World");

                System.out.println("Original String (Unchanged): " + str);
                System.out.println("New String after concat(): " + modifiedStr);
                System.out.println("String Length: " + str.length());
                System.out.println("Character at index 1: " + str.charAt(1));
                System.out.println();

                // ----------------------------------------------------
                // 2. STRINGBUILDER PRACTICE (Mutable, Non-Thread-Safe)
                // ----------------------------------------------------
                System.out.println("--- StringBuilder Operations ---");
                // Best for single-threaded loops or frequent modifications
                StringBuilder sb = new StringBuilder("Java");

                sb.append(" Programming"); // Modifies the object directly
                System.out.println("After append(): " + sb);

                sb.insert(4, " SE"); // Inserts text at the specified index
                System.out.println("After insert(): " + sb);

                sb.replace(0, 4, "Kotlin"); // Replaces characters in a range
                System.out.println("After replace(): " + sb);

                sb.delete(0, 7); // Deletes characters in a range
                System.out.println("After delete(): " + sb);

                sb.reverse(); // Reverses the entire character sequence
                System.out.println("After reverse(): " + sb);
                System.out.println();

                // ----------------------------------------------------
                // 3. STRINGBUFFER PRACTICE (Mutable, Thread-Safe)
                // ----------------------------------------------------
                System.out.println("--- StringBuffer Operations ---");
                // Best for multi-threaded applications; uses identical syntax to StringBuilder
                StringBuffer sbf = new StringBuffer("Thread");

                sbf.append(" Safe");
                System.out.println("After append(): " + sbf);

                sbf.reverse();
                System.out.println("After reverse(): " + sbf);

                // Checking default memory capacity allocations
                System.out.println("Current Buffer Capacity: " + sbf.capacity());
            }
        }
