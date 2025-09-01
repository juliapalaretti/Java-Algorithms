package org.practice.ModArrayList;
import java.util.ArrayList;

/* Project created for practicing inheritance in OOP
 * ModArrayList should inherent from ArrayList class
 * Specifications: Add a getUsingMod that takes in an index and retrieves an item from the list at that index
 * Valid index -> retrieve the item. Invalid index -> mod the index based of the length of the list */

public class ModArrayList<D> extends ArrayList<D> {

    public D getUsingMod(int index){
        if ( index < 0 || index > this.size()) {
            index = Math.abs(index) % this.size();
        }
        return this.get(index);
    }
}
