package org.example;

public class MainFirma {
    public static void main(String[] args) {
        try {
            System.out.println("--- SIMULACIÓN DE FIRMA DIGITAL ---");

            // 1. Generamos las claves de Ana
            FakeKeyPair clavesAna = new FakeKeyPair();
            System.out.println("Clave Pública Ana: " + clavesAna.getPublicKey());
            System.out.println("Clave Privada Ana: " + clavesAna.getPrivateKey());

            // 2. Definimos el mensaje original
            String mensajeOriginal = "Paga 100 euros a Bernardo";
            System.out.println("\n[1] Ana escribe el mensaje: " + mensajeOriginal);

            // 3. Ana FIRMA el mensaje con su Clave PRIVADA
            FirmaDigital servicioFirma = new FirmaDigital();
            String firma = servicioFirma.firmar(mensajeOriginal, clavesAna.getPrivateKey());
            System.out.println("    >> Firma generada (Hash): " + firma);

            // --- EL MENSAJE VIAJA POR LA RED ---

            // 4. Bernardo recibe el mensaje y la firma, y VERIFICA con la Clave PÚBLICA de Ana
            System.out.println("\n[2] Bernardo verifica la firma...");
            boolean esValido = servicioFirma.verificar(mensajeOriginal, firma, clavesAna.getPublicKey());

            if (esValido) {
                System.out.println("    >> VERIFICACIÓN ÉXITOSA: El mensaje es auténtico y de Ana.");
            } else {
                System.out.println("    >> ALERTA: La firma no coincide.");
            }

            // 5. SIMULACIÓN DE ATAQUE (Man in the Middle)
            System.out.println("\n------------------------------------------------");
            System.out.println("[3] ATAQUE: Un hacker modifica el mensaje en el camino.");
            String mensajeHackeado = "Paga 1000 euros a Bernardo"; // Añadimos un cero
            System.out.println("    Mensaje modificado: " + mensajeHackeado);

            // Bernardo intenta verificar el mensaje hackeado con la firma original
            System.out.println("    Bernardo verifica de nuevo...");
            boolean esValidoHack = servicioFirma.verificar(mensajeHackeado, firma, clavesAna.getPublicKey());

            if (esValidoHack) {
                System.out.println("    >> PELIGRO: El sistema aceptó el mensaje falso.");
            } else {
                System.out.println("    >> SEGURIDAD OK: La firma no corresponde al mensaje modificado.");
                System.out.println("       (El Hash del mensaje nuevo no coincide con la firma original)");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}