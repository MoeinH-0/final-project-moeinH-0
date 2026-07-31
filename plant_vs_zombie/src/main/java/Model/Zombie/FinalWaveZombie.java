package Model.Zombie;

public class FinalWaveZombie {

    private final int rowIndex;
    private final int columnIndex;
    private final Zombie zombie;

    public FinalWaveZombie(int rowIndex, int columnIndex, Zombie zombie) {
        this.rowIndex = rowIndex;
        this.columnIndex = columnIndex;
        this.zombie = zombie;
    }

    public int getRowIndex() {
        return rowIndex;
    }

    public int getColumnIndex() {
        return columnIndex;
    }

    public Zombie getZombie() {
        return zombie;
    }
}
