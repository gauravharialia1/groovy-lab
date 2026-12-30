/*
1. Function kya hota hai?
Function ek reusable block of code hota hai jo particular task perform karta hai.

Example: Agar humein baar-baar application deployment ka message print karna hai, toh same code repeat karne ke bajaye function bana sakte hain.
def deployApplication() {

    println "Deploying application..."

}

deployApplication()
deployApplication()

*/


/*
==================================================
              GROOVY FUNCTIONS
==================================================

1. Simple Function
2. Function with Parameters
3. Multiple Parameters
4. Return Value
5. Default Parameters

*/


// ================================================
// 1. SIMPLE FUNCTION
// ================================================


def welcomeMessage () {
    println "Welcome Gaurav"
}

welcomeMessage()


// ================================================
// 2. FUNCTION WITH PARAMETERS
// ================================================


def deployApplication(appName) {
    println "Deploying ${appName}"
}


deployApplication("orders")
deployApplication("inventory")



// ================================================
// 3. MULTIPLE PARAMETERS
// ================================================

def applicationDetails(appName, version) {
    println "Application: ${appName}"
    println "Version: ${version}"
}

applicationDetails("orders", "1.0")


// ================================================
// 4. FUNCTION WITH RETURN VALUE
// ================================================

def calulateReplicas(cpuCount) {
    def replicas = cpuCount * 2
    return replicas
}


def result = calulateReplicas(3)
println("Required Replicas: ${result}")



// ================================================
// 5. DEFAULT PARAMETERS
// ================================================


def deploy(appName, version="1.0") {
    println "Deploying ${appName} Version ${version}"
}

deploy("orders")
deploy("inventory", "3.0")



/*
8. Practice Task
Ek function khud likho:

checkDeployment(appName, status)

Requirements:
1. Application name aur status parameters hone chahiye.
2. Agar status true hai toh Deployment Successful print karo.
3. Agar status false hai toh Deployment Failed print karo.
4. Function ko Orders aur Inventory dono ke liye call karo.

*/


def checkDeployment(appName, status) {
    if (status) {
        println "${appName} - Deployment is Successful"
    }
    else {
       println "${appName} - Deployment Failed"
    }
}


checkDeployment("Order", true)
checkDeployment("Inventory ", false)