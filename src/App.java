import controllers.*;
import views.View;

public class App {
    public static void main(String[] args) {
        View v = new View();
        SortingMethods sm = new SortingMethods();
        SearchMethods se = new SearchMethods();
        Controller c = new Controller(v, sm, se);
        c.start();
    }
}

