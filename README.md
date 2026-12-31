# Salary Information System

A menu-driven Java console application that calculates an employee's monthly income tax, annual bonus and eligible loan amount.

## Features

- **Income tax:** monthly tax based on salary slabs
- **Annual bonus:** bonus based on salary level
- **Loan amount:** maximum loan based on salary and repayment period

## Calculation Rules

### Income tax (per month)

| Monthly salary (Rs.) | Rate on the amount in that slab |
|----------------------|---------------------------------|
| Up to 100,000        | 0%  |
| 100,001 – 141,667    | 6%  |
| 141,668 – 183,333    | 12% |
| 183,334 – 225,000    | 18% |
| 225,001 – 266,667    | 24% |
| 266,668 – 308,333    | 30% |
| Above 308,333        | 36% |

### Annual bonus

| Salary (Rs.)        | Bonus         |
|---------------------|---------------|
| Up to 100,000       | Rs. 5,000     |
| Above 100,000 to 199,999 | 10% of salary |
| Above 199,999 to 299,999 | 15% of salary |
| Above 299,999 to 399,999 | 20% of salary |
| Above 399,999       | 35% of salary |

### Loan amount

- Salary must be above Rs. 50,000
- Monthly installment is 60% of salary
- Annual interest rate is 15%
- The loan amount depends on the number of years entered

## Technologies

- Java 11 or later
- `Scanner` for user input
- No external libraries

## How to Run

```bash
javac SalaryInformationSystem.java
java SalaryInformationSystem
```

## Limitations

- Input is not validated
- Employee name must be a single word
- The program performs one calculation and then exits

## Author

**Dilini** · [@dilini1123](https://github.com/dilini1123)
