package powerManager.Controller.StateMachine.Model;
import java.util.Comparator;

public class SortPriority implements Comparator<SM_Consumer>{
    @Override
    public int compare(SM_Consumer c1, SM_Consumer c2){
        return c1.getPriority().compareTo(c2.getPriority());
    }
}
