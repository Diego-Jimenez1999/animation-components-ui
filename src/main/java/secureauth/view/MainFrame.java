package secureauth.view;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import secureauth.animation.FloatingPlaceholder;
import secureauth.components.ComponentAnimator;
import secureauth.components.SecureVisibilityField;

/**
 * <h2>MainFrame</h2>
 * <p>Ventana principal de demostración de la librería <b>Animación Componentes</b>.</p>
 * <p>Esta clase ensambla los efectos de:</p>
 * <ul>
 * <li><b>Menú Lateral:</b> Desplazamiento animado de paneles.</li>
 * <li><b>Validación visual:</b> Uso de PasswordToggle y TextPrompt.</li>
 * </ul>
 * @author Diego Jimenez
 * @version 2.5
 */
public class MainFrame extends JFrame {

    private final ComponentAnimator animator = new ComponentAnimator();
    
    // Constantes de diseño para facilitar ajustes de la comunidad
    private static final int MENU_WIDTH = 150;
    
    // Componentes del Menú Lateral
    private JPanel sideMenu;
    private JButton btnToggleMenu;
    private boolean isMenuOpen = false;

    /**
     * Constructor que inicializa la interfaz de usuario.
     */
    public MainFrame() {
        initUI();
    }

    /**
     * Punto de entrada de la aplicación.
     * @param args argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        // Ejecución segura en el Event Dispatch Thread de Swing
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }

    /**
     * Configuración detallada de la interfaz.
     */
    private void initUI() {
        // Configuración de la ventana
        setTitle("SecureAuth - Animation Showcase");
        setSize(600, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 245, 245));
        
        // TODO: Migrar a LayoutManagers para mejor escalabilidad (Sugerencia para Issues)
        setLayout(null);

        // 1. ================= PANEL DE LOGIN (CENTRO) =================
        JLabel title = new JLabel("INICIAR SESIÓN", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        title.setBounds(200, 50, 200, 40);
        add(title);

        // Campo Usuario
        JTextField userField = new JTextField();
        userField.setBounds(200, 120, 200, 35);
        userField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        add(userField);
        new FloatingPlaceholder("Nombre de usuario", userField);

        // Campo Password (Componente personalizado)
        SecureVisibilityField passField = new SecureVisibilityField();
        passField.setBounds(200, 170, 200, 35);
        passField.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        add(passField);
        new FloatingPlaceholder("Contraseña", passField.getPasswordField());

        // Botón Ingresar
        JButton btnLogin = createStyledButton("ENTRAR", 200, 230, new Color(63, 81, 181));
        add(btnLogin);

        // 2. ================= MENÚ OCULTO (LATERAL) =================
        sideMenu = new JPanel();
        sideMenu.setBackground(new Color(33, 33, 33));
        sideMenu.setBounds(-MENU_WIDTH, 0, MENU_WIDTH, 450); 
        sideMenu.setLayout(null);

        // Botones dentro del menú lateral
        sideMenu.add(createStyledButton("Perfil", 10, 50, new Color(50, 50, 50)));
        sideMenu.add(createStyledButton("Ajustes", 10, 100, new Color(50, 50, 50)));
        sideMenu.add(createStyledButton("Ayuda", 10, 150, new Color(50, 50, 50)));
        
        add(sideMenu);

        // 3. ================= BOTÓN ACTIVADOR (TOGGLE) =================
        btnToggleMenu = new JButton("☰");
        btnToggleMenu.setBounds(10, 10, 50, 40);
        btnToggleMenu.setFont(new Font("SansSerif", Font.PLAIN, 24));
        btnToggleMenu.setContentAreaFilled(false);
        btnToggleMenu.setBorderPainted(false);
        btnToggleMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        btnToggleMenu.addActionListener(e -> toggleMenu());
        add(btnToggleMenu);
    }

    /**
     * Gestiona la lógica de animación para abrir/cerrar el menú lateral.
     */
    private void toggleMenu() {
        if (!isMenuOpen) {
            // Animación: Mueve el menú 150px a la derecha (lo muestra)
            animator.animate(sideMenu, ComponentAnimator.Direction.RIGHT, MENU_WIDTH, 5, 5);
            isMenuOpen = true;
        } else {
            // Animación: Mueve el menú 150px a la izquierda (lo oculta)
            animator.animate(sideMenu, ComponentAnimator.Direction.LEFT, MENU_WIDTH, 5, 5);
            isMenuOpen = false;
        }
    }

    /**
     * Crea botones con un estilo visual consistente.
     * @param text Texto del botón.
     * @param x Posición X.
     * @param y Posición Y.
     * @param bg Color de fondo.
     * @return JButton configurado.
     */
    private JButton createStyledButton(String text, int x, int y, Color bg) {
        JButton btn = new JButton(text);
        btn.setBounds(x, y, 180, 40);
        if(x == 10) btn.setSize(130, 35); // Ajuste para el menú lateral
        
        btn.setBackground(bg);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("SansSerif", Font.BOLD, 12));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}