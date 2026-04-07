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

public class PushNotificacao implements Notificacao{
    
     @Override
    public void enviar(String mensagem) {
        System.out.println("[PUSH] Enviando: " + mensagem);
        System.out.println("App: MeuApp v2.0");
    }

    @Override
    public String getTipo() {
        return "Push Notification";
    }
}