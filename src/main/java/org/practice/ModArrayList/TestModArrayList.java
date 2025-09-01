package org.practice.ModArrayList;

public class TestModArrayList {
    public static void main(String[] args) {
        ModArrayList colorsArray = new ModArrayList();
        colorsArray.add("red");
        colorsArray.add("purple");
        colorsArray.add("pink");
        colorsArray.add("lavender");

        System.out.println("Array of " + colorsArray.size() + " colors: " + colorsArray);

        // test cases
        System.out.println("valid index 1 -> purple: " + colorsArray.getUsingMod(1));
        System.out.println("invalid index -1 -> purple: " + colorsArray.getUsingMod(1));
        System.out.println("invalid index 8%4 -> red: " + colorsArray.getUsingMod(8));
        System.out.println("invalid index -95%4 -> purple: " + colorsArray.getUsingMod(-95));
    }
}
