// Student Sparsh Dadhich
// 10.18.2023
// CSE 123 Section AO
// TA: Eric Bae
//
// C1: Survivor Challenge
// A class to represent a EnduranceTask that implements the 
// Task interface.

import java.util.*;

public class EnduranceTask extends Task  {
    public String type;
    public int duration;
    public int actionsTaken;

    /**
        Constructs an Endurance Task with given parameters.

        Parameters - 
                String type - type of endurance task.
                int duration - the duration of the task.
                String description - the description of the task.
    */
    public EnduranceTask(String type, int duration, String description){
        super(description);
        this.type = type;
        this.duration = duration;
        this.actionsTaken = 0;
    }
 
    /**
        Retrieves available actions for an endurance task.

        returns - 
            actionOptions - a list of available actions for endurance task.
    */
    @Override
    public List<String> getActionOptions(){
        List<String> actionOptions = new ArrayList<String>();
        actionOptions.add("jump");
        actionOptions.add("run");
        actionOptions.add("swim");
        actionOptions.add("crawl");
        actionOptions.add("climb");
        return actionOptions;
    }

    /**
        Checks if the endurance task is complete.

        returns - 
            true if the endurance task is complete, otherwise false.
    */
    @Override
    public boolean isComplete(){
        return actionsTaken == duration;
    }

    /*
        Attempts to take an action to work towards completing the task. Tasks may require any
        number of actions to complete, and multiple required actions may be ordered or not.
        If the attempted action is successful, the task state is updated to reflect the completed
        action, which may or may not complete the task. Valid actions to attempt are those in the
        list returned by getActionOptions().
        
        Parameters:
            - String action: the action to be attempted
        returns:
            - true: if the action was successful at completing part or all of the task,
                    false otherwise
        throws:
            -IllegalArgumentException if the action attempted is not a valid action for this 
                task (as specified by getActionOptions())
        See:
            - getActionOptions
    */
    @Override
    public boolean takeAction(String action){
        if(!isComplete() && action.equals(type)){
            actionsTaken++;
            return true;
        } else {
            throw new IllegalArgumentException("**Invalid action: " + action + "**");
        }
    }
}
