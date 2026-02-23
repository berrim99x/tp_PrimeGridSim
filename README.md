# Distributed Prime Numbers Simulation using Grid Computing

## 👨‍💻 Author
**Name:** Abdelhakim Berrim  
**Academic Year:** 2025–2026  
**Module:** Grid / Distributed Computing

---

## 📌 Project Overview

This project simulates a **Grid Computing system** for distributed computation of prime numbers within a large numeric range.

The objective is to:

- Understand the concept of Grid Computing
- Decompose a CPU-intensive mathematical problem
- Simulate distributed task execution
- Implement and compare scheduling algorithms
- Analyze system performance using quantitative metrics

---

## 🎯 Problem Description

We compute all prime numbers in a large numeric range:
[1 … N]

The range is divided into smaller independent subranges:
[1 – 40000]
[40001 – 80000]
[80001 – 120000]
...

Each subrange represents a **Gridlet (independent task)**.

Each Gridlet is executed on a different **Resource (computing node)** depending on the scheduling algorithm.

---

## 🧠 Implemented Scheduling Algorithms

1. **FCFS (First Come First Serve)**
    - All tasks are executed on the first resource
    - No load balancing

2. **Random Scheduling**
    - Tasks distributed randomly
    - Moderate load balancing

3. **Round Robin**
    - Tasks distributed cyclically
    - Best load balancing

---

## 📊 Performance Metrics

For each algorithm, the following metrics are calculated:

- **Makespan** → Total execution time
- **Average Waiting Time**
- **Total Prime Numbers Found**
- **Execution Time per Resource**
- **Resource Utilization (%)**

---

## 📁 Project Structure

```bash
PrimeGridSim
├── src
│   ├── MainSimulation.java
│   ├── Scheduler.java
│   ├── Resource.java
│   ├── Gridlet.java
│   └── PrimeCalculator.java
├── prime_numbers_FCFS.txt
├── prime_numbers_Random.txt
├── prime_numbers_RoundRobin.txt
└── README.md
```


## ⚙️ How the Simulation Works

1. The numeric range [1…N] is divided into chunks.
2. Each chunk becomes a Gridlet.
3. The Scheduler assigns Gridlets to Resources.
4. Each Resource executes its assigned Gridlets.
5. Prime numbers are collected.
6. Performance metrics are calculated.
7. Prime numbers are saved into `.txt` files.

---

## 📂 Output Files

For each scheduling algorithm, the program automatically generates:
prime_numbers_FCFS.txt
prime_numbers_Random.txt
prime_numbers_RoundRobin.txt


Each file contains:

- The total number of prime numbers found
- All prime numbers sorted in ascending order

---

## ▶️ How to Run the Project

1. Open the project in IntelliJ IDEA
2. Run `MainSimulation.java`
3. Console displays performance comparison
4. Prime numbers are automatically saved in the project folder

---

## 🧪 Example Console Output
=======================================
Algorithm: FCFS
Makespan: 93 ms
Average Waiting Time: 29.60 ms
Total Prime Numbers Found: 78498

Resource 1 :
Execution Time = 90 ms
Utilization = 96.77 %

Resource 2 :
Execution Time = 0 ms
Utilization = 0.00 %

Resource 3 :
Execution Time = 0 ms
Utilization = 0.00 %


---

## 📈 Observations

- FCFS results in poor load balancing.
- Random scheduling improves task distribution.
- Round Robin achieves the best resource utilization.
- All algorithms produce the same total number of prime numbers.
- Performance differences appear in execution efficiency and load balancing.

---

## 🎓 Academic Objectives Achieved

✔ Problem decomposition into independent Gridlets  
✔ Simulation of distributed Grid environment  
✔ Implementation of multiple scheduling strategies  
✔ Performance comparison using Makespan and Utilization  
✔ Experimental analysis of scheduling algorithms

---

## 🚀 Possible Improvements

- Add Min-Min and Max-Min algorithms
- Compare with sequential execution
- Calculate Speedup and Efficiency
- Generate graphical performance charts
- Export results to CSV or Excel

---

## ✅ Conclusion

This project successfully demonstrates how Grid Computing can accelerate CPU-intensive tasks by distributing computation across multiple resources.

Among the tested algorithms, **Round Robin provides the best load balancing and resource utilization**, while FCFS shows significant imbalance.

---

**Developed by:**  
Abdelhakim Berrim  
2025–2026