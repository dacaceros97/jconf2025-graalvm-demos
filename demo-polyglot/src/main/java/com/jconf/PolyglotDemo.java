package com.jconf;

import org.graalvm.polyglot.*;

public class PolyglotDemo {

    public static class JavaGreeter {

        private String conference = "JCONF2025";

        public String greet(String language) {
            String message = String.format(
                    "¡Hola desde un objeto JAVA! Saludando a %s en %s",
                    language,
                    this.conference);
            return message.toUpperCase();
        }
    }

    public static void main(String[] args) {

        String baseMessage = "Gracias por asistir a la JCONF2025!!";

        try (Context context = Context.newBuilder().allowAllAccess(true).build()) {

            System.out.println("--- 1. Demo: Java ejecutando JavaScript ---");

            String jsScript1 = String.format(
                    "'%s desde JavaScript!'.toUpperCase().replace(/O/g, '0')",
                    baseMessage);

            Value jsResult1 = context.eval("js", jsScript1);
            System.out.println("Resultado de JS: " + jsResult1.asString());

            System.out.println("\n--- 2. Demo: JavaScript llamando a un método de Java ---");

            JavaGreeter greeter = new JavaGreeter();

            context.getBindings("js").putMember("greeterJava", greeter);

            String jsScript2 = "greeterJava.greet('JavaScript')";

            Value jsResult2 = context.eval("js", jsScript2);

            System.out.println("Resultado de JS+Java: " + jsResult2.asString());

        } catch (Exception e) {
            System.err.println("¡ERROR! " + e.getMessage());
        }
    }
}