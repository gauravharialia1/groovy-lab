/*
                        Lists in Groovy     
Lists ka use multiple values ko ek variable mein store karne ke liye hota hai.

*/


def applications = ["orders", "inventory", "crm", "ngrc"]
println applications

//1. Access List Elements

println "The first element in the list is: ${applications[0]}"

//2. Add Elements

applications.add("cps")
applications << "esb"   // This is the second way to add item in the list
println applications


//3. Remove Elements

applications.remove("esb")
println applications


/*
4. List Properties and Methods
Method / Property	                    Purpose
size()	                                Total elements
isEmpty()	                            List empty hai ya nahi
contains()	                            Element present hai ya nahi
add()	                                Element add
remove()	                            Element remove
sort()	                                Sort elements
reverse()	                            Reverse order

*/

println "The size of list is:  ${applications.size()}"

for (apps in ${applications.size()})
    println "apps"
 }