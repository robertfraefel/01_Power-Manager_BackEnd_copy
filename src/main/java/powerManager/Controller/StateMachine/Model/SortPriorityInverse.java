package powerManager.Controller.StateMachine.Model;
import java.util.Comparator;

public class SortPriorityInverse implements Comparator<SM_Consumer>{
    @Override
    public int compare(SM_Consumer c1, SM_Consumer c2){
        return c2.getPriority().compareTo(c1.getPriority());
    }
}
