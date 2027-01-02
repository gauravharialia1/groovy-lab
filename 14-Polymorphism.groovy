import Deployment
import Server
import WebServer
/*
==================================================
Lesson 14: Polymorphism
Topic: Method Overriding and Method Overloading
==================================================

Polymorphism ka meaning hota hai One thing, many forms.

Simple words mein: 
Ek hi method name different situations mein different behaviour perform kar sakta hai.
*/


// ================================================
// PART 1: METHOD OVERRIDING
// ================================================

// Parent class

class Server {

    def startServer() {
        println "Starting generic server..."
    }
}

// Child class: Web Server

class WebServer extends Server {

    @Override
    def startServer() {
        println "Starting Web Server..."
    }
}

// Child class: Database Server
class DatabaseServer extends Server {

    @Override
    def startServer() {
        println "Starting Database Server..."
    }
}

// Child class: Application Server
class ApplicationServer extends Server {

    @Override
    def startServer() {
        println "Starting Application Server..."
    }
}

// Create objects
def web = new WebServer()
def database = new DatabaseServer()
def application = new ApplicationServer()

println "===== Method Overriding ====="

web.startServer()
database.startServer()
application.startServer()


// ================================================
// PART 2: METHOD OVERLOADING
// ================================================


class Deployment {

    def deploy(String appName) {
        println "Deploying ${appName}"
    }

    def deploy(String appName, String environment) {
        println "Deploying ${appName} in ${environment}"
    }

    def deploy(String appName, String environment, int replicas) {
        println "Deploying ${appName} in ${environment} with ${replicas} replicas"
    }
}


def deployment = new Deployment()

println "\n===== Method Overloading ====="

deployment.deploy("CRM")

deployment.deploy("CRM", "QA")

deployment.deploy("CRM", "PROD", 3)


// ================================================
// PART 3: RUNTIME POLYMORPHISM
// ================================================


println "\n===== Runtime Polymorphism ====="

// Parent class reference holding child objects
List<Server> servers = [
    new WebServer(),
    new DatabaseServer(),
    new ApplicationServer()
]

// Same method call for different objects
servers.each { server ->
    server.startServer()
}