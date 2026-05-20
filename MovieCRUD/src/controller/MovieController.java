package controller;

import model.MovieDAO;
import model.MovieDAOInterface;
import model.MovieModel;
import view.MovieView;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class MovieController {

    private final MovieView         view;
    private final MovieDAOInterface dao;
    private       List<MovieModel>  dataList;

    public MovieController(MovieView view) {
        this.view = view;
        this.dao  = new MovieDAO();
        attachListeners();
        loadTable();
    }

    /* ------------------------------------------------------------------ */
    /*  Pasang semua listener                                               */
    /* ------------------------------------------------------------------ */
    private void attachListeners() {
        view.addTambahListener(e -> handleTambah());
        view.addUpdateListener(e -> handleUpdate());
        view.addDeleteListener(e -> handleDelete());
        view.addClearListener (e -> view.clearForm());

        view.addTableMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                handleRowClick();
            }
        });
    }

    /* ------------------------------------------------------------------ */
    /*  Load / Refresh tabel                                                */
    /* ------------------------------------------------------------------ */
    private void loadTable() {
        dataList = dao.getAll();
        view.populateTable(dataList);
    }

    /* ------------------------------------------------------------------ */
    /*  Klik baris tabel → isi form                                         */
    /* ------------------------------------------------------------------ */
    private void handleRowClick() {
        int row = view.getTable().getSelectedRow();
        if (row < 0 || row >= dataList.size()) return;

        MovieModel m = dataList.get(row);
        view.setSelectedId(m.getIdFilm());
        view.setJudul    (m.getJudul());
        view.setAlur     (String.valueOf(m.getAlur()));
        view.setPenokohan(String.valueOf(m.getPenokohan()));
        view.setAkting   (String.valueOf(m.getAkting()));
    }

    /* ------------------------------------------------------------------ */
    /*  Tambah                                                              */
    /* ------------------------------------------------------------------ */
    private void handleTambah() {
        float[] vals = validateInput();
        if (vals == null) return;

        MovieModel m = new MovieModel(view.getJudul(), vals[0], vals[1], vals[2]);
        boolean ok = dao.insert(m);
        if (ok) {
            view.showMessage("Data Movie Berhasil Ditambahkan");
            view.clearForm();
            loadTable();
        } else {
            view.showError("Gagal menambahkan data.");
        }
    }

    /* ------------------------------------------------------------------ */
    /*  Update                                                              */
    /* ------------------------------------------------------------------ */
    private void handleUpdate() {
        if (view.getSelectedId() == -1) {
            view.showError("Pilih baris data yang ingin diupdate.");
            return;
        }
        float[] vals = validateInput();
        if (vals == null) return;

        MovieModel m = new MovieModel(
            view.getSelectedId(),
            view.getJudul(),
            vals[0], vals[1], vals[2],
            (vals[0] + vals[1] + vals[2]) / 3f
        );
        boolean ok = dao.update(m);
        if (ok) {
            view.showMessage("Data Movie Berhasil Diupdate");
            view.clearForm();
            loadTable();
        } else {
            view.showError("Gagal mengupdate data.");
        }
    }

    /* ------------------------------------------------------------------ */
    /*  Delete                                                              */
    /* ------------------------------------------------------------------ */
    private void handleDelete() {
        if (view.getSelectedId() == -1) {
            view.showError("Pilih baris data yang ingin dihapus.");
            return;
        }
        int confirm = view.showConfirm("Yakin ingin menghapus data ini?");
        if (confirm != javax.swing.JOptionPane.YES_OPTION) return;

        boolean ok = dao.delete(view.getSelectedId());
        if (ok) {
            view.showMessage("Data Movie Berhasil Dihapus");
            view.clearForm();
            loadTable();
        } else {
            view.showError("Gagal menghapus data.");
        }
    }

    /* ------------------------------------------------------------------ */
    /*  Validasi input                                                      */
    /* ------------------------------------------------------------------ */
    private float[] validateInput() {
        String judul = view.getJudul();
        if (judul.isEmpty()) {
            view.showError("Judul tidak boleh kosong.");
            return null;
        }

        float alur, penokohan, akting;
        try {
            alur      = Float.parseFloat(view.getAlur());
            penokohan = Float.parseFloat(view.getPenokohan());
            akting    = Float.parseFloat(view.getAkting());
        } catch (NumberFormatException ex) {
            view.showError("Nilai Alur, Penokohan, dan Akting harus berupa angka.");
            return null;
        }

        if (!isInRange(alur) || !isInRange(penokohan) || !isInRange(akting)) {
            view.showError("Nilai Alur, Penokohan, dan Akting harus antara 0 sampai 5.");
            return null;
        }

        return new float[]{alur, penokohan, akting};
    }

    private boolean isInRange(float v) {
        return v >= 0f && v <= 5f;
    }
}