package Bab8_Interface.tugas;

public interface DapatDiatur {
    void aturNilai(int nilai);

    int getNilai();

    default void reset() {
        aturNilai(0);
    }
}

