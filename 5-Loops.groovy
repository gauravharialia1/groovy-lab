/*
1. Types of Loops

1. for loop
2. for-in loop
3. each loop
4. while loop

*/

println("============================================================================")

//1. Traditional for loop : Jab humein pata ho ki loop kitni baar execute karna hai.

for (int i =1; i <= 5; i ++) {
    println "Count: ${i}"
}

println("============================================================================")

// 2. For-in loop : Collection ke elements par iterate karne ke liye.

def applications = ["Orders", "Inventory", "crm"]

for (app in applications) {
    println "Deploying: ${app}"
}

println("============================================================================")

// 3. each loop:  Groovy mein each collection iterate karne ka popular method hai.

def applications_new = ["orders", "inventory", "crm"]

applications_new.each { app -> 
println "Deploying: ${app}"
}


println("============================================================================")

// 4. while loop: Jab tak condition true hai, loop execute hota rahega.

def count = 1

while (count <= 5) {
    println "Count: ${count}"
    count++
}

println("============================================================================")

//5. break and continue: break: Loop ko immediately stop karta hai.
//                       continue: Current iteration skip karke next iteration par chala jata hai.

for (int i = 1; i <= 5; i++) {

    if (i == 3) {
        break
    }

    println i
}

for (int i = 1; i <= 5; i++) {

    if (i == 3) {
        continue
    }

    println i
}