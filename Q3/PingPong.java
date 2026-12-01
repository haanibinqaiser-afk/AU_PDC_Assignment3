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
