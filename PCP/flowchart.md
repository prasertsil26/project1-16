# Electricity Calculator Flowchart

```mermaid
graph TD
    Start([Start]) --> Input[/Input units kWh/]
    Input --> Check150{units <= 150?}
    
    Check150 -- Yes --> Calc1[cost = units * 3.50]
    Check150 -- No --> Check400{units <= 400?}
    
    Check400 -- Yes --> Calc2["cost = (150 * 3.50) + ((units - 150) * 4.20)"]
    Check400 -- No --> Calc3["cost = (150 * 3.50) + (250 * 4.20) + ((units - 400) * 5.00)"]
    
    Calc1 --> AddFee[totalCost = cost + 50]
    Calc2 --> AddFee
    Calc3 --> AddFee
    
    AddFee --> Output[/Output totalCost/]
    Output --> End([End])
```
