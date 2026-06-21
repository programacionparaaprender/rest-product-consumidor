package org.programacionparaaprender.quarkus.starting.consumer;

import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.reactive.messaging.Incoming;

@ApplicationScoped
public class DeportesConsumer {

    // 1. Escucha TODO lo que pase en España (es.#)
    @Incoming("deportes-espana")
    public void consumeEspaña(String mensaje) {
        System.out.println("[ESPAÑA ALL] Recibido: " + mensaje);
    }

    // 2. Escucha solo NOTICIAS de cualquier país y cualquier deporte (*.*.noticia)
    @Incoming("noticias-globales")
    public void consumeNoticiasGlobales(String mensaje) {
        System.out.println("[NOTICIAS] Alerta global: " + mensaje);
    }

    // 3. Escucha solo FUTBOL en VIVO de USA (usa.futbol.envivo)
    @Incoming("usa-futbol-envivo")
    public void consumeUsaFutbolEnvivo(String mensaje) {
        System.out.println("[USA LIVE] ¡Gol en vivo desde USA!: " + mensaje);
    }
}