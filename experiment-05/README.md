# Experiment 5 — Simulate Cloud Scheduling Using CloudSim

## 5.1 Aim

Simulate five cloudlets on one VM and compare Shortest Job First (SJF) with First Come, First Served (FCFS).

## 5.2 Requirements

JDK 8 or later, Eclipse, CloudSim 3.0.3, and the Commons Math JAR.

## 5.3 Theory

A datacenter contains hosts. A broker submits tasks called cloudlets to a VM. SJF runs the shortest waiting task first. A space-shared scheduler lets these tasks run one at a time on the single-CPU VM.

| Term | Simple meaning |
|---|---|
| Datacenter | Contains physical hosts and provides computing resources. |
| Broker | Submits VMs and cloudlets. |
| Cloudlet | A task whose size is measured in million instructions (MI). |
| MIPS | Millions of instructions per second, a measure of VM speed. |
| Space-shared scheduler | Queues tasks on the lab’s single-CPU VM. |

## 5.4 Procedure

1. **Add the CloudSim libraries.** Add the CloudSim and Commons Math JARs to the Eclipse project’s build path.
2. **Import the Java class.** Copy `com/sjfs/SJF_Example.java` into the matching package under the Java source folder.
3. **Run the SJF simulation.** Run the class as a **Java Application** and record the start and finish times.
4. **Compare with FCFS.** Remove or comment out the sorting block and run again to compare with FCFS.
5. **Review the scheduling code.** Sorting the cloudlets by length before submission implements SJF for this batch.

   [Complete Java program](com/sjfs/SJF_Example.java) · [Supplied lab manual](manual.txt)

   The program initializes CloudSim, creates a datacenter and broker, sorts tasks by length, and submits them to the VM.

## 5.5 Expected Output

| Policy | Cloudlet order |
|---|---|
| SJF | `1 → 3 → 2 → 0 → 4` |
| FCFS | `0 → 1 → 2 → 3 → 4` |

At 1,000 MIPS, the 10,000 MI task needs about 10 simulated seconds, excluding delays.

## 5.6 Result

After completing the experiment, record your actual result. Example:

> The simulation showed that SJF executes the shortest cloudlet first.

## 5.7 Precautions

Initialize CloudSim before creating entities. Use unique task IDs and record the times from your own run.
