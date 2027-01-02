/*
==================================================
Lesson 16: Exception Handling
Topic: try, catch, finally, throw
==================================================

WHAT IS EXCEPTION HANDLING?

Exception handling is used to handle unexpected
runtime errors without unnecessarily terminating
the entire program.

MAIN KEYWORDS:

1. try     - Code that may cause an exception.
2. catch   - Handles the exception.
3. finally - Cleanup code.
4. throw   - Manually generates an exception.

==================================================
PART 1: BASIC TRY-CATCH
==================================================
*/
println "===== BASIC TRY-CATCH ====="

try {
    int a = 10
    int b = 0
    int result = a / b
    println "Result: ${result}"
} catch (Exception e) {
    println "Error Occured: ${e.message}"
}

println "Program Continue"


/*
==================================================
PART 2: TRY-CATCH-FINALLY
==================================================
*/

println "\n===== TRY-CATCH-FINALLY ====="

try {
    println "Connecting to database..."
    int result = 10 / 0
} catch (Exception e) {
    println "Database error: ${e.message}"
} finally {
    println "Closing the database connection..."
}


/*
==================================================
PART 3: MULTIPLE CATCH BLOCKS
==================================================
*/

println "\n===== MULTIPLE CATCH ====="

try {
    int x = 10
    int y = 0
    int result = x / y
} catch (ArithmeticException e) {
    println "Arithmetic error: ${e.message}"
} catch (Exception e) {
    println "General error: ${e.message}"
}


/*
==================================================
PART 4: THROW KEYWORD
==================================================
*/

println "\n===== THROW EXCEPTION ====="

try {
    int replicaCount = -5

    if ( replicaCount <=0) {

        throw new IllegalArgumentException(
            "Replica count must be greater than zero"
        )
    }
    println "Deployment started"
}

catch (IllegalArgumentException e) {
    println "Deployment error: ${e.message}"
}



/*
==================================================
Custom Exception Example
Name: Gaurav
==================================================
*/


// STEP 1: Create custom exception class

class GauravException extends Exception {

    // Constructor
    GauravException(String message) {

        // Pass message to parent Exception constructor
        super(message)

    }
}


// STEP 2: Main program

try {

    String name = "Gaurav"

    // Validate name
    if (name != "Gaurav") {

        // Throw our custom exception
        throw new GauravException(
            "Name is not Gaurav!"
        )

    }

    println "Welcome ${name}!"

} catch (GauravException e) {

    // Handle custom exception
    println "Custom Error: ${e.message}"

} finally {

    println "Name validation completed."

}


