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

public class SMSNotificacao implements Notificacao{
    
      @Override
    public void enviar(String mensagem) {
        System.out.println("[SMS] Enviando: " + mensagem);
        System.out.println("Numero: +55 64 91234-5678");
    }

    @Override
    public String getTipo() {
        return "SMS";
    }
}