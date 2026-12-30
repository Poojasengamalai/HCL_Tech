public class User implements Comparable<User> {
    int points;
    User user1;
    @Override

    public int compareTo(User user2) {
        // +1 -> user1.points > user2.points
        // 0 -> user1.points == user2.points
        // -1 -> user1.points < user2.points

        if(user1.points > user2.points) {
            return +1;
        } else if(user1.points == user2.points) {
            return 0;
        } return -1;
    }
}
