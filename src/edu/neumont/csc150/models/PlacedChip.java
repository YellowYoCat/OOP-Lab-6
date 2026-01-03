/**
 * @author jjohnson
 * @createdOn 2/10/2023 at 2:02 PM
 * @projectName Lab6
 * @packageName edu.neumont.csc150.models;
 */
package edu.neumont.csc150.models;

import edu.neumont.csc150.models.enums.ChipColor;

public class PlacedChip {

    public PlacedChip(ChipColor color, int row, int column) {
        setColor(color);
        setColumn(column);
        setRow(row);
    }

    private ChipColor color;

    private int row;

    private int column;

    public ChipColor getColor() {
        return color;
    }

    public void setColor(ChipColor color) {
        this.color = color;
    }

    public int getRow() {
        return row;
    }

    public void setRow(int row) {
        this.row = row;
    }

    public int getColumn() {
        return column;
    }

    public void setColumn(int column) {
        this.column = column;
    }
}
