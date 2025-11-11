package repository;

import exception.BoxOverflowException;
import model.IBox;

import javax.swing.*;

public class BoxRepo implements IBoxRepo {

    private int position;
    private int size;
    private IBox[] boxes;

    public BoxRepo(int size) {
        this.position = 0;
        this.size = size;
        this.boxes = new IBox[size];
    }

    @Override
    public void addBox(IBox box) throws BoxOverflowException {
        if (this.position < this.size) {
            this.boxes[this.position++] = box;
        } else {
            throw new BoxOverflowException("Array full !");
        }
    }

    @Override
    public IBox[] returnBoxes() {
        return this.boxes;
    }

    @Override
    public int returnSize() {
        return this.position;
    }
}