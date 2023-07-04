package powerManager.Controller.StateMachine.Model;
import java.util.Comparator;
/**
 *<h1>SortPriority</h1>
 * SortPriority class. Sort consumers in a ArrayList by its priority
 *
 * <pre></pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   03.07.2023
 */
public class SortPriority implements Comparator<SM_Consumer>{
    @Override
    public int compare(SM_Consumer c1, SM_Consumer c2){
        return c1.getPriority().compareTo(c2.getPriority());
    }
}
