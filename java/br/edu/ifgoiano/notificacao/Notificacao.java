/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package br.edu.ifgoiano.notificacao;

/**
 *
 * @author Anna
 */
import core.NotificacaoFactory;
import factory.EmailFactory;
import factory.SMSFactory;
import factory.PushFactory;

//Main
public class Notificacao {

    public static void main(String[] args) {
        
        NotificacaoFactory factory;
        
        // Enviar E-mail
        factory = new EmailFactory();
        factory.enviarNotificacao("Sua fatura vence amanha!");
        
        // Enviar SMS
        factory = new SMSFactory();
        factory.enviarNotificacao("Codigo de verificacao: 123456");
        
        // Enviar Push
        factory = new PushFactory();
        factory.enviarNotificacao("Voce tem uma nova mensagem");
        
        // Uso direto sem o helper
        System.out.println("\n=== Uso direto ===");
        var push = new PushFactory().criarNotificacao();
        push.enviar("Notificacao direta!");
    }
}