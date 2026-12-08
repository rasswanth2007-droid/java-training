public class constant {
    public static void main(String[] args) {
        final double pi=3.14;
        int radius=5;
        int length=10;
        int breadth=5;

        double area=pi*radius*radius;
        System.out.println(area);

        double area_r=length*breadth;
        System.out.println("Rectangle = "+area_r);
    }
}
