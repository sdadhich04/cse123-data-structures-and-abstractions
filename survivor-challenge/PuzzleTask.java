// Student Sparsh Dadhich
// 10.18.2023
// CSE 123 Section AO
// TA: Eric Bae
//
// C1: Survivor Challenge
// A class to represent a PuzzleTask that implements the 
// Task interface.

import java.util.*;

public class PuzzleTask extends Task  {
    private String solution;
    private List<String> hints;
    private int curr;
    private boolean end;

    /**
        Constructs a Puzzle Task with given parameters.

        Parameters - 
                String solution - the solution to the puzzle.
                List<String> hints - a list of hints for the puzzle.
                String description - the description of the task.
    */
    public PuzzleTask(String solution, List<String> hints, String description){
        super(description);
        this.hints = hints;
        this.solution = solution;
        curr = -1;
        end = false;
    }

    /**
        Retrieves the description of the puzzle with the current hint if applicable.
        Returns - 
            the description of the puzzle with the current hint, if applicable.
    */
    public String getDescription(){
        if(curr > -1 && curr <= hints.size() - 1) {
            return super.getDescription() + "\n Hint: " + hints.get(curr);
        } else {
            return super.getDescription();
        }
    }

    /**
        Retrieves available actions for a puzzle task.

        returns - 
            actionOptions - a list of available actions for puzzle task.
    */
    @Override
    public List<String> getActionOptions(){
        List<String> actionOptions = new ArrayList<String>();
        actionOptions.add("hint");
        actionOptions.add("solve <solution>");
        return actionOptions;
    }

    /**
        Checks if the puzzle task is complete.

        returns - 
            true if the puzzle task is complete, otherwise false.
    */
    @Override
    public boolean isComplete(){
        return end;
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
        Scanner lineScan = new Scanner(action);
        String act = lineScan.next();
        if (!act.equals("hint") && !act.equals("solve")) {
            throw new IllegalArgumentException("**Invalid action: " + action + "**");
        }
        if(action.equals("hint")){
            if(curr >= hints.size() - 1){
                return false;
            } else {
                curr++;
                return true;
            }
        } else {
            if (lineScan.hasNext()) {
                if (lineScan.next().equals(solution)) {
                    end = true;
                    return true;
                } else {
                    return false;
                }
            } else {
                return false;
            }
        } 
    }
}
