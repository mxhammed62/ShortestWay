public class ShortestWay {
    private static String [] names = {"start","A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L","ziel"};
    private final static int[][] a = {
            //1  2  3  4  5  6  7  8  9 10 11 12 13 14
            {-1, 1, 1, 0,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1}, // 1
            {-1,-1,-1,-1, 1,-1,-1, 0,-1,-1,-1,-1,-1,-1}, // 2
            {-1,-1,-1,-1,-1, 1,-1,-1,-1,-1,-1,-1,-1,-1}, // 3
            {-1,-1,-1,-1,-1,-1, 1,-1,-1,-1,-1,-1,-1,-1}, // 4
            {-1,-1,-1,-1,-1,-1,-1, 0,-1, 0,-1,-1,-1,-1}, // 5
            {-1,-1,-1,-1,-1,-1,-1, 0,-1,-1,-1, 1,-1,-1}, // 6
            {-1,-1,-1,-1,-1, 1,-1,-1, 0,-1,-1,-1,-1,-1}, // 7
            {-1,-1,-1,-1, 0,-1,-1,-1,-1, 1, 1,-1,-1,-1}, // 8
            {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1, 1,-1,-1}, // 9
            {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1, 1}, // 10
            {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1, 1}, // 11
            {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1, 0, 1}, // 12
            {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1, 0}, // 13
            {-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1,-1}  // 14
    };

    static  String cheapestWay;

    private static final int COUNT_KNOTS= a.length;
    private static final int FINISH_KNOT= a.length-1;
    private static int minWayCosts = Integer.MAX_VALUE;




    public static void main(String[] args) {

        go(0,"start",0);
        System.out.printf("cheapest Way %s / costs %d %n", cheapestWay,minWayCosts);
    }
    private static void go (int knot, String way, int sumWayCosts){

        if (knot != FINISH_KNOT){
            for (int nextKnot = 0; nextKnot < COUNT_KNOTS; nextKnot++) {
                if (a[knot][nextKnot] != -1 && !way.contains(names[nextKnot])) {
                    go(nextKnot, way + "->" + names[nextKnot], sumWayCosts + a[knot][nextKnot]);
                }
            }
        }else{
            System.out.printf("Way %s / costs %d %n",way ,sumWayCosts);
            if (sumWayCosts<minWayCosts){
                minWayCosts=sumWayCosts;
                cheapestWay =way;
            }

        }

    }
}
