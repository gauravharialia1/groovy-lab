/*
Lesson 3 — Groovy Operators
Operators ka use variables par operations perform karne ke liye hota hai.

Groovy mein mainly 3 categories samjhenge:
1. Arithmetic Operators
2. Comparison Operators
3. Logical Operators

1. Arithmetic Operators
Mathematical calculations ke liye use hote hain.
Operator	                Meaning	                    Example
+	                        Addition	                 10 + 5 = 15
-	                        Subtraction	                 10 - 5 = 5
*	                        Multiplication	             10 * 5 = 50
/	                        Division	                 10 / 5 = 2
%	                        Modulus(remainder)	         10 % 3 = 1
**	                        Power	                     2 ** 3 = 8

2. Comparison Operators
Do values compare karne ke liye use hote hain.
Operator	                Meaning
==	                        Equal to
!=	                        Not equal to
>	                        Greater than
<	                        Less than
>=	                        Greater than or equal
<=	                        Less than or equal
Comparison ka result always Boolean hota hai: true ya false.

3. Logical Operators
Multiple conditions combine karne ke liye:
Operator	                Meaning
&&	                        AND — dono conditions true
\|\|	                    OR — koi ek condition true
!	                        NOT — result reverse


*/


/*
==================================================
             GROOVY OPERATORS
==================================================

1. Arithmetic Operators
2. Comparison Operators
3. Logical Operators

*/

// ================================================
// 1. ARITHMETIC OPERATORS
// ================================================

def a = 10
def b = 5

println "Addition: " + (a + b)
println "Subtraction: " + (a - b)
println "Multiplication: " + (a * b)
println "Division: " + (a / b)
println "Modulus: " + (a % 3)
println "Power: " + (2 ** 3)


// ================================================
// 2. COMPARISON OPERATORS
// ================================================

def replicaCount = 3

println "Equal: " + (replicaCount == 3)
println "Not Equal: " + (replicaCount != 2)
println "Greater Than: " + (replicaCount > 2)
println "Less Than: " + (replicaCount < 5)
println "Greater or Equal: " + (replicaCount >= 3)
println "Less or Equal: " + (replicaCount <= 2)


// ================================================
// 3. LOGICAL OPERATORS
// ================================================

def deploymentEnabled = true
def environmentReady = true

println "AND: " + (deploymentEnabled && environmentReady)
println "OR: " + (deploymentEnabled || environmentReady)
println "NOT: " + (!deploymentEnabled)


