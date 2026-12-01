# AU_PDC_Assignment3

**Parallel and Distributed Computing Lab (CS-426L): Assignment 3**
MPJ Express in Java: debugging, cluster execution, point-to-point and collective communication

| | |
|---|---|
| **Student** | Haani Bin Qaiser (ID 247126) |
| **Semester / Section** | 5th Semester, BS-CYS-F24-B |
| **Instructor** | Mr. Qaiser Ali |
| **University** | Air University, Kharian Campus, Department of Computer Sciences |

This README gives the main explanation and key screenshots for each question. The full step-by-step write-up is in the Word/PDF documentation linked under every question and at the end.

## Contents
[Repository structure](#repository-structure) · [Q1](#question-1-ide-setup-debugger-plugin-and-debugging) · [Q2](#question-2-cluster-execution-device-drivers-native-compilation-and-daemons) · [Q3](#question-3-mpi-lifecycle-and-ping-pong) · [Q4](#question-4-scatter-and-gather) · [How to run](#how-to-compile-and-run) · [Final links](#final-links)

---

## Repository structure

Each question has its own folder containing **its report (Word and PDF, listed first), all of its step-by-step screenshots**, and the Java source for Q3 and Q4.

```
AU_PDC_Assignment3/
├── README.md
├── Report/                  complete report, all four questions (.docx and .pdf)
├── Q1/                      00_Q1_Report_247126 (.docx/.pdf) + Q1_001 ... Q1_052 screenshots
├── Q2/                      00_Q2_Report_247126 (.docx/.pdf) + Q2_001 ... Q2_073 screenshots
├── Q3/                      00_Q3_Report_247126 (.docx/.pdf) + PingPong.java + output screenshot
└── Q4/                      00_Q4_Report_247126 (.docx/.pdf) + ScatterGather.java + output screenshot
```

> **Screenshots** are stored in each question's own folder ([Q1](Q1), [Q2](Q2), [Q3](Q3), [Q4](Q4)), numbered in report order. This README embeds only the key ones.

---

## Question 1: IDE setup, debugger plugin and debugging

Set up **Eclipse with the MPJ Express Debugger plugin**, run a Java MPJ project in multicore mode and debug it with breakpoints.

- **Install:** extract MPJ Express to `C:\mpj-v0_44`, set `MPJ_HOME` and add its `bin` to `Path`; copy `MPJ_Express_Debugger.jar` into Eclipse's `plugins` and `dropins`; start Eclipse **as Administrator**. *Run → Run Configurations* must show **MPJExpress Application**.
- **Project:** Java project with `C:\mpj-v0_44\lib\mpj.jar` added as an external JAR; run configuration with `MPJ_HOME`, `-np 2` and the **multicore** device.
- **Local debugging:** add parameter `debug = 8000`, set a breakpoint and start *Debug As*. Both processes stop at the breakpoint as separate threads. **F5** Step Into, **F6** Step Over, **F7** Step Return, **F8** Resume.
- **Remote debugging:** multicore mode connects to a host and socket port (e.g. `localhost:8000`); distributed cluster mode needs the cluster setup (machines file, daemons) on every node, reachable and with identical class paths and working directories.
- **Working-directory errors:** running from a wrong directory fails (no `.class`/`machines` file); fix by changing to `C:\mpj-user`, recompiling and resetting the daemon state.

<p align="center"><img src="Q1/Q1_017_if_mpjexpress_application_option_appears_left.png" width="650"><br><sub><b>MPJExpress Application appears in Run Configurations: plugin installed</b></sub></p>

<p align="center"><img src="Q1/Q1_031_open_mpj_parameters_tab_set_parameters.png" width="650"><br><sub><b>MPJ Parameters: MPJ_HOME, process count and multicore device</b></sub></p>

<p align="center"><img src="Q1/Q1_038_mpj_express_runs_program_parallel_2.png" width="650"><br><sub><b>Debug view: each MPJ process is a suspended thread at the breakpoint</b></sub></p>

<p align="center"><img src="Q1/Q1_052_clean_reset_daemon_process_state_run.png" width="650"><br><sub><b>Working-directory error fixed: clean run from C:\mpj-user</b></sub></p>

📄 **Full Question 1 documentation:** [Word (.docx)](Q1/00_Q1_Report_247126.docx) · [PDF](Q1/00_Q1_Report_247126.pdf)

---

## Question 2: Cluster execution, device drivers, native compilation and daemons

Run MPJ Express in the **cluster configuration** with the three devices, build the native JNI library and manage the daemons.

| Device | How it works | Command |
|---|---|---|
| **niodev** | pure-Java NIO sockets (TCP) between all processes | `mpjrun.bat -np 2 -dev niodev HelloWorld` |
| **hybdev** | shared memory inside a node, niodev sockets between nodes | `mpjrun.bat -np 2 -dev hybdev HelloWorld` |
| **native** | JNI wrapper (`nativempjdev.dll`) over a native MPI such as MS-MPI | `mpjrun.bat -np 2 -dev native HelloWorld` |

- **`machines` file:** plain text, no extension, **one host name or IP per line** (here only `localhost`).
- **Daemons:** `mpjdaemon.bat -boot` (start), `-status` (check), `-halt` (stop); leftover Java processes are cleaned with `taskkill /F /IM java.exe` (Windows).
- **Native build (Visual Studio):** empty **DLL** project `nativempjdev` (Release, x64); include dirs = JDK `include`, `include\win32` and `$(MSMPI_INC)`; link `msmpi.lib` from `$(MSMPI_LIB64)`; add the `.h`/`.c` files from `%MPJ_HOME%\src\mpjdev\natmpjdev\lib`; build and copy `nativempjdev.dll` to `%MPJ_HOME%\lib`.
- **Extras:** JVM heap `-Xms512M -Xmx512M`, application arguments through `MPI.Init(args)`, and log levels (`mpjrun`, core library, daemons) switched on in `mpjexpress.conf` (`OFF` → `DEBUG`).

<p align="center"><img src="Q2/Q2_022_mpjdaemon_bat_status.png" width="650"><br><sub><b>Daemon booted and running</b></sub></p>

<p align="center"><img src="Q2/Q2_023_get_output.png" width="650"><br><sub><b>niodev run in the cluster configuration</b></sub></p>

<p align="center"><img src="Q2/Q2_025_get_output.png" width="650"><br><sub><b>hybdev run in the cluster configuration</b></sub></p>

<p align="center"><img src="Q2/Q2_051_creates_dynamic_library_nativempjdev_dll.png" width="650"><br><sub><b>nativempjdev.dll built in Visual Studio</b></sub></p>

<p align="center"><img src="Q2/Q2_054_get_output.png" width="650"><br><sub><b>Run with the native device</b></sub></p>

📄 **Full Question 2 documentation:** [Word (.docx)](Q2/00_Q2_Report_247126.docx) · [PDF](Q2/00_Q2_Report_247126.pdf)

---

## Question 3: MPI lifecycle and ping-pong

An MPI program has three stages: **initialise** (`MPI.Init`), **exchange data** (Send/Recv or collectives) and **exit cleanly** (`MPI.Finalize`). The six core routines are `Init`, `Size`, `Rank`, `Send`, `Recv` and `Finalize`. **Point-to-point** communication involves two processes; **collective** communication involves every process of a communicator. `MPI_COMM_WORLD` holds all processes, `MPI_COMM_SELF` only the caller, and `MPI_COMM_NULL` is an invalid handle.

**Ping-pong:** Process 0 starts a counter at 0 and sends it to Process 1, which adds 1 and sends it back. This repeats until the counter reaches **10**; Process 0 stops on receiving 10 and Process 1 stops right after sending it, so both finalize cleanly.

<details>
<summary><b>Source code: <a href="Q3/PingPong.java">Q3/PingPong.java</a></b></summary>

```java
import mpi.*;

public class PingPong {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        final int LIMIT = 10;
        int[] counter = new int[1];

        if (size != 2) {
            if (rank == 0)
                System.out.println("Run with exactly 2 processes (-np 2)");
            MPI.Finalize();
            return;
        }

        if (rank == 0) {
            counter[0] = 0;
            while (counter[0] < LIMIT) {
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 1, 0);
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 1, 1);
                System.out.println("Process 0 received counter = " + counter[0]);
            }
            System.out.println("Process 0: threshold " + LIMIT + " reached, finishing.");
        } else {
            while (true) {
                MPI.COMM_WORLD.Recv(counter, 0, 1, MPI.INT, 0, 0);
                counter[0]++;
                System.out.println("Process 1 incremented counter to " + counter[0]);
                MPI.COMM_WORLD.Send(counter, 0, 1, MPI.INT, 0, 1);
                if (counter[0] >= LIMIT) break;
            }
            System.out.println("Process 1: finishing.");
        }
        MPI.Finalize();
    }
}
```
</details>

<p align="center"><img src="Q3/Q3_001_program_was_compiled_javac_cp_mpj.png" width="700"><br><sub><b>Compile and run with 2 processes: the counter reaches 10</b></sub></p>

📄 **Full Question 3 documentation:** [Word (.docx)](Q3/00_Q3_Report_247126.docx) · [PDF](Q3/00_Q3_Report_247126.pdf)

---

## Question 4: Scatter and Gather

**Scatter** splits the root's array into equal consecutive segments, one per rank; **Gather** is the inverse and collects every rank's fragment into the root's buffer in rank order. Both take nine parameters: `sendbuf, sendoffset, sendcount, sendtype, recvbuf, recvoffset, recvcount, recvtype, root`.

**Program:** 4 processes, unit size 4. Process 0 fills 16 integers (1..16) and scatters four to each rank; every rank **doubles** its values; `Gather` collects them at Process 0, which prints `[2, 4, 6, ..., 32]`.

<details>
<summary><b>Source code: <a href="Q4/ScatterGather.java">Q4/ScatterGather.java</a></b></summary>

```java
import mpi.*;

public class ScatterGather {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        final int unitsize = 4;

        int[] sendbuf = new int[unitsize * size];   // 16 integers
        int[] recvbuf = new int[unitsize];          // each process's chunk
        int[] finalbuf = new int[unitsize * size];  // gathered result at root

        if (rank == 0) {
            for (int i = 0; i < sendbuf.length; i++)
                sendbuf[i] = i + 1;
            System.out.println("Root original array: " + java.util.Arrays.toString(sendbuf));
        }

        MPI.COMM_WORLD.Scatter(sendbuf, 0, unitsize, MPI.INT,
                               recvbuf, 0, unitsize, MPI.INT, 0);

        System.out.println("Rank " + rank + " received: " + java.util.Arrays.toString(recvbuf));
        for (int i = 0; i < unitsize; i++)
            recvbuf[i] *= 2;
        System.out.println("Rank " + rank + " doubled:  " + java.util.Arrays.toString(recvbuf));

        MPI.COMM_WORLD.Gather(recvbuf, 0, unitsize, MPI.INT,
                              finalbuf, 0, unitsize, MPI.INT, 0);

        if (rank == 0)
            System.out.println("Root gathered result: " + java.util.Arrays.toString(finalbuf));

        MPI.Finalize();
    }
}
```
</details>

<p align="center"><img src="Q4/Q4_001_program_was_compiled_javac_cp_mpj.png" width="700"><br><sub><b>Compile and run with 4 processes: gathered result at the root</b></sub></p>

📄 **Full Question 4 documentation:** [Word (.docx)](Q4/00_Q4_Report_247126.docx) · [PDF](Q4/00_Q4_Report_247126.pdf)

---

## How to compile and run

```bat
javac -cp .;%MPJ_HOME%/lib/mpj.jar PingPong.java
mpjrun.bat -np 2 PingPong

javac -cp .;%MPJ_HOME%/lib/mpj.jar ScatterGather.java
mpjrun.bat -np 4 ScatterGather
```

Environment: Windows, JDK 21, MPJ Express 0.44, Eclipse IDE with the MPJ Express Debugger plugin, Visual Studio and MS-MPI.

---

## Final links

**Complete report:** [Word (.docx)](Report/247126-A%233%20BSCYS-F24B.docx) · [PDF](Report/247126-A%233%20BSCYS-F24B.pdf)

| Question | Word | PDF | Screenshots | Code |
|---|---|---|---|---|
| Q1 | [docx](Q1/00_Q1_Report_247126.docx) | [pdf](Q1/00_Q1_Report_247126.pdf) | [Q1/](Q1) | n/a |
| Q2 | [docx](Q2/00_Q2_Report_247126.docx) | [pdf](Q2/00_Q2_Report_247126.pdf) | [Q2/](Q2) | n/a |
| Q3 | [docx](Q3/00_Q3_Report_247126.docx) | [pdf](Q3/00_Q3_Report_247126.pdf) | [Q3/](Q3) | [PingPong.java](Q3/PingPong.java) |
| Q4 | [docx](Q4/00_Q4_Report_247126.docx) | [pdf](Q4/00_Q4_Report_247126.pdf) | [Q4/](Q4) | [ScatterGather.java](Q4/ScatterGather.java) |

Repository: https://github.com/haanibinqaiser-afk/AU_PDC_Assignment3
