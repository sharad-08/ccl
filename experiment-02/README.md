# Experiment 2 — Install GCC and Run C Programs

## 2.1 Aim

Install the GNU C compiler in Ubuntu and run programs for factorial, even or odd, and addition.

## 2.2 Requirements

Ubuntu VM, internet access, `sudo` permission, and Nano.

## 2.3 Theory

GCC compiles C source code into an executable. `-Wall` enables common warnings, and `-o` names the executable.

| Term | Simple meaning |
|---|---|
| APT | Ubuntu’s package manager. |
| GCC | The compiler used to build C executables. |
| Source file | A file such as `fact.c` that contains C code. |
| Executable | The file produced by GCC and run with `./`. |

## 2.4 Procedure

1. **Install GCC.** Install the compiler using `sudo apt update` and `sudo apt install build-essential`.
2. **Check the installation.** Run `gcc --version` to check the installation.
3. **Edit a C file in Nano.** Open a source file using `nano fact.c`. Save with **Ctrl + O**, then **Enter**, and exit with **Ctrl + X**.
4. **Compile and run each program.** Run the following commands from the folder that contains the `.c` files. Enter the sample inputs when the programs wait for input.

   Source files: [fact.c](fact.c), [evenodd.c](evenodd.c), and [add.c](add.c).

   ```bash
   gcc -Wall -o fact fact.c
   ./fact
   gcc -Wall -o evenodd evenodd.c
   ./evenodd
   gcc -Wall -o add add.c
   ./add
   ```

## 2.5 Expected Output

| Program | Input | Output |
|---|---|---|
| Factorial | `3` | `6` |
| Even or odd | `7` | `Odd` |
| Addition | `65 23` | `88` |

## 2.6 Result

After completing the experiment, record your actual result. Example:

> The three C programs were compiled and run in the Ubuntu VM.

## 2.7 Precautions

Use the exact filename and enter a value from 0 through 20 for the factorial program.
