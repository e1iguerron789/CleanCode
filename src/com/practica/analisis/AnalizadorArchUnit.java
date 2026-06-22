package com.practica.analisis;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.fields;

public class AnalizadorArchUnit {
    public static void main(String[] args) {
        System.out.println("Iniciando auditoria de Clean Code...");

        // Importa tu código sin modificarlo
        JavaClasses clases = new ClassFileImporter().importPackages("com.practica.analisis");

        // Regla de Clean Code: ¡Las variables no deben ser públicas!
        fields().should().bePrivate()
                .because("Clean Code: Violación de Encapsulamiento.")
                .check(clases);
    }
}