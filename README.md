# Calculadora Remota – Java RMI
**Trabalho de Sistemas Computacionais Distribuídos**
IFSULDEMINAS – Campus Machado

---

## Estrutura do Projeto

```
src/
└── br/edu/ifsuldeminas/mch/sd/rmi/
    ├── remote/
    │   └── Operations.java        ← Interface remota (contrato)
    ├── server/
    │   ├── Calculator.java        ← Implementação das operações
    │   └── Server.java            ← Inicializa o RMI Registry
    └── client/
        └── CalculatorGUI.java     ← Interface gráfica (Swing)
```

---

## Como executar

### Windows
```bat
1. compile.bat          ← compila tudo
2. run_server.bat       ← inicia o servidor (deixe aberto)
3. run_client.bat       ← abre a calculadora gráfica
```

### Linux / macOS
```bash
chmod +x *.sh
./compile.sh
./run_server.sh   &    # terminal 1
./run_client.sh        # terminal 2
```

---

## Operações disponíveis

| Categoria       | Operação              | Botão / método RMI          |
|-----------------|-----------------------|-----------------------------|
| Básicas         | Soma, Sub, Mul, Div   | `+  −  ×  ÷`               |
| Raiz            | √x  /  ∛x            | `√x` `∛x` → `root(x, n)`  |
| Potência        | xⁿ                    | `xⁿ` → `power(x, n)`       |
| Porcentagem     | x% de n               | `x%n` → `percentage(x, p)` |
| Módulo          | x mod y               | `mod` → `mod(x, y)`        |
| Fatorial        | n!  (0 ≤ n ≤ 20)     | `n!` → `factorial(n)`      |
| Conversão       | Dec↔Bin↔Hex           | 6 botões de conversão       |
| Histórico       | Últimas 20 operações  | painel lateral              |

---

## Notas sobre o Fatorial
- Aceita inteiros de 0 a 20 (20! = 2.432.902.008.176.640.000)
- Valores negativos ou > 20 retornam `Erro`

## Notas sobre Conversões
- Para **Dec→Bin** e **Dec→Hex**: digitar um número inteiro no display e clicar o botão
- Para **Bin→Dec**, **Hex→Dec**, **Bin→Hex**, **Hex→Bin**: digitar a representação (ex.: `1101` ou `FF`) e clicar o botão
