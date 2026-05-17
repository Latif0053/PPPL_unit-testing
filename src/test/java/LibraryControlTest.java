import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.InOrder;
import org.mockito.junit.jupiter.MockitoExtension;
import com.testing.LibraryModel;
import com.testing.LibraryControl;
import com.testing.NotificationService;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Menggunakan MockitoExtension seperti slide 8
public class LibraryControlTest {

    @Mock
    private LibraryModel bookModel; // Objek tiruan untuk model

    @Mock
    private NotificationService notificationService; // Objek tiruan untuk notifikasi

    @InjectMocks
    private LibraryControl control; // Otomatis menyuntikkan bookModel & notificationService ke sini

    // ==========================================
    // TUGAS 1: Test Method Cek Ketersediaan Buku
    // ==========================================
    @Test
    public void testCekKetersediaanBuku_HarusMengembalikanTrue() {
        // 1. Stubbing: Kita paksa bookModel mengembalikan true jika ID "B-001" dicek
        when(bookModel.isBookAvailable("B-001")).thenReturn(true);

        // 2. Execution: Jalankan method yang ada di controller
        boolean hasil = control.cekKetersediaanBuku("B-001");

        // 3. Assertion: Pastikan hasilnya bernilai true
        assertTrue(hasil);

        // Verifikasi bahwa method di model memang benar-benar dipanggil 1 kali
        verify(bookModel, times(1)).isBookAvailable("B-001");
    }

    // =========================================================================
    // TUGAS 2 (Skenario 1) & TUGAS 3: Buku Tersedia, Pinjam Berhasil & Urutan Sesuai
    // =========================================================================
    @Test
    public void testPinjamBuku_JikaTersedia_MakaProsesPeminjamanDanNotifikasiDipanggilSesuaiUrutan() {
        String idBuku = "B-001";
        String username = "budi";
        String title = "Belajar Java";

        // Stubbing: Buku diset "Tersedia" (true)
        when(bookModel.isBookAvailable(idBuku)).thenReturn(true);

        // Execution: Jalankan fungsi pinjam buku di controller
        control.pinjamBuku(idBuku, username, title);

        // TUGAS 2: Verifikasi bahwa fungsi peminjaman buku BERHASIL dipanggil
        verify(bookModel, times(1)).prosesPeminjaman(title, username);
        verify(notificationService, times(1)).sendNotification(username, title);

        // TUGAS 3: Verifikasi Urutan Pemanggilan menggunakan InOrder
        InOrder urutanPengecekan = inOrder(bookModel, notificationService);

        urutanPengecekan.verify(bookModel).getAllBooks();                     // Urutan 1
        urutanPengecekan.verify(bookModel).prosesPeminjaman(title, username); // Urutan 2
        urutanPengecekan.verify(notificationService).sendNotification(username, title); // Urutan 3
    }

    // =========================================================================
    // TUGAS 2 (Skenario 2): Buku Sedang Dipinjam, Fungsi Peminjaman TIDAK Boleh Dipanggil
    // =========================================================================
    @Test
    public void testPinjamBuku_JikaSedangDipinjam_MakaFungsiPeminjamanTidakAkanDipanggil() {
        String idBuku = "B-002";
        String username = "ani";
        String title = "Struktur Data";

        // Stubbing: Buku diset "Tidak Tersedia / Sedang Dipinjam" (false)
        when(bookModel.isBookAvailable(idBuku)).thenReturn(false);

        // Execution: Jalankan fungsi pinjam buku di controller
        control.pinjamBuku(idBuku, username, title);

        // TUGAS 2 (Skenario 2): Verifikasi bahwa fungsi peminjaman TIDAK PERNAH dipanggil (never())
        verify(bookModel, never()).prosesPeminjaman(anyString(), anyString());

        // Verifikasi juga bahwa notifikasi tidak pernah dikirim jika gagal pinjam
        verify(notificationService, never()).sendNotification(anyString(), anyString());
    }
}