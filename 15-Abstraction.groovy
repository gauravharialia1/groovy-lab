
/*
=========================================================
Lesson 15: Abstraction
Topic: Abstract Classes and Interfaces
=========================================================

WHAT IS ABSTRACTION?

Abstraction means hiding unnecessary internal implementation
and exposing only the required functionality.

Simple example:

In Jenkins, we may call deployApplication().

But we don't need to write every internal deployment
step in the Jenkinsfile.

The internal implementation can be handled by a class.

=========================================================
PART 1: ABSTRACT CLASS
=========================================================

WHAT IS AN ABSTRACT CLASS?

An abstract class is a base class that provides common
structure and functionality to its child classes.

It can contain:

1. Instance variables (data)
2. Normal methods (implemented methods)
3. Abstract methods (methods without implementation)
4. Constructors

An abstract class cannot be instantiated directly.

WHEN TO USE ABSTRACT CLASS?

Use an abstract class when:

1. Multiple related classes share common properties.
2. Multiple related classes share common methods.
3. You want to provide some common implementation.
4. You want child classes to implement certain methods.

REAL-WORLD EXAMPLE:

CRM, Billing and NGRC are telecom applications.

All three applications may share:
- Common deployment validation
- Common application configuration
- Common deployment status

But their actual deployment implementation
may be different.

So, we create a common parent class called
TelecomApplication.

=========================================================
*/


// Parent abstract class
abstract class TelecomApplication {

    // Common data can be maintained here
    String environment
    String version

    // Abstract method:
    // Child classes MUST provide their own implementation.
    abstract def deploy()


    // Normal method:
    // Common functionality shared by all child classes.
    def validateDeployment() {

        println "Validating deployment configuration..."
    }
}


// CRM child class
class CRM extends TelecomApplication {

    @Override
    def deploy() {

        println "Deploying CRM using Helm..."
    }
}


// Billing child class
class Billing extends TelecomApplication {

    @Override
    def deploy() {

        println "Deploying Billing using Helm..."
    }
}


// NGRC child class
class NGRC extends TelecomApplication {

    @Override
    def deploy() {

        println "Deploying NGRC using Helm..."
    }
}


println "===== ABSTRACT CLASS ====="


// Creating child class objects
def crm = new CRM()
def billing = new Billing()
def ngrc = new NGRC()


// Calling common parent method
crm.validateDeployment()
billing.validateDeployment()
ngrc.validateDeployment()


// Calling respective child implementations
crm.deploy()
billing.deploy()
ngrc.deploy()


/*
=========================================================
PART 2: INTERFACE
=========================================================

WHAT IS AN INTERFACE?

An interface defines a contract or capability
that implementing classes must provide.

It tells a class WHAT functionality it must provide,
but does not normally provide instance state.

An interface can contain:
1. Abstract method declarations
2. Default methods
3. Static methods

WHEN TO USE INTERFACE?

Use an interface when:

1. Different or unrelated classes need the same capability.
2. You want to enforce a common contract.
3. You don't need to share common instance data.
4. A class may need to implement multiple capabilities.

REAL-WORLD EXAMPLE:

Imagine your telecom platform has:

- CRM Service
- Notification Service
- Backup Service

These are different components.

But some of them may need deployment functionality.

Instead of forcing them to inherit from the same
application parent class, define a common contract:

Deployable

Any class implementing Deployable must provide
the deployApplication() method.

=========================================================
*/


// Interface
interface Deployable {

    // Contract: implementing classes must provide this method
    def deployApplication()
}


// CRM Service implements Deployable
class CRMService implements Deployable {

    @Override
    def deployApplication() {

        println "CRM Service deployment started..."
    }
}


// Notification Service implements Deployable
class NotificationService implements Deployable {

    @Override
    def deployApplication() {

        println "Notification Service deployment started..."
    }
}


println "\n===== INTERFACE ====="


// Creating objects
def crmService = new CRMService()
def notification = new NotificationService()


// Calling implemented methods
crmService.deployApplication()
notification.deployApplication()


/*
=========================================================
PART 3: ABSTRACT CLASS VS INTERFACE
=========================================================

ABSTRACT CLASS:

- Used for related classes.
- Provides common data and functionality.
- Can contain both abstract and normal methods.
- Can have constructors.
- A class can extend only one class.

INTERFACE:

- Used to define a common contract/capability.
- Suitable for related or unrelated classes.
- Does not hold normal per-object instance state.
- Can contain abstract, default and static methods.
- A class can implement multiple interfaces.

=========================================================
WHEN TO USE WHAT?
=========================================================

SCENARIO 1:

CRM and Billing share:
- Environment
- Version
- Deployment validation

But each has its own deploy() implementation.

USE: ABSTRACT CLASS

Reason:
They are related applications sharing common data
and common functionality.

---------------------------------------------------------

SCENARIO 2:

CRM, Notification and Backup services need to
provide a deployApplication() capability.

They don't necessarily share common data or
a common parent implementation.

USE: INTERFACE

Reason:
We only need to enforce a common contract.

---------------------------------------------------------

SCENARIO 3:

CRM needs common application functionality
AND it also needs a backup capability.

USE: ABSTRACT CLASS + INTERFACE

Example:

class CRM extends TelecomApplication
          implements Backupable

Reason:
Abstract class provides common functionality.
Interface adds an additional capability.

=========================================================
QUICK REVISION
=========================================================

Abstract Class = Common base functionality.

Interface = Common contract / capability.

Encapsulation = Protect and control access to data.

Inheritance = Reuse parent class functionality.

Polymorphism = Same method, different behaviour.

Abstraction = Hide implementation complexity and
              expose required functionality.

=========================================================
*/
