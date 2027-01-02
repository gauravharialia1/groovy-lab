import DevOpsEngineer
import Developer
/*
==================================================
              GROOVY INHERITANCE
==================================================

1. Parent Class
2. Child Class
3. Inherited Properties and Methods
4. Child Class Own Methods
5. Method Overriding

*/


/*
Inheritance kya hota hai?
Inheritance OOPs ka ek concept hai jisme ek class doosri class ki properties 
aur methods reuse kar sakti hai.

Simple words mein:

Ek Parent Class common properties aur methods define karti hai, 
aur Child Class unhe inherit karke use kar sakti hai.

*/



// ================================================
// 1. PARENT CLASS
// ================================================

class Server {
    String serverName
    String ipAddress
    String environment

    def startServer() {
        println "Starting ${serverName}"
    }
}

// ================================================
// 2. CHILD CLASS
// ================================================

class WebServer extends Server {
    def configureWebServer() {
        println "Configuring Web Server: ${serverName}"
    } 
}

class DatabaseServer extends Server {
    def configureDatabase() {
        println "Configuring Database Server: ${serverName}"
    }
}

// ================================================
// 3. CREATE OBJECTS
// ================================================

def web = new WebServer()
web.serverName = "web-server"
web.ipAddress = "10.10.1.10"
web.environment = "DEV"

web.startServer()
web.configureWebServer()


println "----------------"

def db = new DatabaseServer()

db.serverName = "db-server"
db.ipAddress = "10.10.1.20"
db.environment = "PROD"


db.startServer()
db.configureDatabase()


// ================================================
// 4. METHOD OVERRIDING
// ================================================

class ApplicationServer extends Server {

    def startServer() {
        println "Starting Application Server: ${serverName}"
    }
}


def app = new ApplicationServer()
app.serverName = "app-server"

app.startServer()


// ================================================
// 5. super keyword : Isse child class parent class ke method ya constructor ko access kar sakti hai.
// ================================================


// OOP mein do important keywords hain:
//Keyword	        Meaning
//this	            Current class ke current object ko refer karta hai
//super	            Parent class ke inherited members ko refer karta hai

println "-------------------------------------------------"

println "super and this example"

class EmployeeDetails {

    def showDetails() {
        println "Employee details"
    }
}

class DeveloperDetails extends EmployeeDetails {

    def showDetails() {
        println "Developer details"
    }

    def display() {
        this.showDetails()
        super.showDetails()
    }
}

def devnew = new DeveloperDetails()

devnew.display()


println "-------------------------------------------------"

class Employee1 {
    def showDetails() {
        println "Employee details"
    }
}

class Developer1 extends Employee1 {
    def showDetails() {
        super.showDetails()
        println "Developer details"
    }
}

def dev1 = new Developer1()
dev1.showDetails()


// ================================================
// Practice Task
// ================================================
/*

Ab tumhare liye practical task.

Ek Parent Class banao:

Employee

Properties:
- employeeName
- employeeId
Method:

- showDetails()

Ab do Child Classes banao:
1. Developer
2. DevOpsEngineer
Requirements:
- Dono classes Employee ko extend karengi.
- Developer mein writeCode() method hoga.
- DevOpsEngineer mein deployApplication() method hoga.
- Dono objects Parent Class ki showDetails() method bhi use karenge.
Expected Output:
Employee Name: Gaurav
Employee ID: 101
Writing application code...

----------------

Employee Name: Rahul
Employee ID: 102
Deploying application...

*/


class Employee {
   String employeeName
   String employeeId

def showDetails() {
    println "Employee Name: ${employeeName}"
    println "Employee ID: ${employeeId}"
    }
}

class Developer extends Employee {
    def writeCode() {
        println "Writing application code..."
    }
}

class DevOpsEngineer extends Employee {
    def deployApplication() {
        println "Deploying application..."
    }
}

def dev = new Developer()
def ops = new DevOpsEngineer()

dev.employeeName = "Gaurav"
dev.employeeId = "101"
dev.showDetails()
dev.writeCode()

println "----------------"
ops.employeeName = "Rahul"
ops.employeeId = "102"
ops.showDetails()
ops.deployApplication()