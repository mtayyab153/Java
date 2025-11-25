public class Main {
    public static void main(String[] args) {

        /*
            Remember we can't use primitive types as argument to Generic Class. So we have to use the associated
            wrapper class for the primitive types.i.e
            int -> Integer
            float -> Float
            double -> Double
            boolean -> Boolean
         */
        var list = new GenericList<Integer>();
        list.add(78);
        System.out.println(list.get(0));
//        error
//        list.add("sljsl");

        var list2 = new GenericList<String>();
        list2.add("hi");
        System.out.println(list2.get(0));

        var list3 = new GenericList<Double>();
        list3.add(8.0);
        System.out.println(list3.get(0));

        var list4 = new GenericList<Boolean>();
        list4.add(true);
        System.out.println(list4.get(0));
    }
}