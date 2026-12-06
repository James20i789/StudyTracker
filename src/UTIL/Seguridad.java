/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package UTIL;

import java.nio.file.Files;
import java.nio.file.Path;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.List;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Clave del administrador. La clave NUNCA se escribe en el código ni en el archivo:
 * solo se guarda su hash PBKDF2 con sal aleatoria (todo incluido en el JDK).
 */
/**
 *
 * @author James Rios
 */
public final class Seguridad {

    private static final Path ARCHIVO = Persistencia.rutaDatos("usuarios.dat");
    private static final int ITERACIONES = 120_000;

    private Seguridad() {
    }

    public static boolean hayClave() {
        return Files.exists(ARCHIVO) && !credencial().isEmpty();
    }

    public static void definirClave(String clave) {
        if (clave == null || clave.length() < 6) {
            throw new IllegalArgumentException("La clave debe tener al menos 6 caracteres.");
        }
        byte[] sal = new byte[16];
        new SecureRandom().nextBytes(sal);
        Base64.Encoder b64 = Base64.getEncoder();
        Persistencia.guardar(ARCHIVO, List.of(
                "# UnionSelva - credenciales (hash PBKDF2, no editar)",
                Persistencia.unir(b64.encodeToString(sal), b64.encodeToString(derivar(clave, sal)))));
    }

    public static boolean validar(String clave) {
        List<String> campos = credencial();
        if (campos.size() < 2 || clave == null) {
            return false;
        }
        byte[] sal = Base64.getDecoder().decode(campos.get(0));
        byte[] esperado = Base64.getDecoder().decode(campos.get(1));
        return MessageDigest.isEqual(esperado, derivar(clave, sal));
    }

    /** Pide la clave hasta 'maxIntentos' veces. */
    public static boolean autenticar(int maxIntentos) {
        for (int restantes = maxIntentos; restantes > 0; restantes--) {
            if (validar(Lectura.clave("Clave (" + restantes + " intento(s)): "))) {
                System.out.println("  Clave correcta.");
                return true;
            }
            System.out.println("  [!] Clave incorrecta. Intentos restantes: " + (restantes - 1));
        }
        System.out.println("  Acceso denegado.");
        return false;
    }

    private static List<String> credencial() {
        return Persistencia.leer(ARCHIVO).stream()
                .filter(l -> !l.isBlank() && !l.startsWith("#"))
                .findFirst()
                .map(Persistencia::dividir)
                .orElse(List.of());
    }

    private static byte[] derivar(String clave, byte[] sal) {
        try {
            PBEKeySpec spec = new PBEKeySpec(clave.toCharArray(), sal, ITERACIONES, 256);
            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException("No se pudo procesar la clave.", e);
        }
    }
}
