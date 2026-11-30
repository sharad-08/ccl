# Experiment 2 — Install GCC and Run C Programs

## 2.1 Aim

Install the GNU C compiler in Ubuntu and run programs for factorial, even or odd, and addition.

## 2.2 Requirements

Ubuntu VM, internet access, `sudo` permission, and Nano.

## 2.3 Theory

GCC compiles C source code into an executable. `-Wall` enables common warnings, and `-o` names the executable.

## 2.4 Procedure

1. Install the compiler using `sudo apt update` and `sudo apt install build-essential`.
2. Run `gcc --version` to check the installation.
3. Open a source file using `nano fact.c`. Save with **Ctrl + O**, then **Enter**, and exit with **Ctrl + X**.

## 2.5 Commands and Source Code

Source files: [fact.c](fact.c), [evenodd.c](evenodd.c), and [add.c](add.c).

```bash
gcc -Wall -o fact fact.c
./fact
gcc -Wall -o evenodd evenodd.c
./evenodd
gcc -Wall -o add add.c
./add
```

## 2.6 Expected Output

| Program | Input | Output |
|---|---|---|
| Factorial | `3` | `6` |
| Even or odd | `7` | `Odd` |
| Addition | `65 23` | `88` |

## 2.7 Result

After completing the experiment, record your actual result. Example:

> The three C programs were compiled and run in the Ubuntu VM.

## 2.8 Precautions

Use the exact filename and enter a value from 0 through 20 for the factorial program.
