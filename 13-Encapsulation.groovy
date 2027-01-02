import Deployment
import Employee
/*
==================================================
                 GROOVY ENCAPSULATION
==================================================

Topics Covered:

1. Encapsulation
2. Private Properties
3. Public Methods
4. Getter Methods
5. Setter Methods
6. Data Validation
7. this Keyword
8. Property Access Syntax

*/


/*
==================================================
1. WHAT IS ENCAPSULATION?
==================================================

Encapsulation is an OOP concept where data and
methods are grouped together inside a class.

It also allows us to control access to class data.

Simple Example:

Employee salary should not be directly modified
with invalid values.

We can use private variables and public setter
methods to validate data before updating it.

*/



/*
==================================================
                 GROOVY ENCAPSULATION
==================================================

Topics Covered:

1. Encapsulation
2. Private Properties
3. Public Methods
4. Getter Methods
5. Setter Methods
6. Data Validation
7. this Keyword
8. Property Access Syntax

*/


/*
==================================================
1. WHAT IS ENCAPSULATION?
==================================================

Encapsulation is an OOP concept where data and
methods are grouped together inside a class.

It also allows us to control access to class data.

Simple Example:

Employee salary should not be directly modified
with invalid values.

We can use private variables and public setter
methods to validate data before updating it.

*/


// ================================================
// 2. EMPLOYEE CLASS
// ================================================

class Employee {

    // Private Properties
    private String employeeName
    private String employeeId
    private double salary


    // ============================================
    // 3. SETTER METHODS
    // ============================================

    // Set Employee Name
    def setEmployeeName(String name) {
        this.employeeName = name
    }


    // Set Employee ID
    def setEmployeeId(String id) {
        this.employeeId = id
    }


    // Set Employee Salary with Validation
    def setSalary(double salary) {

        if (salary > 0) {

            this.salary = salary

            println "Salary updated successfully"

        } else {

            println "Invalid Salary"

        }
    }


    // ============================================
    // 4. GETTER METHODS
    // ============================================

    // Get Employee Name
    def getEmployeeName() {
        return employeeName
    }


    // Get Employee ID
    def getEmployeeId() {
        return employeeId
    }


    // Get Employee Salary
    def getSalary() {
        return salary
    }


    // ============================================
    // 5. SHOW EMPLOYEE DETAILS
    // ============================================

    def showDetails() {

        println "Employee Name: ${employeeName}"
        println "Employee ID: ${employeeId}"
        println "Salary: ${salary}"

    }

}


// ================================================
// 6. CREATE EMPLOYEE OBJECT
// ================================================

def emp = new Employee()


// ================================================
// 7. SET EMPLOYEE DETAILS
// ================================================

emp.setEmployeeName("Gaurav")
emp.setEmployeeId("101")
emp.setSalary(50000)


// ================================================
// 8. DISPLAY EMPLOYEE DETAILS
// ================================================

println "------------------------------"

emp.showDetails()


// ================================================
// 9. GETTER METHOD EXAMPLE
// ================================================

println "------------------------------"

println "Employee Name: ${emp.getEmployeeName()}"
println "Employee ID: ${emp.getEmployeeId()}"
println "Employee Salary: ${emp.getSalary()}"



// ================================================
// 10. INVALID SALARY TEST
// ================================================

println "------------------------------"

emp.setSalary(-10000)


// ================================================
// 11. PROPERTY ACCESS SYNTAX
// ================================================

println "------------------------------"

println "Employee Name: ${emp.employeeName}"


println "=========================================="
println "               EXAMPLE-2                  "
println "=========================================="


class Deployment {

    // Private fields: internal data
    private String applicationName = "CRM"
    private String environment = "DEV"
    private int replicaCount = 3


    // Setter: Application Name
    def setApplicationName(String name) {

        if (name != null && !name.trim().isEmpty()) {
            this.applicationName = name.trim()
        } else {
            println "Invalid application name"
        }
    }


    // Setter: Environment
    def setEnvironment(String env) {

        if (env in ["DEV", "LAB", "PROD"]) {
            this.environment = env
        } else {
            println "Invalid environment"
        }
    }


    // Setter: Replica Count
    def setReplicaCount(int count) {

        if (count > 0) {
            this.replicaCount = count
        } else {
            println "Invalid replica count"
        }
    }


    // Getters: Read internal data
    def getApplicationName() {
        return applicationName
    }

    def getEnvironment() {
        return environment
    }

    def getReplicaCount() {
        return replicaCount
    }


    // Display configuration
    def showConfiguration() {

        println "\nDeployment Configuration"
        println "-----------------------"
        println "Application : ${applicationName}"
        println "Environment : ${environment}"
        println "Replicas    : ${replicaCount}"
    }
}


// Create object

def app = new Deployment()

// Update configuration through setters
app.setApplicationName("NGRC")
app.setEnvironment("LAB")
app.setReplicaCount(2)

// Read configuration
app.showConfiguration()


// Try invalid values
app.setEnvironment("INVALID")
app.setReplicaCount(-5)
app.showConfiguration()