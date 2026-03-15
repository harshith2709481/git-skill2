package com.inventory.main;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.inventory.dao.ProductDAO;
import com.inventory.entity.Product;
import com.inventory.util.HibernateUtil;

public class App {

    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        // Insert products
        Product p1 = new Product("Laptop", "Gaming Laptop", 75000, 10);
        Product p2 = new Product("Mouse", "Wireless Mouse", 1200, 50);

        dao.saveProduct(p1);
        dao.saveProduct(p2);

        // Update product
        dao.updateProduct(1, 72000, 8);

        // Delete product
        dao.deleteProduct(2);

        
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        // Sort products by price
        ProductDAO.sortProductsByPriceAscending(session);

        session.close();
        factory.close();
        
        SessionFactory factory = HibernateUtil.getSessionFactory();
        Session session = factory.openSession();

        ProductDAO.sortProductsByPriceAscending(session);
        ProductDAO.sortProductsByPriceDescending(session);

        session.close();
        factory.close();
    }
}