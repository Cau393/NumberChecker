package com.caue;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    public final List<Object> items = new ArrayList<>();

    public void addItem(String item) {
        items.add(item);
    }

    public void removeItem(String item) {
        items.remove(item);
    }

    public int getItemCount() {
        return items.size();
    }

    public void clear() {
        items.clear();
    }

    public boolean contains(String item) {
        return items.contains(item);
    }
}