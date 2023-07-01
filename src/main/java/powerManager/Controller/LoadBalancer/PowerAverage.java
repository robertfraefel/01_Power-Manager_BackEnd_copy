package powerManager.Controller.LoadBalancer;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
/**
 *<h1>Power Average</h1>
 * Save the last 100 measuring points if the produced power and build the average
 * <br>
 * <br>
 *  </pre>
 *  © Power-Manager Team
 * @author  Fraefel Robert, Steiner Daniel,Bartholdi Andreas
 * @version 1.0
 * @since   01.07.2023
 */
//LOMBOK
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Service
public class PowerAverage {
    private int size = 100;
    private List<Integer> values = new ArrayList<>();

    /**
     * @param value Add new value to list
     */
    public void addValue(Integer value){
        values.add(value);
        if (values.size() > size) {
            values.remove(0);
        }
    }

    /**
     *
     * @return average power
     */
    public Integer getAverage(){
        Integer sum = 0;
        for(Integer value : values){
            sum += value;
        }
        return sum / values.size();
    }

}
