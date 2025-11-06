/*
 * Problem 2.3.1 Sell My Pet Food
 */

 public class TargetedAd {

  public static void main(String[] args)
  {
    /*  
     * TODO:
     * PREPARATION WORK
     * (1) Create a file called targetWords.txt. Populate this file with words on each line that
     *     you think would determine if a user is a dog or cat owner.
     * 
     * PROGRAMMING
     * (2) Create a new DataCollector object and set the data to "socialMediaPostsSmall.txt" and "targetWords.txt"
     *     Important: Use the socialMedialPostsSmall to create your algorithm. Using a small file will help you 
     *     generate your solution quicker and give you the ability to double check your work.
     * (3) Create a String variable to hold the names of all the user. (The first word of every post is 
     *     a person's username)
     * (4) Compare each user's post to each target word. If a user mentions a target word, add their username to 
     *     the String of users. Separate usernames with a space. 
     *         Hint: You can use loops to look through each word. 
     *         Hint2: You can use indexOf to check if a word is in a user post. 
     * (5) Once you have all the users, use your DataCollector's prepareAdvertisement method to prepare a file 
     *     with all users and the advertisement you will send them.
     *         Additional Info: The prepareAdvertisement creates a new file on your computer. Check the posts of
     *         some of the usernames to make sure your algorithm worked.
     * 
     * THE FINAL SOLUTION
     * (6) Your solution should work with the socialMedialPostsSmall.txt. Modify your DataCollector initialization
     *    so you use the socialMediaPosts.txt. You should now have a larger file of users to target.
     */

      DataCollector catDc = new DataCollector();
      catDc.setData("socialMediaPosts.txt", "targetWordsCat.txt");//Specify the 'social media post file' and 'target words file'
      String post = catDc.getNextPost(); //Get the first post from social media file
      String targetWord = null;
      String catUserNames = null; //To hold the user names of cat owners
      
      String tempUserName = null; //To temperorily hold user name from current post
      String tempPost = null; //To tempororily hold current post

      while (post != "NONE" ) {  //Loop until the social media file returns "NONE"
        int spaceIndex = post.indexOf(' '); //Extract the user name which is the first word of the post
        if (spaceIndex == -1) continue;

        tempPost = post; //Temporarily copy the post to manipulate the strings
        tempUserName = tempPost.substring(0, spaceIndex).trim(); //Find the user name 
        post = tempPost.substring(spaceIndex + 1).toLowerCase(); //Trim the post string to remove the user name

        targetWord = catDc.getNextTargetWord(); //Get the first word from target words file
        while (targetWord != "NONE" ) { //Loop until the target word file returns "NONE"
          if (post.indexOf(targetWord) != -1){ //target word is found in the post
            if (catUserNames == null) { //if no usernames yet, just add it as first user name
              catUserNames = tempUserName + " ";
            } else if (catUserNames.indexOf(tempUserName + " ") == -1) { //Add the user name to the username string if not already added
              catUserNames += tempUserName + " ";
            }
          }  
          targetWord = catDc.getNextTargetWord(); //Get the next word from target words file
        }

        post = catDc.getNextPost(); //Get the next post from social media file
        targetWord = catDc.getNextTargetWord(); //Get the next word from target words file
      }

      System.out.println("Cat UserNames are " + catUserNames);//Debug print - remove if not needed

      String dogUserNames = null; //To hold the user names of dog owners
      DataCollector dogDc = new DataCollector();
      dogDc.setData("socialMediaPosts.txt", "targetWordsDog.txt");//Specify the 'social media post file' and 'target words file'
      post = dogDc.getNextPost(); //Get the first post from social media file   
      while (post != "NONE" ) {  //Loop until the social media file returns "NONE"
        int spaceIndex = post.indexOf(' '); //Extract the user name which is the first word of the post
        if (spaceIndex == -1) continue;

        tempPost = post; //Temporarily copy the post to manipulate the strings
        tempUserName = tempPost.substring(0, spaceIndex).trim(); //Find the user name 
        post = tempPost.substring(spaceIndex + 1).toLowerCase(); //Trim the post string to remove the user name

        targetWord = dogDc.getNextTargetWord(); //Get the first word from target words file
        while (targetWord != "NONE" ) { //Loop until the target word file returns "NONE"
          if (post.indexOf(targetWord) != -1){ //target word is found in the post
            if (dogUserNames == null) { //if no usernames yet, just add it as first user name
              dogUserNames = tempUserName + " ";
            } else if (dogUserNames.indexOf(tempUserName + " ") == -1) { //Add the user name to the username string if not already added
              dogUserNames += tempUserName + " ";
            }
          }  
          targetWord = dogDc.getNextTargetWord(); //Get the next word from target words file
        }

        post = dogDc.getNextPost(); //Get the next post from social media file
        targetWord = dogDc.getNextTargetWord(); //Get the next word from target words file
      }

      System.out.println("Dog UserNames are " + dogUserNames);//Debug print - remove if not needed

      String catAdvertisement = "Your cat food is here !!!";
      String dogAdvertisement = "Your dog food is here !!!";
      catDc.prepareAdvertisement("Advertisement.txt", catUserNames, catAdvertisement, dogUserNames, dogAdvertisement);   
  }

}
