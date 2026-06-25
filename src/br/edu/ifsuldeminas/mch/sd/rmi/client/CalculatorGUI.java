package br.edu.ifsuldeminas.mch.sd.rmi.client;

import br.edu.ifsuldeminas.mch.sd.rmi.remote.Operations;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.rmi.Naming;
import java.util.List;

/**
 * Interface gráfica da Calculadora RMI.
 * Conecta-se ao servidor RMI e invoca operações remotas.
 */
public class CalculatorGUI extends JFrame {

    // ── RMI ──────────────────────────────────────────────────────────────────
    private Operations calc;

    // ── Display principal ────────────────────────────────────────────────────
    private JTextField displayField;
    private JLabel     expressionLabel;   // linha menor que mostra a expressão
    private JTextArea  historyArea;

    // Estado da entrada
    private StringBuilder inputBuffer = new StringBuilder();
    private String        lastResult  = "";

    // ── Cores ────────────────────────────────────────────────────────────────
    private static final Color BG        = new Color(30,  30,  34);
    private static final Color PANEL_BG  = new Color(40,  40,  46);
    private static final Color BTN_NUM   = new Color(55,  55,  63);
    private static final Color BTN_OP    = new Color(70,  100, 160);
    private static final Color BTN_FN    = new Color(55,  80,  120);
    private static final Color BTN_EQ    = new Color(255, 149,  0);
    private static final Color BTN_CONV  = new Color(80,  60,  120);
    private static final Color BTN_CLR   = new Color(180,  50,  50);
    private static final Color TXT_LIGHT = new Color(240, 240, 245);
    private static final Color TXT_DIM   = new Color(160, 160, 175);
    private static final Font  FONT_DISP = new Font("Consolas", Font.BOLD,   32);
    private static final Font  FONT_EXPR = new Font("Consolas", Font.PLAIN,  13);
    private static final Font  FONT_BTN  = new Font("Segoe UI", Font.BOLD,   14);
    private static final Font  FONT_BTN_SM= new Font("Segoe UI", Font.PLAIN, 12);

    // ── Construtor ───────────────────────────────────────────────────────────

    public CalculatorGUI() {
        super("Calculadora Remota – RMI");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(BG);

        connectRMI();
        buildUI();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ── Conexão RMI ──────────────────────────────────────────────────────────

    private void connectRMI() {
        try {
            calc = (Operations) Naming.lookup("rmi://localhost/CalculatorService");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                "Não foi possível conectar ao servidor RMI.\n" +
                "Certifique-se de que Server.java está em execução.\n\n" + e.getMessage(),
                "Erro de conexão", JOptionPane.ERROR_MESSAGE);
            System.exit(1);
        }
    }

    // ── Interface ────────────────────────────────────────────────────────────

    private void buildUI() {
        setLayout(new BorderLayout(8, 8));
        ((JComponent) getContentPane()).setBorder(
                new EmptyBorder(12, 12, 12, 12));

        add(buildDisplay(),   BorderLayout.NORTH);
        add(buildButtons(),   BorderLayout.CENTER);
        add(buildHistory(),   BorderLayout.EAST);
    }

    // Display ─────────────────────────────────────────────────────────────────

    private JPanel buildDisplay() {
        JPanel p = new JPanel(new BorderLayout(2, 2));
        p.setBackground(PANEL_BG);
        p.setBorder(new CompoundBorder(
                new LineBorder(BTN_OP, 1, true),
                new EmptyBorder(10, 14, 10, 14)));

        expressionLabel = new JLabel(" ");
        expressionLabel.setFont(FONT_EXPR);
        expressionLabel.setForeground(TXT_DIM);
        expressionLabel.setHorizontalAlignment(SwingConstants.RIGHT);

        displayField = new JTextField("0");
        displayField.setEditable(false);
        displayField.setFont(FONT_DISP);
        displayField.setForeground(TXT_LIGHT);
        displayField.setBackground(PANEL_BG);
        displayField.setBorder(BorderFactory.createEmptyBorder());
        displayField.setHorizontalAlignment(JTextField.RIGHT);

        p.add(expressionLabel, BorderLayout.NORTH);
        p.add(displayField,    BorderLayout.CENTER);
        return p;
    }

    // Painel de botões ────────────────────────────────────────────────────────

    private JPanel buildButtons() {
        JPanel main = new JPanel(new BorderLayout(6, 6));
        main.setBackground(BG);

        // ── Grade principal (números + ops básicas) ──────────────────────────
        JPanel grid = new JPanel(new GridLayout(5, 4, 6, 6));
        grid.setBackground(BG);

        String[][] labels = {
            { "C",   "±",   "%",   "÷"  },
            { "7",   "8",   "9",   "×"  },
            { "4",   "5",   "6",   "−"  },
            { "1",   "2",   "3",   "+"  },
            { "0",   ".",   "⌫",   "="  },
        };

        for (String[] row : labels) {
            for (String lbl : row) {
                grid.add(makeBtn(lbl));
            }
        }

        // ── Grade de funções avançadas ───────────────────────────────────────
        JPanel fns = new JPanel(new GridLayout(0, 3, 6, 6));
        fns.setBackground(BG);
        fns.setBorder(new TitledBorder(
                new LineBorder(BTN_FN, 1, true), " Funções ",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.PLAIN, 11), TXT_DIM));

        String[] fnLabels = {
            "√x",  "∛x",   "xⁿ",
            "n!",  "mod",  "x%n",
        };
        for (String l : fnLabels) fns.add(makeBtn(l));

        // ── Conversões ───────────────────────────────────────────────────────
        JPanel conv = new JPanel(new GridLayout(0, 2, 6, 6));
        conv.setBackground(BG);
        conv.setBorder(new TitledBorder(
                new LineBorder(BTN_CONV, 1, true), " Conversões ",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.PLAIN, 11), TXT_DIM));

        String[] convLabels = {
            "Dec→Bin", "Dec→Hex",
            "Bin→Dec", "Hex→Dec",
            "Bin→Hex", "Hex→Bin",
        };
        for (String l : convLabels) conv.add(makeBtn(l));

        JPanel extras = new JPanel(new BorderLayout(6, 6));
        extras.setBackground(BG);
        extras.add(fns,  BorderLayout.NORTH);
        extras.add(conv, BorderLayout.CENTER);

        main.add(grid,   BorderLayout.CENTER);
        main.add(extras, BorderLayout.SOUTH);
        return main;
    }

    // Painel de histórico ─────────────────────────────────────────────────────

    private JPanel buildHistory() {
        JPanel p = new JPanel(new BorderLayout(4, 4));
        p.setBackground(BG);
        p.setPreferredSize(new Dimension(220, 0));
        p.setBorder(new TitledBorder(
                new LineBorder(BTN_OP, 1, true), " Histórico ",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Segoe UI", Font.PLAIN, 11), TXT_DIM));

        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setBackground(PANEL_BG);
        historyArea.setForeground(TXT_LIGHT);
        historyArea.setFont(new Font("Consolas", Font.PLAIN, 12));
        historyArea.setBorder(new EmptyBorder(4, 6, 4, 6));

        JScrollPane scroll = new JScrollPane(historyArea);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(PANEL_BG);

        JButton refresh = makeSmallBtn("↻ Atualizar");
        refresh.addActionListener(e -> refreshHistory());

        JButton clear = makeSmallBtn("🗑 Limpar");
        clear.addActionListener(e -> historyArea.setText(""));

        JPanel btns = new JPanel(new GridLayout(1, 2, 4, 0));
        btns.setBackground(BG);
        btns.add(refresh);
        btns.add(clear);

        p.add(scroll, BorderLayout.CENTER);
        p.add(btns,   BorderLayout.SOUTH);
        return p;
    }

    // ── Fábrica de botões ────────────────────────────────────────────────────

    private JButton makeBtn(String label) {
        JButton b = new JButton(label);
        b.setFont(FONT_BTN);
        b.setForeground(TXT_LIGHT);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(68, 52));

        // Cor de fundo por tipo
        Color bg;
        switch (label) {
            case "=":               bg = BTN_EQ;  b.setForeground(Color.WHITE); break;
            case "C":               bg = BTN_CLR; break;
            case "+": case "−": case "×": case "÷": bg = BTN_OP; break;
            case "Dec→Bin": case "Dec→Hex":
            case "Bin→Dec": case "Hex→Dec":
            case "Bin→Hex": case "Hex→Bin": bg = BTN_CONV; b.setFont(FONT_BTN_SM); break;
            case "√x": case "∛x": case "xⁿ":
            case "n!": case "mod": case "x%n": bg = BTN_FN; break;
            default:                bg = BTN_NUM;
        }
        b.setBackground(bg);

        // Hover
        b.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { b.setBackground(bg.brighter()); }
            public void mouseExited (MouseEvent e) { b.setBackground(bg); }
        });

        b.addActionListener(e -> handleButton(label));
        return b;
    }

    private JButton makeSmallBtn(String label) {
        JButton b = new JButton(label);
        b.setFont(FONT_BTN_SM);
        b.setForeground(TXT_LIGHT);
        b.setBackground(BTN_NUM);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // ── Lógica dos botões ────────────────────────────────────────────────────

    private void handleButton(String label) {
        switch (label) {

            // ── Dígitos e ponto ──────────────────────────────────────────────
            case "0": case "1": case "2": case "3": case "4":
            case "5": case "6": case "7": case "8": case "9":
            case ".":
                if (label.equals(".") && inputBuffer.toString().contains(".")) break;
                inputBuffer.append(label);
                displayField.setText(inputBuffer.toString());
                break;

            // ── Apagar ───────────────────────────────────────────────────────
            case "⌫":
                if (inputBuffer.length() > 0)
                    inputBuffer.deleteCharAt(inputBuffer.length() - 1);
                displayField.setText(inputBuffer.length() == 0 ? "0" : inputBuffer.toString());
                break;

            // ── Limpar ───────────────────────────────────────────────────────
            case "C":
                inputBuffer.setLength(0);
                expressionLabel.setText(" ");
                displayField.setText("0");
                break;

            // ── Trocar sinal ─────────────────────────────────────────────────
            case "±":
                String cur = displayField.getText();
                if (!cur.equals("0") && !cur.isEmpty()) {
                    if (cur.startsWith("-")) {
                        cur = cur.substring(1);
                    } else {
                        cur = "-" + cur;
                    }
                    inputBuffer = new StringBuilder(cur);
                    displayField.setText(cur);
                }
                break;

            // ── Operações binárias (precisam de 2 números) ───────────────────
            case "+": case "−": case "×": case "÷":
            case "mod": case "xⁿ": case "x%n":
                storePendingBinary(label);
                break;

            // ── Operações unárias ────────────────────────────────────────────
            case "%":    runPercentage(); break;
            case "√x":  runRoot(2);      break;
            case "∛x":  runRoot(3);      break;
            case "n!":   runFactorial();  break;

            // ── Igual ────────────────────────────────────────────────────────
            case "=":
                runPendingBinary();
                break;

            // ── Conversões ───────────────────────────────────────────────────
            case "Dec→Bin": runConversion("Dec→Bin"); break;
            case "Dec→Hex": runConversion("Dec→Hex"); break;
            case "Bin→Dec": runConversion("Bin→Dec"); break;
            case "Hex→Dec": runConversion("Hex→Dec"); break;
            case "Bin→Hex": runConversion("Bin→Hex"); break;
            case "Hex→Bin": runConversion("Hex→Bin"); break;
        }
    }

    // ── Estado da operação binária pendente ───────────────────────────────────

    private String  pendingOp  = null;
    private double  firstValue = 0;

    private void storePendingBinary(String op) {
        String txt = inputBuffer.length() == 0 ? "0" : inputBuffer.toString();
        try {
            firstValue = Double.parseDouble(txt);
        } catch (NumberFormatException e) {
            // Pode ser string de conversão — ignora
        }
        pendingOp = op;
        expressionLabel.setText(txt + " " + op);
        inputBuffer.setLength(0);
    }

    private void runPendingBinary() {
        if (pendingOp == null) return;
        String txt = inputBuffer.length() == 0 ? "0" : inputBuffer.toString();
        double second;
        try {
            second = Double.parseDouble(txt);
        } catch (NumberFormatException e) {
            showError("Segundo operando inválido");
            return;
        }

        expressionLabel.setText(firstValue + " " + pendingOp + " " + second + " =");
        try {
            Number result;
            switch (pendingOp) {
                case "+":   result = calc.sum(firstValue, second);           break;
                case "−":   result = calc.sub(firstValue, second);           break;
                case "×":   result = calc.mul(firstValue, second);           break;
                case "÷":   result = calc.div(firstValue, second);           break;
                case "mod": result = calc.mod(firstValue, second);           break;
                case "xⁿ":  result = calc.power(firstValue, second);         break;
                case "x%n": result = calc.percentage(firstValue, second);    break;
                default:    result = 0;
            }
            showResult(formatNumber(result));
        } catch (Exception ex) { showError(ex.getMessage()); }

        pendingOp = null;
    }

    // ── Operações unárias ────────────────────────────────────────────────────

    private void runPercentage() {
        double v = currentDouble();
        expressionLabel.setText(v + "% de 100 =");
        try {
            Number r = calc.percentage(100, v);
            showResult(formatNumber(r));
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void runRoot(int n) {
        double v = currentDouble();
        expressionLabel.setText("raiz_" + n + "(" + v + ") =");
        try {
            Number r = calc.root(v, n);
            showResult(formatNumber(r));
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    private void runFactorial() {
        long v = (long) currentDouble();
        expressionLabel.setText(v + "! =");
        try {
            Number r = calc.factorial(v);
            showResult(formatNumber(r));
        } catch (Exception ex) { showError(ex.getMessage()); }
    }

    // ── Conversões ────────────────────────────────────────────────────────────

    private void runConversion(String type) {
        String input = inputBuffer.toString().trim();
        if (input.isEmpty()) input = displayField.getText().trim();
        expressionLabel.setText(type + "(" + input + ") =");
        try {
            String result;
            switch (type) {
                case "Dec→Bin": result = calc.decimalToBinary(Long.parseLong(input));    break;
                case "Dec→Hex": result = calc.decimalToHex(Long.parseLong(input));       break;
                case "Bin→Dec": result = String.valueOf(calc.binaryToDecimal(input));    break;
                case "Hex→Dec": result = String.valueOf(calc.hexToDecimal(input));       break;
                case "Bin→Hex": result = calc.binaryToHex(input);                       break;
                case "Hex→Bin": result = calc.hexToBinary(input);                       break;
                default: result = "?";
            }
            showResult(result);
        } catch (NumberFormatException nfe) {
            showError("Entrada inválida para " + type);
        } catch (Exception ex) {
            showError(ex.getMessage());
        }
    }

    // ── Helpers de display ────────────────────────────────────────────────────

    private double currentDouble() {
        String txt = inputBuffer.length() == 0 ? displayField.getText() : inputBuffer.toString();
        try { return Double.parseDouble(txt); } catch (Exception e) { return 0; }
    }

    private String formatNumber(Number n) {
        if (n == null) return "Erro";
        double d = n.doubleValue();
        if (Double.isNaN(d)) return "Erro";
        if (d == Math.floor(d) && !Double.isInfinite(d) && Math.abs(d) < 1e15)
            return String.valueOf(n.longValue());
        return String.valueOf(d);
    }

    private void showResult(String value) {
        lastResult = value;
        displayField.setText(value);
        inputBuffer = new StringBuilder(value);
        refreshHistory();
    }

    private void showError(String msg) {
        displayField.setText("Erro");
        expressionLabel.setText(msg);
        inputBuffer.setLength(0);
    }

    // ── Histórico ────────────────────────────────────────────────────────────

    private void refreshHistory() {
        try {
            List<String> ops = calc.lastOperations(20);
            StringBuilder sb = new StringBuilder();
            for (int i = ops.size() - 1; i >= 0; i--)
                sb.append(ops.get(i)).append("\n");
            historyArea.setText(sb.toString());
        } catch (Exception e) {
            historyArea.setText("Erro ao buscar histórico.");
        }
    }

    // ── Main ─────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        // Look and feel nativo
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}

        SwingUtilities.invokeLater(CalculatorGUI::new);
    }
}
