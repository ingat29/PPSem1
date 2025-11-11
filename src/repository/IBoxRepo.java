package repository;

import exception.BoxOverflowException;
import model.IBox;

public interface IBoxRepo {

    public void addBox(IBox box)throws BoxOverflowException;
    public IBox[] returnBoxes();
    public int returnSize();
}
