package com.practica.analisis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

public class CustomerManager {

    // SonarQube: Reemplazo de System.out por Logger
    private static final Logger logger = Logger.getLogger(CustomerManager.class.getName());

    // ArchUnit y PMD: Encapsulamiento estricto, inmutabilidad (final) y nombres descriptivos
    private final List<String> customers;
    private final Map<String, List<String>> customerOrders;

    // PMD: Se añade un constructor explícito para inicializar las variables
    public CustomerManager() {
        this.customers = new ArrayList<>();
        this.customerOrders = new HashMap<>();
    }

    // Clean Code: Nombres de métodos y parámetros significativos
    public void addCustomer(final String customerName) {
        if (customerName == null || customerName.trim().isEmpty()) {
            logger.warning("Intento de registro fallido: El nombre del cliente es inválido.");
            return;
        }
        customers.add(customerName);
        customerOrders.put(customerName, new ArrayList<>());
        logger.info("Cliente añadido: " + customerName);
    }

    public void addOrder(final String customerName, final String orderDetails) {
        if (!customerOrders.containsKey(customerName)) {
            logger.warning("No se pudo añadir la orden. El cliente '" + customerName + "' no existe.");
            return;
        }
        customerOrders.get(customerName).add(orderDetails);
        logger.info("Orden '" + orderDetails + "' añadida al cliente: " + customerName);
    }

    // Revisión Manual: Corrección del bug lógico para procesar solo órdenes del cliente indicado
    public void processOrdersForCustomer(final String customerName) {
        logger.info("Procesando órdenes para el cliente: " + customerName);

        List<String> orders = customerOrders.getOrDefault(customerName, new ArrayList<>());

        // PMD: Reemplazo de bucle 'for' indexado por 'for-each'
        for (String order : orders) {
            logger.info("Procesando orden: " + order);
        }
    }

    // Clean Code: Se mantiene la cohesión imprimiendo el reporte con formato adecuado
    public void generateSummaryReport() {
        logger.info("--- Reporte Consolidado de Clientes ---");
        for (String customer : customers) {
            logger.info("Cliente Registrado: " + customer);
        }

        logger.info("--- Reporte Detallado de Órdenes por Cliente ---");
        for (Map.Entry<String, List<String>> entry : customerOrders.entrySet()) {
            logger.info("Cliente: " + entry.getKey() + " | Total de Órdenes: " + entry.getValue().toString());
        }
    }

    public static void main(String[] args) {
        CustomerManager manager = new CustomerManager();

        // Ejecución de prueba con el nuevo código refactorizado
        manager.addCustomer("John Doe");
        manager.addCustomer("Jane Smith");

        manager.addOrder("John Doe", "Order1");
        manager.addOrder("Jane Smith", "Order2");

        manager.processOrdersForCustomer("John Doe");
        manager.generateSummaryReport();
    }

}