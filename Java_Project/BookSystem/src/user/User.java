package user;

import book.BookList;
import ioperations.IOperation;

public abstract class User {
    protected String name;
    protected IOperation[] iOperations;

    public User(String name) {
        this.name = name;
    }

    public abstract int menu();

    public void doIOperation(int choice, BookList bookList){
        iOperations[choice].work(bookList);
    }
}
