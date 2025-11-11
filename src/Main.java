import controller.Controller;
import exception.BoxOverflowException;
import model.Apple;
import model.Book;
import model.Cake;
import model.IBox;
import repository.BoxRepo;
import repository.IBoxRepo;
import view.View;

void main() {
    int arraySize = View.readArraySize();
    IBoxRepo repo = new BoxRepo(arraySize);
    try{
        repo.addBox(new Book(329));
        repo.addBox(new Apple(123));
        repo.addBox(new Apple(113));
        repo.addBox(new Cake(643));
        repo.addBox(new Cake(148));
        repo.addBox(new Book(1508));
    }
    catch(BoxOverflowException e){
        System.out.println(e.getMessage());
        return;
    }
    Controller controller = new Controller(repo);
    View view = new View(controller);
    view.displayFilteredList();
}
