# AU_PDC_Assignment3

**Parallel and Distributed Computing Lab (CS-426L): Assignment 3**
MPJ Express in Java: debugging, cluster execution, point-to-point and collective communication

| | |
|---|---|
| **Student** | Haani Bin Qaiser |
| **Student ID** | 247126 |
| **Semester / Section** | 5th Semester, BS-CYS-F24-B |
| **Instructor** | Mr. Qaiser Ali |
| **University** | Air University, Kharian Campus, Department of Computer Sciences |
| **Repository** | https://github.com/haanibinqaiser-afk/AU_PDC_Assignment3 |

---

## Contents
1. [Repository structure](#repository-structure)
2. [Quick links](#quick-links)
3. [Question 1: IDE setup, debugger plugin and debugging workflows](#question-1-ide-setup-debugger-plugin-and-multicoreremote-debugging)
4. [Question 2: Cluster execution, device drivers, native compilation and daemons](#question-2-cluster-execution-device-drivers-native-compilation-and-daemon-administration)
5. [Question 3: MPI lifecycle, communicators and ping-pong](#question-3-mpi-lifecycle-communicators-and-ping-pong-messaging)
6. [Question 4: Scatter and Gather](#question-4-collective-communication-with-scatter-and-gather)
7. [How to compile and run](#how-to-compile-and-run)
8. [Environment](#environment)
9. [Final links](#final-links)

---

## Repository structure

Every question has its own folder. Each folder holds that question's **report (Word and PDF, listed first)**, all of its **step-by-step screenshots**, and, for Q3 and Q4, the **Java source file**.

```
AU_PDC_Assignment3/
├── README.md
├── Report/                         complete assignment report (all four questions)
│   ├── 247126-A#3 BSCYS-F24B.docx
│   └── 247126-A#3 BSCYS-F24B.pdf
├── Q1/                             MPJ Express Debugger in Eclipse
│   ├── 00_Q1_Report_247126.docx / .pdf
│   └── Q1_001 ... Q1_052           52 numbered screenshots
├── Q2/                             Cluster, devices, native build, daemons, logging
│   ├── 00_Q2_Report_247126.docx / .pdf
│   └── Q2_001 ... Q2_073           73 numbered screenshots
├── Q3/                             Ping-pong (point-to-point)
│   ├── 00_Q3_Report_247126.docx / .pdf
│   ├── PingPong.java
│   └── Q3_001 ...                  output screenshot
└── Q4/                             Scatter and Gather (collective)
    ├── 00_Q4_Report_247126.docx / .pdf
    ├── ScatterGather.java
    └── Q4_001 ...                  output screenshot
```

> **Screenshots:** the screenshots for each question are inside that question's own folder (`Q1/`, `Q2/`, `Q3/`, `Q4/`), numbered in the order they appear in the report (for example `Q2_021_mpjdaemon_bat_boot.png`). This README embeds the key ones; the folders contain the complete sets.

## Quick links

| | Word | PDF | Code |
|---|---|---|---|
| **Complete report** | [docx](Report/247126-A%233%20BSCYS-F24B.docx) | [pdf](Report/247126-A%233%20BSCYS-F24B.pdf) | |
| **Question 1** | [docx](Q1/00_Q1_Report_247126.docx) | [pdf](Q1/00_Q1_Report_247126.pdf) | (Eclipse project, screenshots in [Q1/](Q1)) |
| **Question 2** | [docx](Q2/00_Q2_Report_247126.docx) | [pdf](Q2/00_Q2_Report_247126.pdf) | (commands, screenshots in [Q2/](Q2)) |
| **Question 3** | [docx](Q3/00_Q3_Report_247126.docx) | [pdf](Q3/00_Q3_Report_247126.pdf) | [PingPong.java](Q3/PingPong.java) |
| **Question 4** | [docx](Q4/00_Q4_Report_247126.docx) | [pdf](Q4/00_Q4_Report_247126.pdf) | [ScatterGather.java](Q4/ScatterGather.java) |

---
## Question 1: IDE setup, debugger plugin and multicore/remote debugging

**Goal:** set up Eclipse with the MPJ Express Debugger plugin, create a Java project that uses `mpj.jar`, run it in multicore mode, and debug it locally and remotely.

### 1.1 Prerequisites and installation
- Install **Eclipse IDE for Java Developers** and a **JDK**, and make sure Java's `bin` folder is on the system `Path` (`java -version`, `javac -version`).
- Download MPJ Express and the MPJ Express Debugger plugin, extract MPJ Express to `C:\mpj-v0_44\`, set the **`MPJ_HOME`** environment variable and add `%MPJ_HOME%\bin` to `Path`.
- Copy `MPJ_Express_Debugger.jar` into Eclipse's **`plugins`** and **`dropins`** folders, then start Eclipse **as Administrator**.
- Verify the install: **Run → Run Configurations** must list **MPJExpress Application**.

<p align="center"><img src="Q1/Q1_003_if_both_commands_display_version_details.png" width="600"><br><sub><b>Java installed (java -version / javac -version)</b></sub></p>
<p align="center"><img src="Q1/Q1_010_copy_path_directory_add_environment_variables.png" width="700"><br><sub><b>MPJ_HOME environment variable</b></sub></p>
<p align="center"><img src="Q1/Q1_013_copy_file_into_eclipse_s_plugins.png" width="700"><br><sub><b>Debugger JAR copied into the Eclipse plugins folder</b></sub></p>
<p align="center"><img src="Q1/Q1_017_if_mpjexpress_application_option_appears_left.png" width="700"><br><sub><b>"MPJExpress Application" appears in Run Configurations: plugin installed</b></sub></p>
### 1.2 Project and multicore run configuration
Create a Java project (no `module-info.java`), add **`C:\mpj-v0_44\lib\mpj.jar`** as an external JAR, add class `HelloWorld`, then create an **MPJExpress Application** run configuration. In the **MPJ Parameters** tab: set `MPJ_HOME`, the number of processes (`-np 2`) and use the **multicore** device.

<p align="center"><img src="Q1/Q1_022_jar_file_path_c_mpj_v0.png" width="700"><br><sub><b>mpj.jar added as an external library</b></sub></p>
<p align="center"><img src="Q1/Q1_031_open_mpj_parameters_tab_set_parameters.png" width="700"><br><sub><b>MPJ Parameters tab: MPJ_HOME, process count and multicore device</b></sub></p>
<p align="center"><img src="Q1/Q1_032_apply_run_multicore_output_program_appears.png" width="700"><br><sub><b>Multicore run: output of two ranks in the Console</b></sub></p>
### 1.3 Local debugging with breakpoints
Add the parameter **`debug = 8000`** under *MPJ Parameters → Add*, place a breakpoint (for example on `int me = MPI.COMM_WORLD.Rank();`) and launch with **Debug As → Debug Configurations**. Both processes stop at the breakpoint; in the **Debug perspective** each rank appears as its own suspended thread.

| Control | Key | Effect |
|---|---|---|
| **Step Into** | F5 | enter the method on the current line |
| **Step Over** | F6 | run the current line and stop at the next one |
| **Step Return** | F7 | finish the current method and return to the caller |
| **Resume** | F8 | continue until the next breakpoint / end |

<p align="center"><img src="Q1/Q1_036_open_mpj_parameters_tab_add_set.png" width="700"><br><sub><b>Debug port parameter (8000) added</b></sub></p>
<p align="center"><img src="Q1/Q1_038_mpj_express_runs_program_parallel_2.png" width="700"><br><sub><b>Debug view: each MPJ process is a suspended thread</b></sub></p>
<p align="center"><img src="Q1/Q1_040_program_stopped_twice_at_breakpoint_once.png" width="700"><br><sub><b>Execution stops once per process at the breakpoint</b></sub></p>
<p align="center"><img src="Q1/Q1_046_step_return_f7_runs_rest_current.png" width="700"><br><sub><b>Stepping through the code (Step Into / Over / Return)</b></sub></p>
### 1.4 Remote debugging: multicore vs distributed cluster
| | Multicore mode | Distributed cluster mode |
|---|---|---|
| Processes | threads inside one JVM on one machine | processes on several networked machines |
| Debug connection | host + socket port (e.g. `localhost:8000`) | uses the cluster setup (machines file, daemons) on every node |
| Setup effort | simple: one host and one port | all nodes must be reachable, with identical class paths and working directories |

### 1.5 Working-directory errors during cluster execution
Running `HelloWorld` from a wrong directory (`C:\wrong-directory`) fails because the `.class` file and the `machines` file are not there. The fix: change into `C:\mpj-user`, recompile, reset the daemon state and run again.

<p align="center"><img src="Q1/Q1_049_try_running_helloworld_wrong_directory.png" width="700"><br><sub><b>Failure when running from the wrong directory</b></sub></p>
<p align="center"><img src="Q1/Q1_052_clean_reset_daemon_process_state_run.png" width="700"><br><sub><b>Fixed: correct directory, fresh compile, clean daemon state</b></sub></p>

**Question 1 report:** [Word (.docx)](Q1/00_Q1_Report_247126.docx) · [PDF](Q1/00_Q1_Report_247126.pdf)

---

## Question 2: Cluster execution, device drivers, native compilation and daemon administration

**Goal:** run MPJ Express in multicore and cluster configurations, compare the communication devices, build the native JNI library, manage the daemons and use the logging facilities.

### 2.1 Multicore run (baseline)
Working directory `C:\mpj-user`, program `HelloWorld.java`, compile with `javac -cp .;%MPJ_HOME%/lib/mpj.jar HelloWorld.java` and run `mpjrun.bat -np 2 HelloWorld`.

<p align="center"><img src="Q2/Q2_009_can_verify_installation_mpj_express_application.png" width="600"><br><sub><b>MPJ_HOME verified with echo %MPJ_HOME%</b></sub></p>
<p align="center"><img src="Q2/Q2_015_compile_code_file_using_mpj_jar.png" width="700"><br><sub><b>Compiling HelloWorld against mpj.jar</b></sub></p>
<p align="center"><img src="Q2/Q2_017_get_output.png" width="700"><br><sub><b>Multicore output of two ranks</b></sub></p>
### 2.2 Communication devices: niodev vs hybdev vs native
| | **niodev** (Java NIO) | **hybdev** (hybrid) | **native** (native MPI) |
|---|---|---|---|
| Mechanism | pure-Java non-blocking sockets (TCP) between every pair of processes | shared memory between processes on the same node, niodev sockets between nodes | JNI wrapper (`nativempjdev.dll`) that calls an installed MPI library such as MS-MPI |
| Best for | any cluster, fully portable | clusters of multicore nodes | systems with a native MPI stack / fast interconnect |
| Daemons needed | yes | yes | no (started via `mpiexec`) |
| Run command | `mpjrun.bat -np 2 -dev niodev HelloWorld` | `mpjrun.bat -np 2 -dev hybdev HelloWorld` | `mpjrun.bat -np 2 -dev native HelloWorld` |

### 2.3 The `machines` file and daemon administration
The **`machines`** file is a plain text file (no extension) in the working directory. It lists **one host name or IP address per line**, one for each node that takes part in the run. On this single PC it contains only `localhost`.

| Task | Command | Purpose |
|---|---|---|
| Boot | `mpjdaemon.bat -boot` | start the daemon on the node |
| Status | `mpjdaemon.bat -status` | check that the daemon is running |
| Clean | `taskkill /F /IM java.exe` (Windows) | remove leftover MPJ/Java processes after an interrupted run |
| Halt | `mpjdaemon.bat -halt` | stop the daemon |

<p align="center"><img src="Q2/Q2_020_open_text_editor_write_localhost_save.png" width="700"><br><sub><b>machines file containing localhost</b></sub></p>
<p align="center"><img src="Q2/Q2_021_mpjdaemon_bat_boot.png" width="700"><br><sub><b>Daemon booted</b></sub></p>
<p align="center"><img src="Q2/Q2_022_mpjdaemon_bat_status.png" width="700"><br><sub><b>Daemon status: running</b></sub></p>
<p align="center"><img src="Q2/Q2_023_get_output.png" width="700"><br><sub><b>niodev run in the cluster configuration</b></sub></p>
<p align="center"><img src="Q2/Q2_025_get_output.png" width="700"><br><sub><b>hybdev run in the cluster configuration</b></sub></p>
<p align="center"><img src="Q2/Q2_026_mpjdaemon_bat_halt.png" width="700"><br><sub><b>Daemon halted</b></sub></p>
<p align="center"><img src="Q2/Q2_027_cleaning_leftover_processes_if_run_interrupted.png" width="700"><br><sub><b>Cleaning leftover processes</b></sub></p>
### 2.4 Native device: compiling `nativempjdev.dll` in Visual Studio
1. Install **MS-MPI** (`msmpisetup.exe` and `msmpisdk.msi`) and verify with `mpiexec`.
2. In Visual Studio create a **Windows Desktop Wizard** project named `nativempjdev`: application type **DLL**, **Empty project**, configuration **Release**, platform **x64**.
3. *VC++ Directories → Include Directories*: the JDK `include` and `include\win32` folders and `$(MSMPI_INC)`.
4. *Linker → General → Additional Library Directories*: `$(MSMPI_LIB64)`; *Linker → Input*: add `msmpi.lib`.
5. Add the header (`*.h`) and source (`*.c`) files from `%MPJ_HOME%\src\mpjdev\natmpjdev\lib`.
6. **Build**, then copy `x64\Release\nativempjdev.dll` into `%MPJ_HOME%\lib`.
7. Run `mpjrun.bat -np 2 -dev native HelloWorld`.

<p align="center"><img src="Q2/Q2_032_verify_installation_running_mpiexec_terminal.png" width="700"><br><sub><b>MS-MPI installation verified</b></sub></p>
<p align="center"><img src="Q2/Q2_038_step_3_set_configuration_release_platform.png" width="700"><br><sub><b>Release / x64 configuration</b></sub></p>
<p align="center"><img src="Q2/Q2_040_msmpi_inc.png" width="700"><br><sub><b>Include directories (Java and MS-MPI)</b></sub></p>
<p align="center"><img src="Q2/Q2_043_step_6_linker_input_add_msmpi.png" width="700"><br><sub><b>Linker input: msmpi.lib</b></sub></p>
<p align="center"><img src="Q2/Q2_051_creates_dynamic_library_nativempjdev_dll.png" width="700"><br><sub><b>Build succeeded: nativempjdev.dll created</b></sub></p>
<p align="center"><img src="Q2/Q2_053_step_11_paste_nativempjdev_dll_into.png" width="700"><br><sub><b>DLL copied into %MPJ_HOME%\lib</b></sub></p>
<p align="center"><img src="Q2/Q2_054_get_output.png" width="700"><br><sub><b>Run with the native device</b></sub></p>
### 2.5 JVM memory arguments, application arguments and log levels
- **JVM heap:** `mpjrun.bat -np 2 -Xms512M -Xmx512M HelloWorld`
- **Application arguments:** `MPI.Init(args)` returns the application arguments, so `mpjrun.bat -np 2 ArgsDemo a b c` prints `a b c` on every rank.
- **Logging** is switched on in `%MPJ_HOME%\conf\mpjexpress.conf` by changing `OFF` to `DEBUG`:

| Level | Property | Output |
|---|---|---|
| `mpjrun` script | `mpjexpress.mpjrun.loglevel` | `mpjrun.log` in the working directory |
| Core library | `mpjexpress.mpi.loglevel` | `[user]-mpj-0.log`, `[user]-mpj-1.log` in `%MPJ_HOME%\logs` |
| Daemons | `mpjexpress.mpjdaemon.loglevel` | `daemon-[machine].log` in `%MPJ_HOME%\logs` |

Set all three back to `OFF` afterwards, because logging slows execution.

<p align="center"><img src="Q2/Q2_056_mpjrun_bat_np_2_xms512m_xmx512m.png" width="700"><br><sub><b>JVM heap arguments</b></sub></p>
<p align="center"><img src="Q2/Q2_058_get_output.png" width="700"><br><sub><b>Application arguments received on every rank</b></sub></p>
<p align="center"><img src="Q2/Q2_060_mpjexpress_conf_change_value_mpjexpress_mpjrun.png" width="700"><br><sub><b>mpjrun logging switched on</b></sub></p>
<p align="center"><img src="Q2/Q2_062_log_file_named_mpjrun_log_be.png" width="700"><br><sub><b>mpjrun.log created</b></sub></p>
<p align="center"><img src="Q2/Q2_066_since_there_are_two_processes_two.png" width="700"><br><sub><b>Per-process core library logs</b></sub></p>
<p align="center"><img src="Q2/Q2_071_daemon_log_file_named_daemon_machine.png" width="700"><br><sub><b>Daemon log file</b></sub></p>
<p align="center"><img src="Q2/Q2_073_after_debugging_set_all_three_values.png" width="700"><br><sub><b>Log levels set back to OFF</b></sub></p>

**Question 2 report:** [Word (.docx)](Q2/00_Q2_Report_247126.docx) · [PDF](Q2/00_Q2_Report_247126.pdf)

---

## Question 3: MPI lifecycle, communicators and ping-pong messaging

### 3.1 Concepts
**Lifecycle (3 stages):** initialise (`MPI.Init`) → exchange data (Send/Recv or collectives) → exit cleanly (`MPI.Finalize`).

| Routine | MPJ Express call | Role |
|---|---|---|
| `MPI_INIT` | `MPI.Init(args)` | starts the MPI environment (first MPI call) |
| `MPI_COMM_SIZE` | `MPI.COMM_WORLD.Size()` | number of processes in the communicator |
| `MPI_COMM_RANK` | `MPI.COMM_WORLD.Rank()` | ID (0 .. size-1) of the calling process |
| `MPI_SEND` | `MPI.COMM_WORLD.Send(buf, offset, count, type, dest, tag)` | send a message to one process |
| `MPI_RECV` | `MPI.COMM_WORLD.Recv(buf, offset, count, type, source, tag)` | blocking receive of a matching message |
| `MPI_FINALIZE` | `MPI.Finalize()` | shut MPI down cleanly |

**Point-to-point** communication involves exactly two processes (Send/Recv); **collective** communication involves every process of a communicator (Bcast, Scatter, Gather, Reduce, Barrier).

**Predefined communicators:** `MPI_COMM_WORLD` (all processes), `MPI_COMM_SELF` (only the calling process), `MPI_COMM_NULL` (invalid handle: no communication possible).

### 3.2 Ping-pong design
Two processes. **Process 0** starts a counter at 0 and sends it to **Process 1**, which receives it, adds 1 and sends it back. Process 0 repeats until the counter reaches **10**. Process 0 stops when it receives 10; Process 1 leaves its loop right after sending 10 back, so both reach `MPI.Finalize()` and neither stays blocked. The program checks that exactly 2 processes were started.

<details>
<summary><b>Source code: <a href="Q3/PingPong.java">Q3/PingPong.java</a></b> (click to expand)</summary>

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

### 3.3 Output
<p align="center"><img src="Q3/Q3_001_program_was_compiled_javac_cp_mpj.png" width="750"><br><sub><b>Compile and run of PingPong with 2 processes (counter reaches 10)</b></sub></p>
**Question 3 report:** [Word (.docx)](Q3/00_Q3_Report_247126.docx) · [PDF](Q3/00_Q3_Report_247126.pdf)

---

## Question 4: Collective communication with Scatter and Gather

### 4.1 Mechanics
- **Scatter** cuts the root's send buffer into equal consecutive segments and gives segment *i* to rank *i* (the root included).
- **Gather** is the inverse: every rank's fragment is placed into the root's receive buffer in rank order.

Both `MPI.COMM_WORLD.Scatter()` and `MPI.COMM_WORLD.Gather()` take the same nine parameters:

| Parameter | Meaning |
|---|---|
| `sendbuf` | array holding the data to send (significant at the root for Scatter) |
| `sendoffset` | start index in `sendbuf` |
| `sendcount` | number of elements sent **to each** process |
| `sendtype` | data type of the sent elements (`MPI.INT`) |
| `recvbuf` | array that receives the data (significant at the root for Gather) |
| `recvoffset` | start index in `recvbuf` |
| `recvcount` | number of elements received **from each** process |
| `recvtype` | data type of the received elements |
| `root` | rank of the root process (0) |

### 4.2 Program design
Four processes, unit size 4. Process 0 fills an array of **16 integers** (1..16) and scatters four to every rank. Each rank **doubles** its four values locally, then `Gather` collects them into a new 16-element buffer at Process 0, which prints `[2, 4, 6, ..., 32]`.

<details>
<summary><b>Source code: <a href="Q4/ScatterGather.java">Q4/ScatterGather.java</a></b> (click to expand)</summary>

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

### 4.3 Output
<p align="center"><img src="Q4/Q4_001_program_was_compiled_javac_cp_mpj.png" width="750"><br><sub><b>Compile and run of ScatterGather with 4 processes</b></sub></p>
**Question 4 report:** [Word (.docx)](Q4/00_Q4_Report_247126.docx) · [PDF](Q4/00_Q4_Report_247126.pdf)

---

## How to compile and run

```bat
:: from the folder containing the .java file (Windows, MPJ Express 0.44, MPJ_HOME set)
javac -cp .;%MPJ_HOME%/lib/mpj.jar PingPong.java
mpjrun.bat -np 2 PingPong

javac -cp .;%MPJ_HOME%/lib/mpj.jar ScatterGather.java
mpjrun.bat -np 4 ScatterGather
```

Output lines from different ranks may interleave because the processes run concurrently.

## Environment
- Windows 11, JDK 21, MPJ Express **0.44**, MPJ Express Debugger plugin 1.0.0
- Eclipse IDE for Java Developers, Visual Studio (Windows Desktop Wizard, x64 Release), Microsoft MPI (MS-MPI)

## Repository history
The history follows the work: screenshots were added step by step per question, the two Java programs were built up in small commits, and the Word/PDF reports were added in stages (Start → Q1 → Q2 → Q3 → complete).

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
