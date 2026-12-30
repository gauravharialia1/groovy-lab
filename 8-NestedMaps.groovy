/*
1. Nested Map kya hota hai?
Jab ek Map ke andar doosra Map store hota hai, usko Nested Map kehte hain.

*/


def application = [                                         // application = Parent Map
   name: "orders",                                        
   image: [                                               // image = Nested Map
    repository : "harialiag/orders-service",
    tag: "1.0"
   ],
   service: [                                             // service = Nested Map
    type: "ClusterIP",
    port: 5000
   ]
]

println ("_____________________________________________________________")
//2. Nested Map values access karna

println application.name

println application.image.repository
println application.image.tag

println application.service.type
println application.service.port

// Alternative square bracket notation:

println application["image"]["repository"]

println ("_____________________________________________________________")
//3. Nested Map mein values update karna

application.image.tag = "2.0"
println application.image.tag


println ("_____________________________________________________________")
//4. Nested Map mein new values add karna

application.resource = [
    cpu: "250m",
    memory: "128Mi"
]

println application.resource.cpu