package org.bookutils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.List;
import org.books.Book;

public class IOUtils {

    // static utility method to save cart to a binary file
    public static void saveCart(List<Book> cart, String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(cart);
        }
    }
}
