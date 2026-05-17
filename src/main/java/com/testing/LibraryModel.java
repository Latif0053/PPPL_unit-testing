package com.testing;

import java.util.List;

public class LibraryModel {
    public List<Book> getAllBooks() {
        return null; // Bawaan slide
    }

    // TAMBAHAN TUGAS 1: Cek ketersediaan berdasarkan ID
    public boolean isBookAvailable(String id) {
        return false;
    }

    // TAMBAHAN TUGAS 2 & 3: Proses peminjaman
    public void prosesPeminjaman(String title, String username) {
        // Kosongkan saja karena akan di-mock atau di-verify
    }
}
