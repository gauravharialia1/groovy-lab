/*
1. if statement
Condition true hone par code execute hota hai.
*/

def deploymentEnabled = true

if(deploymentEnabled) {
    println "Deployment is enabled"
}

println ("********************************************************")
/*
2. if-else statement
Agar condition true hai toh if, otherwise else execute hoga.
*/

def deploymentEnabled1 = false

if (deploymentEnabled1) {
    println "Starting Deployment"
}

else {
    println "Deployment skipped"
}

println ("********************************************************")

/*
3. if-else if-else
Multiple conditions check karne ke liye.
*/

def env = "production"

if (env == "development") {
    println "Deploying to Development"
} else if (env == "testing") {
    println "Deploying to Testing"
} else if (env == "production") {
    println "Deploying to Production"
} else {
    println "Invalid Environment"
}

println ("********************************************************")

/*
4. Nested if
Ek condition ke andar doosri condition check karna.

*/

def deploymentEnabled2 = true
def envReady = true

if (deploymentEnabled2) {

    if (envReady) {
        println "Deployment Started"
    } else {
        println "Environment is not ready"
    }
} else {
    println "Deployment is disables"
}

println ("********************************************************")
/*
switch statement
Jab ek variable ki multiple possible values check karni ho.
*/

def environment = "production1"

switch (environment) {

    case "development":
        println "Development Environment"
        break

    case "testing":
        println "Testing Environment"
        break

    case "production":
        println "Production Environment"
        break

    default:
        println "Unknown Environment"
}

println ("********************************************************")


