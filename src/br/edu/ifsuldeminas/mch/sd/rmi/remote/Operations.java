package br.edu.ifsuldeminas.mch.sd.rmi.remote;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface Operations extends Remote {

    // --- Operações básicas (originais) ---
    Number sum(Number x, Number y) throws RemoteException;
    Number sub(Number x, Number y) throws RemoteException;
    Number mul(Number x, Number y) throws RemoteException;
    Number div(Number x, Number y) throws RemoteException;

    // --- Raiz (índice n) ---
    Number root(Number x, Number n) throws RemoteException;  // n-ésima raiz de x

    // --- Potência (x^n) ---
    Number power(Number x, Number n) throws RemoteException;

    // --- Porcentagem: p% de x ---
    Number percentage(Number x, Number p) throws RemoteException;

    // --- Módulo (resto da divisão inteira) ---
    Number mod(Number x, Number y) throws RemoteException;

    // --- Fatorial (n!) — aceita apenas inteiros não-negativos até 20 ---
    Number factorial(Number n) throws RemoteException;

    // --- Conversão Decimal <> Binário <> Hexadecimal ---
    String decimalToBinary(long n)      throws RemoteException;
    String decimalToHex(long n)         throws RemoteException;
    long   binaryToDecimal(String bin)  throws RemoteException;
    long   hexToDecimal(String hex)     throws RemoteException;
    String binaryToHex(String bin)      throws RemoteException;
    String hexToBinary(String hex)      throws RemoteException;

    // --- Histórico ---
    List<String> lastOperations(int howMany) throws RemoteException;
    List<String> lastOperations()            throws RemoteException;
}
