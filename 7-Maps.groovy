/*   
1. Map kya hota hai?
Map ek collection hai jo data ko Key-Value pairs mein store karta hai.

*/

// List aur Map mein difference:
def application_lst = ["orders", "inventory", "crm"]  // This is a List

def application_map= [         // Its a MAP
    name: "orders",
    version: "1.0"
]

println("_____________________________________________________________________")

//2. Create and Access Map

def application = [
    name : "orders",
    version: "1.0",
    replica: 2
]

println application
println "The application name: ${application["name"]} , version: ${application["version"]}"

println("_____________________________________________________________________")

//3. Add and Update Map Values

application.replicas = 3  // Add new key-value pair
application.version = "2.0" // Update existing value
println application

println("_____________________________________________________________________")

//4. Remove Map Values

application.remove("replicas")
println application

println("_____________________________________________________________________")

//5. Check Map Values

def application1 = [
    name : "orders",
    version: "1.0",
    replica: 2
]

println application.containsKey("name")
println application.containsValue("orders")
println application.size()
println application.isEmpty()

println("_____________________________________________________________________")

//6. Iterate Map using each

def application2 = [
    name : "orders",
    version: "1.0",
    replica: 2
]

application.each{ key,value ->
println "Key: ${key}"
println "Value: ${value}"
}