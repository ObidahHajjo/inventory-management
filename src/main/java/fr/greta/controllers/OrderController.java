package fr.greta.controllers;

import fr.greta.Main;
import fr.greta.helpers.ShowMessage;
import fr.greta.ihm.Formulaire;
import fr.greta.ihm.GUISite;
import fr.greta.ihm.ordersIHMs.GUIModifyOrder;
import fr.greta.models.Order;
import fr.greta.models.Product;
import fr.greta.services.OrderService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderController {

    private final OrderService service;

    public OrderController() {
        this.service = new OrderService(Main.getSite());
    }

    public void add(Formulaire form, GUISite formPP) {
        try {
            String cName = form.getValue("CNAME");
            List<Product> selected = form.getSelectedValues("PRODUCTS");

            Map<Product, Integer> products = askQuantities(form, selected);

            Order o = service.createOrder(cName, products);
            formPP.ordersList.put(o.getNumber(), o);
            formPP.refresh();
            form.close();
            ShowMessage.show("Order added successfully", false, formPP.getForm());

        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    public void showModifyPage(Formulaire form, GUISite formPP) {
        try {
            Order o = formPP.getForm().getSelectedValue("ORDERS");
            if (o == null) throw new IllegalArgumentException("Select an order to modify.");
            if (o.isDelivered()) throw new IllegalArgumentException("Cannot modify a delivered order.");
            new GUIModifyOrder(formPP, o);
        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    public void modifiy(Order order, Formulaire form, GUISite formPP) {
        try {
            service.modifyCustomerName(order, form.getValue("CNAME"));
            formPP.refresh();
            form.close();
            ShowMessage.show("Order modified successfully", false, formPP.getForm());
        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    public void removeProductFromOrder(Order order, Formulaire form) {
        try {
            Product p = form.getSelectedValue("PRODUCTS");
            service.removeProduct(order, p);
            form.setListData("PRODUCTS", order.getProducts());
            ShowMessage.show("Product removed successfully", false, form);
        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    public void addProductsToOrder(Order order, Formulaire form, GUIModifyOrder formPP) {
        try {
            Map<Product, Integer> newProducts = askQuantities(form, form.getSelectedValues("PRODUCTS"));
            service.addProducts(order, newProducts);
            formPP.setOrder(order);
            form.close();
            ShowMessage.show("Products added successfully", false, formPP.getForm());
        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    public void remove(Formulaire form, GUISite formPP) {
        try {
            Order o = formPP.getForm().getSelectedValue("ORDERS");
            service.removeOrder(o);
            formPP.ordersList.remove(o.getNumber());
            formPP.refresh();
            ShowMessage.show("Order removed", false, form);
        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    public void deliver(Formulaire form, GUISite formPP) {
        try {
            Order o = formPP.getForm().getSelectedValue("ORDERS");
            service.deliverOrder(o);
            formPP.refresh();
            ShowMessage.show("Order delivered successfully", false, form);
        } catch (Exception e) {
            ShowMessage.show(e.getMessage(), true, form);
        }
    }

    private Map<Product, Integer> askQuantities(Formulaire form, List<Product> selected) {
        Map<Product, Integer> result = new HashMap<>();
        for (Product p : selected) {
            Object value = form.showInputDialog(
                    "Quantity input",
                    "Enter quantity for: " + p.getName() + "\n(Stock: " + p.getQuantity() + ")",
                    Integer.class
            );
            int q = value == null ? 0 : Integer.parseInt(value.toString());
            if (q > 0) result.put(p, q);
        }
        return result;
    }
}
