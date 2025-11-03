
package Interface;


interface Resizable{
    void resizeWidth(int width);
    void resizeHeight(int height);
}
class Rectangle implements Resizable{
    int width;
    int height;
    
    Rectangle(int width,int height){
        this.width = width;
        this.height = height;
    }
    @Override
    public void resizeWidth(int width) {
        this.width = width;
        System.out.println("Width: " + width);
    }

    @Override
    public void resizeHeight(int height) {
        this.height = height;
        System.out.println("Height: " + height);
    }
    
    @Override
public String toString() {
    return "Rectangle [width=" + width + ", height=" + height + "]";
}


    

}
public class TestResizable {
    public static void main(String[] args){
        Rectangle rectangle = new Rectangle(10,15);
        System.out.println(rectangle);
        
        rectangle.resizeWidth(20);
        rectangle.resizeHeight(30);
    }
}