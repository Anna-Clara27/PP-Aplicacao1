/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package concrete;

/**
 *
 * @author Anna
 */
import core.Notificacao;

public class EmailNotificacao implements Notificacao{
    
     @Override
    public void enviar(String mensagem) {
        System.out.println("[EMAIL] Enviando: " + mensagem);
        System.out.println("Destinatario: cliente@email.com");
    }

    @Override
    public String getTipo() {
        return "E-mail";
    }
}