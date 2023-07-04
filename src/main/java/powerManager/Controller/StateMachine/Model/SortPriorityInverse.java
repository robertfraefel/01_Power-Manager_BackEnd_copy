package powerManager.Controller.StateMachine.Model;
import java.util.Comparator;
/**
 *<h1>SortPriorityInverse</h1>
 * SortPriorityInverse class
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
public class SortPriorityInverse implements Comparator<SM_Consumer>{
    @Override
    public int compare(SM_Consumer c1, SM_Consumer c2){
        return c2.getPriority().compareTo(c1.getPriority());
    }
}
