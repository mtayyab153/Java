public class TestingTwo implements Testing, TestingOne{
    @Override
    public void funcOne() {
        System.out.println("function one overriden");
    }

    @Override
    public void funcTwo() {
        System.out.println("function two overriden");
    }
}
