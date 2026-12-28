Class Hierarchy
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus

    Trying to overide getRegistrationNumber() in Taxi
    Exception in thread "main" java.lang.IncompatibleClassChangeError: class Taxi overrides final method Vehicle.getRegistrationNumber()Ljava/lang/String;
        
    Explanation
getRegistrationNumber() is declared final in Vehicle. A subclass inherits a final method and can call it, but cannot replace it, so the compiler rejects the override.
    