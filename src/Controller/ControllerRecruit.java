package Controller;

import Model.Recruit.DAORecruit;
import Model.Recruit.InterfaceDAORecruit;
import Model.Recruit.ModelRecruit;
import Model.Recruit.ModelTable;
import View.ViewData;
import java.util.List;
import javax.swing.JOptionPane;

public class ControllerRecruit {

    ViewData halamanView;
    InterfaceDAORecruit daoRecruit;
    List<ModelRecruit> daftarRecruit;

    public ControllerRecruit(ViewData halamanView) {
        this.halamanView = halamanView;
        this.daoRecruit  = new DAORecruit();
    }

    // Ambil data, tampilin ke tabel
    public void showAllRecruit() {
        daftarRecruit = daoRecruit.getAll();
        ModelTable table = new ModelTable(daftarRecruit);
        halamanView.getTableRecruit().setModel(table);
    }

    // Tambah kandudat
    public void insertRecruit() {
        try {
            String nama      = halamanView.getInputNama();
            String path      = halamanView.getInputPath();
            String writingStr   = halamanView.getInputWriting();
            String codingStr    = halamanView.getInputCoding();
            String interviewStr = halamanView.getInputInterview();

            // Validasi form tidak boleh kosong
            if (nama.isEmpty() || path.isEmpty() || writingStr.isEmpty()
                    || codingStr.isEmpty() || interviewStr.isEmpty()) {
                throw new Exception("Semua kolom wajib diisi!");
            }

            int writing   = Integer.parseInt(writingStr);
            int coding    = Integer.parseInt(codingStr);
            int interview = Integer.parseInt(interviewStr);

            // Validasi rentang nilai 0–100
            if (writing < 0 || writing > 100 || coding < 0 || coding > 100
                    || interview < 0 || interview > 100) {
                throw new Exception("Nilai harus berada di rentang 0 - 100!");
            }

            ModelRecruit recruit = new ModelRecruit();
            recruit.setNama(nama);
            recruit.setPath(path);
            recruit.setWriting(writing);
            recruit.setCoding(coding);
            recruit.setInterview(interview);

            // Hitung score dan tentukan status secara otomatis
            recruit.hitungScoreDanStatus();

            daoRecruit.insert(recruit);

            JOptionPane.showMessageDialog(null,
                    "Kandidat berhasil ditambahkan.\n"
                    + "Score: " + String.format("%.2f", recruit.getScore())
                    + "  |  Status: " + recruit.getStatus());

            halamanView.clearForm();
            showAllRecruit();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Nilai harus berupa angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    // Update data kandidat yang dipilih
    
    public void updateRecruit(int id) {
        try {
            String nama         = halamanView.getInputNama();
            String path         = halamanView.getInputPath();
            String writingStr   = halamanView.getInputWriting();
            String codingStr    = halamanView.getInputCoding();
            String interviewStr = halamanView.getInputInterview();

            if (nama.isEmpty() || path.isEmpty() || writingStr.isEmpty()
                    || codingStr.isEmpty() || interviewStr.isEmpty()) {
                throw new Exception("Semua kolom wajib diisi!");
            }

            int writing   = Integer.parseInt(writingStr);
            int coding    = Integer.parseInt(codingStr);
            int interview = Integer.parseInt(interviewStr);

            if (writing < 0 || writing > 100 || coding < 0 || coding > 100
                    || interview < 0 || interview > 100) {
                throw new Exception("Nilai harus berada di rentang 0 - 100!");
            }

            ModelRecruit recruit = new ModelRecruit();
            recruit.setId(id);
            recruit.setNama(nama);
            recruit.setPath(path);
            recruit.setWriting(writing);
            recruit.setCoding(coding);
            recruit.setInterview(interview);
            recruit.hitungScoreDanStatus();

            daoRecruit.update(recruit);

            JOptionPane.showMessageDialog(null,
                    "Data kandidat berhasil diubah.\n"
                    + "Score: " + String.format("%.2f", recruit.getScore())
                    + "  |  Status: " + recruit.getStatus());

            halamanView.clearForm();
            showAllRecruit();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Error: Nilai harus berupa angka!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    // Hapus data kandidat yang dipilih
    
    public void deleteRecruit(int baris) {
        Integer id   = (int) halamanView.getTableRecruit().getValueAt(baris, 0);
        String nama  = halamanView.getTableRecruit().getValueAt(baris, 1).toString();

        int konfirmasi = JOptionPane.showConfirmDialog(
                null,
                "Hapus kandidat \"" + nama + "\"?",
                "Hapus Kandidat",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            daoRecruit.delete(id);
            JOptionPane.showMessageDialog(null, "Data kandidat berhasil dihapus.");
            halamanView.clearForm();
            showAllRecruit();
        }
    }
}
