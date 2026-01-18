class Rectangle extends Shape {
    private float width;
    private float height;

    Rectangle(float w, float h) {
        this.width = w;
        this.height = h;
    }

    @Override
    public String toString(){
        return "A Rectangle with width = " + this.width + " and length = " + this.height + ", which is a subclass of " + super.toString();
    }

    @Override
    public float calculateArea() {
        return this.width * this.height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing Rectangle with width=" + this.width + " height=" + this.height);
    }

    @Override
    public void lineColor(String color) {

    }

}
