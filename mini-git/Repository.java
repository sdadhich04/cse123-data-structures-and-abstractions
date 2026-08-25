// Student Sparsh Dadhich
// 11.01.2023
// CSE 123 Section AO
// TA: Eric Bae
//
// Programming Assignment 1
// Mini-Git
// The repository class mansges commit history for a simplified version of Git, offering basic 
// operations for creating, tracking, and synchronizing repositories.


import java.util.*;
import java.text.SimpleDateFormat;

public class Repository {

    /**
     * TODO: Implement your code here.
     */

    private Commit head;
    private String name;
    private int size;
    
    // Constructor for creating a new repository
    // parameters - 
    //      String name - the name of the repository.
    // throws:
    //      IllegalArgumentException - if the provided repository name is null or empty.
    public Repository(String name) {
        // checks whether the repository name is valid.
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Repository name cannot be zero or empty.");
        }
        // Initialize the repository name and set the head as null.
        this.name = name;
        this.head = null;
    }

    // Get the id of the current head commit in the repository
    // returns - 
    //      String : the id of the current head commit, or null if the repository is empty.
    public String getRepoHead(){
        if (head == null) {
            return null;
        } else{
            return head.id;
        }
    }

    // Get the number of commits in the repository
    // returns - 
    //      int : the number of the commits in the repository
    public int getRepoSize() {
        int repoSize = 0;
        Commit curr = head;
        while (curr != null) {
            repoSize++;
            curr = curr.past;
        }
        return repoSize;
    }

    // get a string version of the repository.
    // return - 
    //      String - a string version of the repository.
    @Override
    public String toString() {
        if (head == null) {
            return name + " - No commits";
        }
        return name + " - Current head: " + head.toString();
    }


    // Checks if a commit with a specific id exists in the repository.
    // parameters - 
    //      String targetId - the id that needs to looked for in the repository.
    // return - 
    //      boolean - returns whether an id exists in the repository or not.
    public boolean contains(String targetId) {
        Commit curr = head; 
        while (curr != null) {
            if (curr.id.equals(targetId)){
                return true;
            }
            curr = curr.past;
        }
        return false;
    }


    // Get the string representation of the most recent 'n' commits in the repository.
    // If the repository is empty or 'n' is greater than the number of commits,
    // return all the available commit history. 
    // parameters - 
    //      int n - The number of commits to retrieve.
    // return - 
    //      String - A string containing the string representation of the 'n' most recent commits.
    // throws - 
    //      IllegalArgumentException - if n is not a positive number.
    public String getHistory(int n) {
        if (n <= 0){
            throw new IllegalArgumentException("n is a positive number.");
        }

        String history = "";
        Commit curr = head;
        boolean first = true;
        
        if ( n > getRepoSize()) { 
            n = getRepoSize();
        }
        
        for (int i = 0; i < n; i++) {
            if(!first) {
                history = history + "\n";
            }
            history = history + curr.toString();
            curr = curr.past;
            first = false;
        }

        return history;
    }

    /*
    Create a new commit with a given message and add it to the repository.
    parameters - 
            String message - The message describing the changes made in the commit.
    returns - 
            String - The unique id of the newly created commit.
    throw - 
            IllegalArgumentException - if the commit message is null or empty.
    */
    public String commit(String message) {
        if (message == null || message.isEmpty()){
            throw new IllegalArgumentException("Commit message cannot be zero or empty.");
        }

        Commit newCommit = new Commit(message,head);
        head = newCommit;

        return newCommit.id;
    }

    /*
    remove a commit with a specific id from the repository
    parameters - 
            String targetId - the id that needs to looked for in the repository.
    returns - 
            boolean - checks whether the commit with the specific id was dropped or not. 
    */
    public boolean drop(String targetId) {
        if (head == null || targetId == null){
            return false;
        }
        
        if (head.id.equals(targetId)) {
            head = head.past;
            return true;
        }

        Commit curr = head;
        while (curr.past != null) {
            if (curr.past.id.equals(targetId)) {
                curr.past = curr.past.past;
                return true;
            }
            curr = curr.past;
        }

        return false;
    }

    /*
    Synchronize commits from another repository into the repository.
    After the completion of this method, the other repository will be emptied of its commits,
    and this repository will be incorporated in the commits from the other repository while 
    maintaining its own commit history.
    parameters - 
            Repository other - the repository from which commits will be synchronized into this repository.
    */
    public void synchronize(Repository other) {
        this.size += other.getRepoSize();
        other.size = 0;

        if (head == null) {
            head = other.head;
            other.head = null;
        } else if (other.head != null && this.head.timeStamp < other.head.timeStamp) {
            Commit temperory = other.head.past;
            other.head.past = this.head;
            this.head = other.head;
            other.head = temperory;
        }
        
        Commit temperory = head;

        while (other.head != null && temperory.past != null) {
            if (other.head.timeStamp >= temperory.past.timeStamp) {
                Commit temperory2 = other.head.past;
                Commit temperory3 = temperory.past;
                temperory.past = other.head;
                other.head = temperory2;
                temperory.past.past = temperory3;
            }
            temperory = temperory.past;
        }

        if (other.head != null && temperory.past == null) {
            temperory.past = other.head;
            other.head = null;
        }
    }

 

    /**
     * DO NOT MODIFY
     * A class that represents a single commit in the repository.
     * Commits are characterized by an identifier, a commit message,
     * and the time that the commit was made. A commit also stores
     * a reference to the immediately previous commit if it exists.
     *
     * Staff Note: You may notice that the comments in this 
     * class openly mention the fields of the class. This is fine 
     * because the fields of the Commit class are public. In general, 
     * be careful about revealing implementation details!
     */
    public class Commit {

        private static int currentCommitID;

        /**
         * The time, in milliseconds, at which this commit was created.
         */
        public final long timeStamp;

        /**
         * A unique identifier for this commit.
         */
        public final String id;

        /**
         * A message describing the changes made in this commit.
         */
        public final String message;

        /**
         * A reference to the previous commit, if it exists. Otherwise, null.
         */
        public Commit past;

        /**
         * Constructs a commit object. The unique identifier and timestamp
         * are automatically generated.
         * @param message A message describing the changes made in this commit.
         * @param past A reference to the commit made immediately before this
         *             commit.
         */
        public Commit(String message, Commit past) {
            this.id = "" + currentCommitID++;
            this.message = message;
            this.timeStamp = System.currentTimeMillis();
            this.past = past;
        }

        /**
         * Constructs a commit object with no previous commit. The unique
         * identifier and timestamp are automatically generated.
         * @param message A message describing the changes made in this commit.
         */
        public Commit(String message) {
            this(message, null);
        }

        /**
         * Returns a string representation of this commit. The string
         * representation consists of this commit's unique identifier,
         * timestamp, and message, in the following form:
         *      "[identifier] at [timestamp]: [message]"
         * @return The string representation of this collection.
         */
        @Override
        public String toString() {
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd 'at' HH:mm:ss z");
            Date date = new Date(timeStamp);

            return id + " at " + formatter.format(date) + ": " + message;
        }

        /**
        * Resets the IDs of the commit nodes such that they reset to 0.
        * Primarily for testing purposes.
        */
        public static void resetIds() {
            Commit.currentCommitID = 0;
        }
    }
}
