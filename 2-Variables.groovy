// Through def keyword you decleare variables in groovy

/*
Data type	    Example	                Meaning
String	        "orders"	            Text
Integer	         10	                    Whole number
Double	         10.5	                Decimal number
Boolean	         true	                True or False
List	         [1, 2, 3]	            Collection of values
Map	             [name: "orders"]	    Key-value data
*/

// def appName = "Orders"
// def version = "1.0"
// def replicaCount = 2
// def deploymentEnables = true

// println appName
// println version
// println replicaCount
// println deploymentEnables


def appName = "inventory"
def version = "1.0"
def replicaCount = 3
def deploymentEnabled = true

println "Application Name: " + appName
println "Application Version: " + version
println "Replica Count: " + replicaCount
println "Deployement Enabled: " + deploymentEnabled



// 2 Ways to decleare data types //
// A - Dynamic Type
// B - Static Type


// A - Using def 

// def appName = "inventory"
// def replicaCount = 3
// def deploymentEnabled = true


// B - Using explicit data types

// String appName = "inventory"
// Integer replicaCount = 3
// Boolean deploymentEnabled = true



// String Interpolcation

println "Application Name: " + appName
println "Application Name: ${appName}"

println "Deploying ${appName} version ${version}"