package EntradaSalida;

import javax.swing.*;
import java.awt.*;

public class JOption1 {

    public static byte lecturaByte(String msje) {
        byte dato;
        while (true) {
            String entrada = JOptionPane.showInputDialog(null, msje);

            if (entrada == null) continue;

            try {
                if (entrada.trim().isEmpty()) {
                    mostrarError("El campo no puede quedar vacío");
                    continue;
                }

                dato = Byte.parseByte(entrada.trim());
                return dato;

            } catch (NumberFormatException e) {
                mostrarError("Valor fuera de rango");
            }
        }
    }

    public static short lecturaShort(String msje) {
        short dato;

        while (true) {

            String entrada = JOptionPane.showInputDialog(null, msje);

            if (entrada == null) continue;

            try {

                if (entrada.trim().isEmpty()) {
                    mostrarError("Campo vacío");
                    continue;
                }

                dato = Short.parseShort(entrada.trim());
                return dato;

            } catch (NumberFormatException e) {

                mostrarError("Valor inválido");

            }
        }
    }

    public static float lecturaFloat(String msje) {

        float dato;

        while (true) {

            String entrada = JOptionPane.showInputDialog(null, msje);

            if (entrada == null) continue;

            try {

                if (entrada.trim().isEmpty()) {
                    mostrarError("Campo vacío");
                    continue;
                }

                dato = Float.parseFloat(entrada.trim());
                return dato;

            } catch (NumberFormatException e) {

                mostrarError("Valor inválido");

            }
        }
    }

    public static double lecturaDouble(String msje) {

        double dato;

        while (true) {

            String entrada = JOptionPane.showInputDialog(null, msje);

            if (entrada == null) continue;

            try {

                if (entrada.trim().isEmpty()) {
                    mostrarError("Campo vacío");
                    continue;
                }

                dato = Double.parseDouble(entrada.trim());
                return dato;

            } catch (NumberFormatException e) {

                mostrarError("Valor inválido");

            }
        }
    }

    public static int lecturaInt(String msje) {

        int dato;

        while (true) {

            String entrada = JOptionPane.showInputDialog(null, msje);

            if (entrada == null) continue;

            try {

                if (entrada.trim().isEmpty()) {
                    mostrarError("Campo vacío");
                    continue;
                }

                dato = Integer.parseInt(entrada.trim());
                return dato;

            } catch (NumberFormatException e) {

                mostrarError("Valor inválido");

            }
        }
    }

    public static String lecturaString(String msje) {

        while (true) {

            String entrada = JOptionPane.showInputDialog(null, msje);

            if (entrada == null) continue;

            if (entrada.trim().isEmpty()) {
                mostrarError("Campo vacío");
                continue;
            }

            return entrada;
        }
    }

    public static void mostrarError(String msje) {
        JOptionPane.showMessageDialog(null, msje, "ERROR", JOptionPane.ERROR_MESSAGE);
    }



    public static byte botonOpciones(String mensaje, String titulo, String menu) {

        String valores[] = menu.split(",");

        return (byte) JOptionPane.showOptionDialog(
                null,
                mensaje,
                titulo,
                JOptionPane.NO_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                valores,
                valores[0]
        );
    }


    public static void verDatos(String titulo, String datos) {

        if (titulo == null || titulo.isBlank())
            titulo = "Sin título";

        if (datos == null || datos.isBlank())
            datos = "[Sin datos]";

        JTextArea area = new JTextArea(15, 80);

        JScrollPane scroll = new JScrollPane(area);

        scroll.setPreferredSize(new Dimension(550, 300));

        Font font = new Font("Verdana", Font.BOLD, 13);

        area.setFont(font);
        area.setForeground(Color.BLUE);
        area.setBackground(Color.WHITE);

        area.append("\n" + datos + "\n");

        JOptionPane.showMessageDialog(null, scroll, titulo, JOptionPane.PLAIN_MESSAGE);
    }
    public static String seleccionarColor()
    {
        String lista[] = {
                "Rojo",
                "Azul",
                "Verde",
                "Amarillo",
                "Negro",
                "Blanco",
                "Rosa"
        };

        String opcion = (String) JOptionPane.showInputDialog(
                null,
                "Selecciona un color:",
                "COLORES",
                JOptionPane.QUESTION_MESSAGE,
                null,
                lista,
                lista[0]
        );

        return opcion;
    }
    public  static byte sino(String msje)
    {
        byte resp = (byte) JOptionPane.showConfirmDialog(null, msje, "🛃 Selecciona:",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        return resp;
    }

    public static String puestoAdministrativo()
    {
        String lista[] = {
                "Gerente de Recursos Humanos",
                "Gerente de diseño y desarrollo",
                "Gerente de Marketing",
                "Gerente de ventas",
                "Gerente de servicios"
        };

        String opcion = (String) JOptionPane.showInputDialog(
                null,
                "Selecciona un color:",
                "COLORES",
                JOptionPane.QUESTION_MESSAGE,
                null,
                lista,
                lista[0]
        );

        return opcion;
    }
    public static String puestoMecanico()
    {
        String lista[] = {
                "Tecnico Automotriz I",
                "Tecnico Automotriz II",
                "Tecnico Automotriz II"
        };

        String opcion = (String) JOptionPane.showInputDialog(
                null,
                "Selecciona un color:",
                "COLORES",
                JOptionPane.QUESTION_MESSAGE,
                null,
                lista,
                lista[0]
        );

        return opcion;
    }
    public static String puestoVendedor()
    {
        String lista[] = {
                "Vendedor Junior",
                "Vendedor Master",
                "Vendedor Senior"
        };

        String opcion = (String) JOptionPane.showInputDialog(
                null,
                "Selecciona un color:",
                "COLORES",
                JOptionPane.QUESTION_MESSAGE,
                null,
                lista,
                lista[0]
        );

        return opcion;
    }
}