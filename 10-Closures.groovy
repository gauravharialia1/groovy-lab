/*
1. Closure kya hota hai?
Closure Groovy mein ek block of code hota hai jise variable mein store kar sakte hain, 
kisi function ko pass kar sakte hain aur baad mein execute kar sakte hain.

Simple words mein:

Normal function ko hum define aur call karte hain, 
jabki Closure ko variable mein store karke bhi use kar sakte hain.

- Example – Normal Function
def greet() {

    println "Hello Gaurav!"

}

greet()


- Example – Closure
def greet = {

    println "Hello Gaurav!"

}

greet()

*/



/*
==================================================
              GROOVY CLOSURES
==================================================

1. Simple Closure
2. Closure with Parameters
3. Multiple Parameters
4. Return Value
5. Special Keyword - it
6. Closure with each

*/

// ================================================
// 1. SIMPLE CLOSURE
// ================================================

def welcomeMessage = {
    println "Welcome GAURAV to GROOVY world!"
}

welcomeMessage()


// ================================================
// 2. CLOSURE WITH PARAMETERS
// ================================================

def deployApplication = { appName ->
        println "Deploying ${appName}"
}

deployApplication("Inventory")
deployApplication("Orders")


// ================================================
// 3. MULTIPLE PARAMETERS
// ================================================

def applicationDetails = { appName, version ->
    println "Application: ${appName}"
    println "Version: ${version}"
}

applicationDetails("orders", "1.0")


// ================================================
// 4. CLOSURE WITH RETURN VALUE
// ================================================

def calculateReplicas = { cpuCount ->
           cpuCount * 2
}

def result = calculateReplicas(2)
println "Required Replicas: ${result}"


// ================================================
// 5. SPECIAL KEYWORD - it
// ================================================

def greet = {
    println "Hello ${it}"
}


greet("Gaurav Bro")



// ================================================
// 6. CLOSURE WITH EACH
// ================================================

def applications = ["orders", "inventory", "billing"]
applications.each {appName ->
   println "Deploying: ${appName}"
}


/*
Practice Task
Ek Closure create karo:

checkDeployment

Requirements:
1. Closure mein appName aur status parameters hone chahiye.
2. Agar status true hai toh Deployment Successful print karo.
3. Agar status false hai toh Deployment Failed print karo.
4. Closure ko Orders aur Inventory dono ke liye call karo.

*/


def checkDeployment = {appName, status ->
    if(status) {
        println "${appName} - Deployment Successful"
    }
    else {
        println "${appName} - Deployment Failed"
    }
}

checkDeployment("Orders", true)
checkDeployment("Inventory", false)



/*
Closure with Collection Methods
Groovy mein Collections ke saath kuch built-in methods available hain jo Closures accept karte hain.

Aaj hum 4 important methods cover karenge:
1. each
2. collect
3. find
4. findAll

*/
// ===================================================================================
// 1. each()
// ===================================================================================
/*
each() – Iterate Collection
each() collection ke har element par iterate karta hai aur Closure execute karta hai.
*/


def applications_new = ["orders", "inventory", "billing"]
applications_new.each { appName ->
   println "Deploying: ${appName}"
}



// ===================================================================================
// 2. collect() – Transform Collection
// ===================================================================================
/*
collect() collection ke har element par Closure execute karta hai 
aur transformed values ki new List return karta hai.

Example: Humein application names ko uppercase mein convert karna hai.
*/

def codes = ["java", "python", "groovy", "bash"]

def result1 = codes.collect { lang ->
    lang.toUpperCase()
}

println result1



// ================================================
// 8. find() : collection mein first element return karta hai 
// jo Closure ki condition satisfy karta hai.
// ================================================


def application_new = ["orders", "inventory", "billing"]

def selectedApp = application_new.find { appName ->

    appName == "inventory"

}

if (selectedApp != null) {

    println "Application found: ${selectedApp}"

}



// ================================================
// 8. findAll() : Find All Matching Elements
// findAll() collection ke saare elements return karta hai jo Closure ki condition satisfy karte hain.
// ================================================


def fruites = ["apple", "banana", "orange", "applecusturd"]

def fruit_result = fruites.findAll { fruit ->
            fruit.startsWith("apple")
}

println fruit_result


/*
Practice Task
Ab tumhare liye ek practical task.

Ek List create karo:
def applications = ["orders", "inventory", "billing", "order-api"]


Requirements:
1. each() use karke sabhi applications print karo.
2. collect() use karke sabhi application names uppercase mein convert karo.
3. find() use karke inventory application find karo.
4. findAll() use karke order se start hone wale applications find karo.

*/


def apps = ["orders", "inventory", "billing", "order-api"]

// 1. each() use karke sabhi applications print karo.
apps.each { app -> println "${app}" }

// 2. collect() use karke sabhi application names uppercase mein convert karo.
def result_set = apps.collect { app -> app.toUpperCase() }
println "${result_set}"

// 3. find() use karke inventory application find karo.
def selected_app = apps.find { app -> app == "inventory"}
if (selected_app != null) {
    println "Application found: ${selectedApp}"
}

// 4. findAll() use karke order se start hone wale applications find karo.

def apps_name = apps.findAll { app -> app.startsWith("order") }
println "${apps_name}"