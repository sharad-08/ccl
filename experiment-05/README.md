# Experiment 5 — Simulate Cloud Scheduling Using CloudSim

## 5.1 Aim

Simulate five cloudlets on one VM and compare Shortest Job First (SJF) with First Come, First Served (FCFS).

## 5.2 Requirements

JDK 8 or later, Eclipse, CloudSim 3.0.3, and the Commons Math JAR.

## 5.3 Theory

A datacenter contains hosts. A broker submits tasks called cloudlets to a VM. SJF runs the shortest waiting task first. A space-shared scheduler lets these tasks run one at a time on the single-CPU VM.

## 5.4 Procedure

1. Add the CloudSim and Commons Math JARs to the Eclipse project’s build path.
2. Copy `com/sjfs/SJF_Example.java` into the matching package under the Java source folder.
3. Run the class as a **Java Application** and record the start and finish times.
4. Remove or comment out the sorting block and run again to compare with FCFS.

## 5.5 Commands and Source Code

[Complete Java program](com/sjfs/SJF_Example.java) · [Supplied lab manual](manual.txt)

The program initializes CloudSim, creates a datacenter and broker, sorts tasks by length, and submits them to the VM.

## 5.6 Expected Output

| Policy | Cloudlet order |
|---|---|
| SJF | `1 → 3 → 2 → 0 → 4` |
| FCFS | `0 → 1 → 2 → 3 → 4` |

At 1,000 MIPS, the 10,000 MI task needs about 10 simulated seconds, excluding delays.

## 5.7 Result

After completing the experiment, record your actual result. Example:

> The simulation showed that SJF executes the shortest cloudlet first.

## 5.8 Precautions

Initialize CloudSim before creating entities. Use unique task IDs and record the times from your own run.
