public class Classes {
    class robot {
        private int ballscored = 0;
        private int climblevel = 0;

        public String TeamName;
        public int TeamNumber;
        //Constructor
        robot(String TeamName, int TeamNumber) {
            this.TeamName = TeamName;
            this.TeamNumber = TeamNumber;
        }
        //Add to balls scored
        public int ScoringBall(int ballscored) {
            ballscored += this.ballscored;
            return ballscored;
        }
        public int climblevel_method(int climblevel) {
            climblevel += this.climblevel;
            return climblevel;
        }
        
        public int calculate(int ballscored, int climblevel) {
            int totalpoints = 0;
            int climbpoints;
            switch(climblevel) {
                case 1: 
                    climbpoints = 4;
                    break;
                case 2:
                    climbpoints = 6;
                    break;
                
                case 3:
                    climbpoints = 10;
                    break;
                case 4:
                    climbpoints = 15;
                    break;
                default:
                    climbpoints = 0;
                    break;
            }
            totalpoints += ballscored;
            totalpoints += climbpoints;
            return totalpoints; //Return total points
        }

        
        
    }
    public static void main(String[] args) {
        Classes run = new Classes();{
            robot R2D2 = run.new robot("R2D2", 1234);
            int output = R2D2.calculate(R2D2.ScoringBall(5), R2D2.climblevel_method(3));
            System.out.println("Total points: " + output);
        }
    
            
        
    }
}
