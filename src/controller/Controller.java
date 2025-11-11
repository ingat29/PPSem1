package controller;

import model.IBox;
import repository.BoxRepo;
import repository.IBoxRepo;

import java.util.ArrayList;
import java.util.List;

public class Controller {

    public IBoxRepo boxRepo;

    public Controller(IBoxRepo boxRepo) {
        this.boxRepo = boxRepo;
    }

    public List<IBox> filterItems(){

        List<IBox> returnList = new ArrayList<>();
        int arraySize = this.boxRepo.returnSize();

        IBox[] boxes = boxRepo.returnBoxes();

        for(int i = 0 ; i < arraySize; i++){
            if (boxes[i].getWeight() > 200){
                returnList.add(boxes[i]);
            }
        }

        return returnList;
    }
}
