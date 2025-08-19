  public class NumberCruncher {
	/**
	*
	* This method returns true if
	*
	*
	*/
	public static boolean isCoprime(int input1, int input2) {
		// a and b are the two required inputs
		int a = input1;
        int b = input2;

        // Using Euclidean algorithm to find GCD
        while (b != 0) { // using while until b equals 0
        	// using temp variable
            int temp = b;
            // replacing b with a % b
            b = a % b;
            // updating a to previous value of b
            a = temp;
        }
        // If GCD is 1, then they are coprime
        return a == 1;
	     
	}
	

	/**
	*
	* This method returns true if
	*
	*
	*/
	public static boolean isFibonacciPrime(long input) {
		// First, checking if the number is prime. If it's not prime, then return false right away.
        if (input < 2) {
            return false; // Numbers less than 2 are not prime
        }
        // Checking if the number is prime
        if (input == 2 || input == 3) {
            return true; // 2 and 3 are prime numbers
        }
        // If divisible by 2 or 3, it's not prime
        if (input % 2 == 0 || input % 3 == 0) {
            return false; 
        }
        // Checking for factors from 5 up to the square root of the number
        for (long i = 5; i * i <= input; i += 6) {
            if (input % i == 0 || input % (i + 2) == 0) {
                return false; // If any factor is found, it's not prime
            }
        }
        // checking if the number is part of the Fibonacci sequence.
        if (input == 1) {
            return true; // 1 is part of Fibonacci sequence
        }
        long a = 1;  // First Fibonacci number
        long b = 1;  // Second Fibonacci number
        // Continuing generating Fibonacci numbers until we reach or exceed the input number
        while (b < input) {
            long temp = b;  // using temp to hold current Fibonacci number
            b = a + b;      // Calculating the next Fibonacci number
            a = temp;       // Updating the first Fibonacci number to the old second Fibonacci number
        }
        // If the input number is in the Fibonacci sequence,return true
        return b == input;
    }
	/**
	 *
	 * This method returns the number of steps it takes to get to 1
	 * following the collatz game rules starting at the input
	 */
	public static int countCollatzSteps(int input){
		int counter = 0; // Initializing a counter to keep track of the number of steps.
		// Loop continues until the number becomes 1.
		while (input != 1) {
			if (input % 2 == 0) { // Checking if the number is even.
				input = input / 2; // If even, divide the number by 2.
			} 
			else { // If the number is odd.
				input = (input * 3 )+ 1; // If odd, multiply by 3 and add 1.
			}
			++counter; // Incrementing the counter 
		}
		// Returning the total number of steps once the loop ends.
		return counter;
    }

	/**
	 *
	 * This method marks off all the spots in the input array
	 * corresponding to composite numbers, leaving only the
	 * prime numbers as true.
	 */
	/*goes from first index to last index and checks whether its a prime number and updates value of array
	 * index 0 and 1 are base case such that these are not a prime number so it will start checking from 2
	 */
	
	public static void sieveOfEratosthenes(boolean[] array){
		array[0]= false;
		array[1]=false;
		for (int i = 2; i< array.length; i++){
			for (int j = 2; j <= i/2; j++) {
				if (i % j == 0) {
					array[i] =false;

				} else {
					array[i] = true;
				}

			}
		}
	}

	/**
	 * Modifies a two-dimensional array in-place. Every occurrence of item
	 * is replaced by replacement.
	 */
	public static void replaceItem(int[][] array, int item, int[] replacement) {
		for (int a = 0; a < array.length; a++) {
			for (int b = 0; b < array[a].length; b++) {
				if (array[a][b] == item) {
					int[] newRow = new int[array[a].length + replacement.length - 1];
					
					for (int c = 0; c < b; c++) {
						newRow[c] = array[a][c];
					}
					
					for (int c = 0; c < replacement.length; c++) {
						newRow[b + c] = replacement[c];
					}
					
					for (int c = b + 1; c < array[a].length; c++) {
						newRow[replacement.length + c - 1] = array[a][c];
					}
					
					array[a] = newRow;
					b += replacement.length - 1;
				}
			}
		}
	}


	/**
	 *
	 * Main method. Is not tested by the tester, create your own tests here!
	 */
	
	public static void main(String[] args) {
    
		System.out.println("isCoprime(3, 5): " + isCoprime(3, 5));   
		System.out.println("isCoprime(2, 4): " + isCoprime(2, 4));   
		System.out.println("isCoprime(7, 15): " + isCoprime(7, 15)); 
		System.out.println("isCoprime(17, 257): " + isCoprime(17, 257)); 
		System.out.println("isCoprime(30, 11): " + isCoprime(30, 11)); 
	
		
		System.out.println("isFibonacciPrime(2): " + isFibonacciPrime(2));   
		System.out.println("isFibonacciPrime(3): " + isFibonacciPrime(3));   
		System.out.println("isFibonacciPrime(5): " + isFibonacciPrime(5));   
		System.out.println("isFibonacciPrime(7): " + isFibonacciPrime(7));   
		System.out.println("isFibonacciPrime(8): " + isFibonacciPrime(8));   
		System.out.println("isFibonacciPrime(13): " + isFibonacciPrime(13)); 
	
		
		System.out.println("countCollatzSteps(9): " + countCollatzSteps(9));   
		System.out.println("countCollatzSteps(97): " + countCollatzSteps(97)); 
		System.out.println("countCollatzSteps(27): " + countCollatzSteps(27)); 
		System.out.println("countCollatzSteps(1): " + countCollatzSteps(1));   
		System.out.println("countCollatzSteps(7): " + countCollatzSteps(7)); 
	}

}
