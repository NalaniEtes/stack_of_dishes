package org.example;

public class DishStack {
    private Dish[] stack;
    private int top;

    public DishStack() {
        stack = new Dish[10];
        top = -1;
    }

    public DishStack(int maxSize) {
        stack = new Dish[maxSize];
        top = -1;
    }

    public void push(Dish dish) {
        if (top == stack.length - 1) {
            System.out.println("Stack is full. Cannot push new dish.");
        } else {
            top++;
            stack[top] = dish;
        }
    }

    public Dish pop() {
        if (top == -1) {
            System.out.println("Stack is empty. Cannot pop.");
            return null;
        } else {
            Dish removed = stack[top];
            top--;
            return removed;
        }

    }

    public Dish peek() {
        if (top == -1) {
            System.out.println("Stack is empty. Nothing to peek.");
            return null;
        } else {
            return stack[top];
        }
    }

    public int size() {
        return top + 1;
    }


}