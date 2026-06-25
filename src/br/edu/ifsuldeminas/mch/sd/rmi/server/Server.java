package br.edu.ifsuldeminas.mch.sd.rmi.server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import br.edu.ifsuldeminas.mch.sd.rmi.remote.Operations;

public class Server {

    private static final int RMI_PORT = 1099;
    private static Registry registry;

    public Server() {
        try {
            Calculator calculator = new Calculator();

            registry = LocateRegistry.createRegistry(RMI_PORT);

            Operations stub = (Operations) UnicastRemoteObject
                    .exportObject(calculator, RMI_PORT);

            registry.rebind("CalculatorService", stub);

            System.out.println("Calculadora RMI rodando na porta " + RMI_PORT + " ...");
        } catch (Exception e) {
            System.out.println("Erro ao inicializar o servidor:");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        new Server();
    }
}
