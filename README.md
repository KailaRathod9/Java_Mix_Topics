OOP stands for Object-Oriented Programming. It helps us develop applications using classes and objects.
Four pillars of OOP
1. Encapsulation :
     -Wrapping data and methods into one class and controlling access to data.
     -We use private variables and public methods to control access to the data. This is encapsulation.

Example: Bank account balance.
**
**Benefits:****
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

**Benefits:**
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

**Benefits:**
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

**Benefits:**
1. Reduces complexity: Users interact with simple operations instead of complex internal logic.
2. Implementation hiding: Internal processing details are hidden.
3. Better maintainability: Implementation can change without changing the public contract.
4. Loose coupling: Clients depend on abstractions rather than implementation details.
5. Standardization: Different implementations follow the same contract.

**Real-time example:** When withdrawing money from an ATM, you select the withdrawal operation. You don't need to understand the internal banking server communication.

**Important OOP interview differences
Concept	                           Meaning**
Overloading	                       Same method name, different parameters
Overriding	                       Child class redefines parent method
this	                             Refers to current object
super	                             Refers to parent class
Abstract class	                   Can contain abstract and concrete methods
Interface	Defines a contract;      can also have default and static methods
Encapsulation	                     Protects and controls access to data
Abstraction	                       Hides implementation details

==========================================================================================
This will cover **Core Multithreading, Thread Lifecycle, Synchronization, Locks, ExecutorService, CompletableFuture, ForkJoinPool, Concurrent Collections, Atomic Classes **and Java 21 Virtual Threads with runnable examples.

**1. What is multithreading?**
Multithreading means executing multiple threads within a single process to perform tasks concurrently.

**Real-time example: E-commerce application**

Imagine a customer places an order.

At the same time, your application needs to:
- Process payment.
- Update inventory.
- Send email notification.
- Generate invoice.
- Update order status.
Instead of making every task wait for the previous task, independent tasks can execute concurrently.

**Process vs Thread
Process	                                  Thread**
Independent running program	              Execution unit inside a process
Has its own memory space	                   Shares process memory
More expensive to create	                   Generally cheaper to create
Communication is comparatively expensive    Threads can communicate through shared memory

**2. Thread lifecycle in Java
Java has six official thread states.**
1. NEW
   Thread object created, but start() not called.
2. RUNNABLE
   Thread is eligible to run or currently running.
3. BLOCKED
   Waiting to acquire a monitor lock.
4. WAITING
   Waiting indefinitely for another thread's action.
5. TIMED_WAITING
   Waiting for a specified time, for example using sleep().
6. TERMINATED
   Execution has completed.

**   Difference between start() and run()?**
**thread.start()** : Creates anew thread of execution and schedules its run() method.
**thread.run()** : Calling run() directly is an ordinary method call. It does not start a new thread.

**Why Runnable is preferred over extending Thread:**
- Your class can still extend another class.
- Task logic is separated from thread management.
- Runnable can be submitted to an ExecutorService.
- It encourages reusable task implementations.

**Thread.sleep(), join() and yield()**
**Method	            Purpose**
sleep()	            Pauses current thread temporarily
join()	            Waits for another thread to finish
yield()	            Hints that current thread is willing to let others execute
interrupt()	       Requests interruption of a thread

**Synchronization and thread safety
What is a race condition?**
A race condition occurs when multiple threads access shared mutable data and the result depends on their execution timing.

**Example:** Two bank transactions update the same account balance.

Initial balance = ₹10,000.
- Thread 1 deposits ₹2,000.
- Thread 2 withdraws ₹1,000.
Expected balance = ₹11,000.

Without proper synchronization, concurrent updates can overwrite each other.
Solution: Synchronized, Reentrant lock, Mutual exclusion

Final balance: 10000


**What does synchronized do?**

Only one thread at a time can execute a synchronized instance method on the same object monitor.

It also provides visibility guarantees between synchronized operations using the same monitor.

**What is volatile?
**
The volatile keyword ensures that reads and writes of a variable have the required visibility and ordering guarantees between threads.
Important: volatile does not make compound operations like count++ atomic.

AtomicInteger – thread-safe counter
Other atomic classes:
- AtomicLong
- AtomicBoolean
- AtomicReference
- LongAdder
When to use AtomicInteger?

Use it for simple atomic updates to a single integer. For highly contended statistical counters, LongAdder can offer better throughput.

**ExecutorService** Advanced Multithreading
This is a very important concept for experienced Java developers.

Instead of creating new threads manually for every task, we use a thread pool.

Real-time scenario: An e-commerce application receives hundreds of orders. We don't want to create a new platform thread for every order.
Ex: code
Here:
- Three worker threads are created.
- Ten tasks are submitted.
- Tasks are executed using available worker threads.
- shutdown() stops accepting new tasks while allowing submitted tasks to finish.

**Executor	                            Usage**
newFixedThreadPool()	                  Fixed number of platform threads
newSingleThreadExecutor()	             One worker thread
newCachedThreadPool()	                  Dynamically grows and reuses threads
newScheduledThreadPool()	                  Delayed and periodic tasks
newWorkStealingPool()	                  Work-stealing execution
For production applications, prefer explicitly configured ThreadPoolExecutor instances with bounded queues and rejection policies when you need predictable resource limits.
**
Callable and Future**
Runnable does not return a result.

Callable can return a result and throw checked exceptions.
future.get() waits until the task completes if its result is not ready.

**CompletableFuture – asynchronous programming**
CompletableFuture supports asynchronous task execution, chaining and combining independent results.

Real-time scenario:

When a customer places an order:
1. Fetch customer details.
2. Check product inventory.
3. Calculate delivery charges.
4. Combine the results.
The independent tasks can execute concurrently.

**Important CompletableFuture methods
Method	                           Purpose**
supplyAsync()	                      Runs asynchronous task returning a value
runAsync()	                      Runs asynchronous task without a result
thenApply()	                      Transforms the result
thenAccept()	                      Consumes the result
thenRun()	                           Runs next task without consuming the result
thenCompose()	                      Chains dependent asynchronous operations
thenCombine()	                      Combines two independent results
allOf()	                           Waits for all futures
anyOf()	                           Completes when one future completes
exceptionally()	                 Handles an exception
handle()	                           Handles success or failure
whenComplete()	                      Observes completion without replacing the result

** **ForkJoinPool**
**
ForkJoinPool uses a work-stealing approach.

It divides a large task into smaller subtasks, executes them in parallel and combines their results.

Real-time scenario: Processing millions of transaction records.

**ConcurrentHashMap**
Normal HashMap is not designed for concurrent modifications by multiple threads.

For concurrent access, use ConcurrentHashMap.

**Other concurrent utilities:**
- ConcurrentLinkedQueue
- CopyOnWriteArrayList
- BlockingQueue
- LinkedBlockingQueue
- ArrayBlockingQueue
- CountDownLatch
- CyclicBarrier
- Semaphore
- Phaser
**CountDownLatch**
A CountDownLatch allows one or more threads to wait until a set of operations completes.

Real-time scenario: Start order processing only after customer, inventory and payment services are ready.

**Semaphore**
Semaphore controls how many threads can access a resource simultaneously.

Example: Only three database operations can access a limited resource at the same time.

**Java multithreading enhancements**
This is particularly important for Java 8, 11, 17 and 21 interviews.
17. Evolution of Java concurrency
Java version	Important enhancement
Java 5	ExecutorService, Callable, Future, locks, concurrent collections
Java 7	ForkJoinPool, parallelism support
Java 8	CompletableFuture, parallel streams
Java 9	CompletableFuture improvements, Flow API
Java 10	var local variable inference
Java 11	HTTP Client API, useful for asynchronous HTTP requests
Java 17	Modern JVM and language improvements; no new general-purpose thread model
Java 19	Virtual Threads introduced as preview
Java 20	Virtual Threads continued as preview
Java 21	Virtual Threads finalized, Structured Concurrency preview

**ReentrantLock**
synchronized is built into Java. ReentrantLock gives you additional lock-management features.
**Benefits:**
- tryLock() allows non-blocking lock attempts.
- lockInterruptibly() supports interruptible waiting.
- Fairness can be configured.
- Supports multiple conditions.
Always release a lock in finally.

**Parallel Streams – Java 8**
Parallel streams can process collection elements using multiple threads.

**Virtual Threads -Java 21**

Virtual Threads are lightweight threads managed by the JVM.

Traditional platform threads are generally backed by operating-system threads.

Virtual threads allow applications to create many concurrent tasks without requiring a dedicated OS thread for every task.

Real-time example: An application receives thousands of independent HTTP requests that spend time waiting for database or external API responses.

**Platform Threads vs Virtual Threads
Platform threads	                           Virtual threads**
Generally backed by OS threads	             Managed by JVM
Relatively expensive	                       Lightweight
Limited by OS resources	                       Can support very large numbers
Useful for CPU and general workloads	         Particularly useful for blocking I/O workloads
Often managed through thread pools	              Usually one virtual thread per task

Important interview point: Virtual threads do not make CPU-intensive tasks faster. They improve scalability for workloads with lots of blocking operations.

**Structured Concurrency – Java 21 preview**
Structured concurrency helps manage related concurrent tasks as one logical unit.

For Java 21, this was a preview feature and required preview flags. The API has evolved in later Java releases, so don't assume Java 21 preview code works unchanged on newer versions.
Order Request
    |
    |---- Customer service
    |
    |---- Inventory service
    |
    |---- Delivery service
    |
    |---- Combine results
**Benefits:**
- Easier cancellation of related tasks.
- Better error handling.
- Clear parent-child task relationships.
- Easier management of task lifecycles.
**What is deadlock?**
Deadlock happens when two or more threads wait forever for locks held by each other.

Example:
- Thread 1 holds Lock A and waits for Lock B.
- Thread 2 holds Lock B and waits for Lock A.
**How to prevent deadlock?**
1. Acquire locks in a consistent global order.
2. Avoid unnecessary nested locks.
3. Use tryLock() with timeouts where appropriate.
4. Keep critical sections small.
5. Avoid calling unknown external code while holding locks.

**Important multithreading interview comparisons**
Topic	                                                Difference
Runnable vs Callable	                 Runnable has no return value; Callable returns a result
synchronized vs Lock	                 Lock provides additional lock-management capabilities
wait() vs sleep()	                      wait releases the monitor; sleep does not
notify() vs notifyAll()	                 Notify wakes one waiting thread; notifyAll wakes all waiting threads on that monitor
volatile vs AtomicInteger	             Volatile provides visibility; AtomicInteger provides atomic operations
execute() vs submit()	                  execute accepts Runnable; submit returns Future
Future vs CompletableFuture                CompletableFuture supports chaining and composition
Platform vs Virtual Thread	             OS-backed thread vs JVM-managed lightweight thread
ConcurrentHashMap vs HashMap	               ConcurrentHashMap supports concurrent access safely; HashMap does not provide thread safety
CountDownLatch vs CyclicBarrier	         Latch is one-shot; barrier can be reused

**Use:**
- ExecutorService for bounded task execution.
- CompletableFuture for combining independent tasks.
- ConcurrentHashMap for concurrent in-memory state.
- AtomicInteger for counters.
- Virtual Threads for high-concurrency blocking I/O workloads.
- Timeouts and exception handling for external service calls.
**Senior Java interview questions**
Practise answering these without looking at the examples.
1. Explain Java Memory Model (JMM).
2. What is the happens-before relationship?
3. How does synchronized work internally?
4. What is the difference between intrinsic locks and explicit locks?
5. What is thread starvation?
6. What is livelock?
7. What is false sharing?
8. What is a CAS operation?
9. Explain optimistic locking vs pessimistic locking.
10. How does ConcurrentHashMap work internally in modern Java?
11. How does ExecutorService manage worker threads?
12. What happens if an ExecutorService is not shut down?
13. How does CompletableFuture handle exceptions?
14. What is the difference between thenCompose and thenCombine?
15. How do virtual threads work with carrier threads?
16. What are virtual thread pinning concerns?
17. When should you avoid virtual threads?
18. How do you identify deadlocks in production?
19. How do you tune thread pool sizes?
20. How would you design a high-throughput transaction-processing system?
