OOP stands for Object-Oriented Programming. It helps us develop applications using classes and objects.
Four pillars of OOP
1. Encapsulation :
     -Wrapping data and methods into one class and controlling access to data.
     -We use private variables and public methods to control access to the data. This is encapsulation.

Example: Bank account balance.

Benefits:
1. Data security: Prevents direct modification of sensitive fields.
2. Data validation: Validates data before updating it.
3. Maintainability: Internal implementation can change without affecting users of the class.
4. Better control: Allows read-only or controlled access through getters and methods.
5. Reduced coupling: Other classes depend on public methods rather than internal fields.
   
Real-time example: In a banking application, customers cannot directly modify their account balance. They must use deposit or withdrawal operations.

2. Inheritance:
   -One class acquires properties and methods of another class.
   -Manager inherits Employee properties and methods using extends. The super() keyword invokes the parent constructor.
    
Example: Manager extends Employee

Benefits:
1. Code reusability: Reuse common functionality from parent classes.
2. Less duplication: Avoid writing the same code in multiple classes.
3. Easy maintenance: Common changes can be made in the parent class.
4. Extensibility: Add specialized behaviour in child classes.
5. Supports polymorphism: Parent references can refer to child objects.

Real-time example: In an HR application, Manager, Developer and Tester can inherit common employee details and login functionality.

3. Polymorphism:
   -One method or interface can have different implementations.
   -A parent reference can hold different child objects. At runtime, Java executes the overridden method of the actual object. This is runtime polymorphism.

Example: Payment extends UPI, Credit Card and Net Banking payments.

Benefits:
1. Flexibility: One reference can work with different implementations.
2. Loose coupling: Client code can depend on a common interface or parent type.
3. Extensibility: New implementations can be introduced without rewriting client logic.
4. Runtime flexibility: Java selects the overridden method based on the actual object.
5. Cleaner code: Reduces the need for large conditional statements based on object types.

Real-time example: An e-commerce application supports UPI, credit card and net banking through a common payment interface.

4. Abstraction:
   -We use 'abstract' keyword
   -Hiding implementation details and exposing only essential functionality.
   -The abstract class defines what operation is available, while the child class provides the implementation.
Example: ATM withdrawal.

Benefits:
1. Reduces complexity: Users interact with simple operations instead of complex internal logic.
2. Implementation hiding: Internal processing details are hidden.
3. Better maintainability: Implementation can change without changing the public contract.
4. Loose coupling: Clients depend on abstractions rather than implementation details.
5. Standardization: Different implementations follow the same contract.

Real-time example: When withdrawing money from an ATM, you select the withdrawal operation. You don't need to understand the internal banking server communication.

Important OOP interview differences
Concept	                           Meaning
Overloading	                       Same method name, different parameters
Overriding	                       Child class redefines parent method
this	                             Refers to current object
super	                             Refers to parent class
Abstract class	                   Can contain abstract and concrete methods
Interface	Defines a contract;      can also have default and static methods
Encapsulation	                     Protects and controls access to data
Abstraction	                       Hides implementation details


