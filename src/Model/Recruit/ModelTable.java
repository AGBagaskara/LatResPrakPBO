package Model.Recruit;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class ModelTable extends AbstractTableModel {

    List<ModelRecruit> daftarRecruit;

    String kolom[] = {"ID", "Nama", "Path", "Writing", "Coding", "Interview", "Score", "Status"};

    public ModelTable(List<ModelRecruit> daftarRecruit) {
        this.daftarRecruit = daftarRecruit;
    }

    @Override
    public int getRowCount() {
        return daftarRecruit.size();
    }

    @Override
    public int getColumnCount() {
        return kolom.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ModelRecruit r = daftarRecruit.get(rowIndex);
        switch (columnIndex) {
            case 0: return r.getId();
            case 1: return r.getNama();
            case 2: return r.getPath();
            case 3: return r.getWriting();
            case 4: return r.getCoding();
            case 5: return r.getInterview();
            case 6: return String.format("%.2f", r.getScore());
            case 7: return r.getStatus();
            default: return null;
        }
    }

    @Override
    public String getColumnName(int columnIndex) {
        return kolom[columnIndex];
    }
}
