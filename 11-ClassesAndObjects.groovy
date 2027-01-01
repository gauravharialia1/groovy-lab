/*
==================================================
          GROOVY CLASSES AND OBJECTS
==================================================

1. Class
2. Object
3. Multiple Objects
4. Methods inside Class

*/

// ================================================
// 1. CLASS
// ================================================


class Application {
    String appName
    String version
    String env
}


// ================================================
// 2. OBJECT
// ================================================

def app1 = new Application()
app1.appName = "Orders"
app1.version = "1.0"
app1.env = "DEV"

println "${app1.appName}"


// ================================================
// 3. MULTIPLE OBJECTS
// ================================================
def app2 = new Application()
app2.appName = "Inventory"
app2.version = "2.0"
app2.env = "QA"

println "${app2.appName}"

// ================================================
// 4. METHOD INSIDE CLASS
// ================================================

class Deployment {
    String appName
    String version

    def deploy () {
        println "Deploying ${appName} version ${version}"

    }
}

def deployment = new Deployment()
deployment.appName = "order"
deployment.version = "2.0"

deployment.deploy()



// Example – Without Constructor
class Application3 {

    String appName
    String version

}

def app3 = new Application3()

// object create karne ke baad  properties separately assign karni padi.
// Agar har application ke liye multiple properties hain, toh ye approach lengthy ho sakti hai.
// Is problem ko solve karne ke liye Constructor use hota hai.

app3.appName = "orders"
app3.version = "1.0"


// ================================================
// 5. Constructor
// ================================================

// WHAT IS Constructor ? 
//Constructor ek special method-like mechanism hota hai 
// jo object create hote waqt automatically execute hota hai.
// Iska main purpose object ko initial values provide karna hai.


// Example – With Constructor

class Application4 {

    String appName
    String version
    Application4(String name , String ver) {
        appName = name
        version = ver
    }
}

def app4 = new Application4("orders", "1.0")
println app4.appName
println app4.version


// ================================================
// 6. Multiple Objects with Constructor
// ================================================


class mainApp {
    String appName
    String version
    String environment

    mainApp (String name, String ver, String env) {
        appName = name
        version = ver
        environment = env       
    }
    def showDetails() {

        println "Application: ${appName}"
        println "Version: ${version}"
        println "Environment: ${environment}"

    }
}

def orders = new mainApp("Orders", "1.0", "DEV")

def inventory = new mainApp("Inventory", "2.0", "QA")

orders.showDetails()

println "----------------"

inventory.showDetails()
println ""


/*
9. Practice Task
Ek class banao:

Server

Requirements:
1. Properties:
   - serverName
   - ipAddress
   - environment
2. Constructor se teeno properties initialize karo.
3. Ek method banao: showServerDetails()
4. Do objects create karo:
   - Server 1: web-server, 10.10.1.10, DEV
   - Server 2: db-server, 10.10.1.20, PROD
Expected Output:
Server Name: web-server
IP Address: 10.10.1.10
Environment: DEV

Server Name: db-server
IP Address: 10.10.1.20
Environment: PROD

*/


class Server {
    String serverName
    String ipAddress
    String environment

    Server(String name, String ipaddr, String env) {
        serverName = name
        ipAddress = ipaddr
        environment = env
    }

    def showServerDetails() {
        println "Server Name: ${serverName}"
        println "IP Address: ${ipAddress}"
        println "Environment: ${environment}"
    }
}

def server1 = new Server("web-server", "10.10.1.10", "DEV")

def server2 = new Server("db-server", "10.10.1.20", "PROD")


server1.showServerDetails()
println ""
server2.showServerDetails()