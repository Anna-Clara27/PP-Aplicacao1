/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package factory;

/**
 *
 * @author Anna
 */
import core.Notificacao;
import core.NotificacaoFactory;
import concrete.SMSNotificacao;

public class SMSFactory extends NotificacaoFactory{
    
    @Override
    public Notificacao criarNotificacao() {
        return new SMSNotificacao();
    }
}