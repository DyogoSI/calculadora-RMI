package br.edu.ifsuldeminas.mch.sd.rmi.server;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import br.edu.ifsuldeminas.mch.sd.rmi.remote.Operations;

public class Calculator implements Operations {

    private List<String> lastOperations = new ArrayList<>();

    // ── Básicas ──────────────────────────────────────────────────────────────

    public Number sum(Number x, Number y) {
        Number r = x.doubleValue() + y.doubleValue();
        log(x + " + " + y + " = " + r);
        return r;
    }

    public Number sub(Number x, Number y) {
        Number r = x.doubleValue() - y.doubleValue();
        log(x + " - " + y + " = " + r);
        return r;
    }

    public Number mul(Number x, Number y) {
        Number r = x.doubleValue() * y.doubleValue();
        log(x + " * " + y + " = " + r);
        return r;
    }

    public Number div(Number x, Number y) {
        if (y.doubleValue() == 0) {
            log(x + " / " + y + " = Erro: divisão por zero");
            return Double.NaN;
        }
        Number r = x.doubleValue() / y.doubleValue();
        log(x + " / " + y + " = " + r);
        return r;
    }

    // ── Raiz ─────────────────────────────────────────────────────────────────
    // n-ésima raiz de x = x^(1/n)

    public Number root(Number x, Number n) {
        if (n.doubleValue() == 0) {
            log("raiz(" + x + ", " + n + ") = Erro: índice zero");
            return Double.NaN;
        }
        Number r = Math.pow(x.doubleValue(), 1.0 / n.doubleValue());
        log("raiz_" + n + "(" + x + ") = " + r);
        return r;
    }

    // ── Potência ─────────────────────────────────────────────────────────────

    public Number power(Number x, Number n) {
        Number r = Math.pow(x.doubleValue(), n.doubleValue());
        log(x + "^" + n + " = " + r);
        return r;
    }

    // ── Porcentagem ──────────────────────────────────────────────────────────
    // p% de x

    public Number percentage(Number x, Number p) {
        Number r = x.doubleValue() * p.doubleValue() / 100.0;
        log(p + "% de " + x + " = " + r);
        return r;
    }

    // ── Módulo ───────────────────────────────────────────────────────────────

    public Number mod(Number x, Number y) {
        if (y.doubleValue() == 0) {
            log(x + " % " + y + " = Erro: módulo por zero");
            return Double.NaN;
        }
        Number r = x.doubleValue() % y.doubleValue();
        log(x + " % " + y + " = " + r);
        return r;
    }

    // ── Fatorial ─────────────────────────────────────────────────────────────
    // Suporta 0! = 1 até 20! (limite de long). Rejeita negativos e > 20.

    public Number factorial(Number n) {
        long val = n.longValue();
        if (val < 0) {
            log(n + "! = Erro: fatorial de número negativo");
            return Double.NaN;
        }
        if (val > 20) {
            log(n + "! = Erro: valor muito grande (máx. 20)");
            return Double.NaN;
        }
        long r = 1;
        for (long i = 2; i <= val; i++) r *= i;
        log(n + "! = " + r);
        return r;
    }

    // ── Conversões ───────────────────────────────────────────────────────────

    public String decimalToBinary(long n) {
        String r = Long.toBinaryString(n);
        log("dec2bin(" + n + ") = " + r);
        return r;
    }

    public String decimalToHex(long n) {
        String r = Long.toHexString(n).toUpperCase();
        log("dec2hex(" + n + ") = " + r);
        return r;
    }

    public long binaryToDecimal(String bin) {
        long r = Long.parseLong(bin, 2);
        log("bin2dec(" + bin + ") = " + r);
        return r;
    }

    public long hexToDecimal(String hex) {
        long r = Long.parseLong(hex, 16);
        log("hex2dec(" + hex + ") = " + r);
        return r;
    }

    public String binaryToHex(String bin) {
        long dec = Long.parseLong(bin, 2);
        String r  = Long.toHexString(dec).toUpperCase();
        log("bin2hex(" + bin + ") = " + r);
        return r;
    }

    public String hexToBinary(String hex) {
        long dec = Long.parseLong(hex, 16);
        String r  = Long.toBinaryString(dec);
        log("hex2bin(" + hex + ") = " + r);
        return r;
    }

    // ── Histórico ────────────────────────────────────────────────────────────

    public List<String> lastOperations(int howMany) {
        if (lastOperations.size() < howMany) return lastOperations();
        return new ArrayList<>(lastOperations.subList(
                lastOperations.size() - howMany, lastOperations.size()));
    }

    public List<String> lastOperations() {
        return new ArrayList<>(lastOperations);
    }

    // ── Auxiliar ─────────────────────────────────────────────────────────────

    private void log(String entry) {
        lastOperations.add(entry);
        System.out.printf("%s  [%s]%n", entry, new Date());
    }
}
