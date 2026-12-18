package id.ac.upb.asetpinjam.exception;

/** Minggu 9: perpindahan status peminjaman tidak sah. Pesan harus menyebut status asal dan tujuan. */
public class StatusTidakSahException extends AsetPinjamException {

    public StatusTidakSahException(Object statusAsal, Object statusTujuan) {
        super("Perpindahan status dari " + statusAsal + " ke " + statusTujuan + " tidak sah.");
    }
}
