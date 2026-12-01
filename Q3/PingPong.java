import mpi.*;

public class PingPong {
    public static void main(String[] args) throws Exception {
        MPI.Init(args);
        int rank = MPI.COMM_WORLD.Rank();
        int size = MPI.COMM_WORLD.Size();
        final int LIMIT = 10;
        int[] counter = new int[1];

        if (size != 2) {
        }
    }
}
