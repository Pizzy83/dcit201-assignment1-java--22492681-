Staff Payroll



 Compile-time polymorphism (overloading)

Payroll has two methods named calculateBonus:

- `calculateBonus(Employee e)`
- `calculateBonus(Employee e, double percent)`

The compiler chooses between them from the arguments in the call, before the
program runs.

 Run-time polymorphism (overriding)

- `calculatePay()` is overridden in `HourlyEmployee` and `CommissionEmployee`.
- `getRole()` is overridden in `HourlyEmployee`, `CommissionEmployee` and `Intern`.
- `toString()` in `Employee` overrides `Object.toString()`.

These take effect in `e.calculatePay()` inside `totalPayroll` and
`calculateBonus`, in `System.out.println(e)`, and in the `getRole()` and
`calculatePay()` calls inside `toString()`.

Why each role is correct in an Employee[] array

The array type is the type of the references. Each element still refers to an
object of its own class. The compiler only checks that `Employee` has the
method being called. When the program runs, Java uses the object's actual classx
to choose which version to execute (dynamic dispatch). This also happens for the
calls inside `Employee.toString()`, because they are made on `this`, which is
the subclass object. So an intern prints "Intern", even though `toString()` is
written in `Employee`.
