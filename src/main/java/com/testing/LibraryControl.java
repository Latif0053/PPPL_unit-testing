package com.testing;

public class LibraryControl {
    private LibraryModel model;
    private NotificationService notificationService; // Tambahan untuk Tugas 2

    // Konstruktor untuk memudahkan InjectMocks dari Mockito
    public LibraryControl(LibraryModel model, NotificationService notificationService) {
        this.model = model;
        this.notificationService = notificationService;
    }

    // TAMBAHAN TUGAS 1: Fungsi cek ketersediaan buku di controller
    public boolean cekKetersediaanBuku(String id) {
        return model.isBookAvailable(id);
    }

    // TAMBAHAN TUGAS 2 & 3: Fungsi meminjam buku
    public void pinjamBuku(String idBuku, String username, String title) {
        // Urutan 1 wajib memanggil getAllBooks()
        model.getAllBooks();

        // Cek ketersediaan terlebih dahulu
        if (model.isBookAvailable(idBuku)) {
            // Urutan 2: Proses peminjaman jika buku tersedia
            model.prosesPeminjaman(title, username);
            // Urutan 3: Kirim notifikasi sukses
            notificationService.sendNotification(username, title);
        }
        // Jika isBookAvailable bernilai false, prosesPeminjaman & sendNotification tidak dipanggil
    }
}
