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
