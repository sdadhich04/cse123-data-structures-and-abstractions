// Student Sparsh Dadhich
// 10.18.2023
// CSE 123 Section AO
// TA: Eric Bae
//
// C1: Survivor Challenge
// A class to represent a PrecisionTask that implements the 
// Task interface.


import java.util.*;

public class PrecisionTask extends Task  {
    private List<String> requiredActions;
    private int currIndex;

    /**
        Constructs an Precision Task with given parameters.

        Parameters - 
                List<String> requiredActions - a list of required actions for the task.
                String description - the description of the task.
    */
    public PrecisionTask(List<String> requiredActions, String description){
        super(description);
        this.requiredActions = requiredActions;
        this.currIndex = 0;
    }
    
    /**
        Retrieves available actions for a precision task.

        returns - 
            actionOptions - a list of available actions for precision task.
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
        Checks if the precision task is complete.

        returns - 
            true if the precision task is complete, otherwise false.
    */
    @Override
    public boolean isComplete(){
        return currIndex == requiredActions.size();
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
        List<String> options = getActionOptions();
        if (!options.contains(action)) {
            throw new IllegalArgumentException("**Invalid action: " + action + "**");
        } else {
            if(action.equals(requiredActions.get(currIndex))){
                currIndex++;
                return true;
            } else {
                return false;
            }
        }
    }
}
