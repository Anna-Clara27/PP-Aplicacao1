/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core;

/**
 *
 * @author Anna
 */
public abstract class NotificacaoFactory {
    
    public abstract Notificacao criarNotificacao();
    
    public void enviarNotificacao(String mensagem) {
        Notificacao notificacao = criarNotificacao();
        System.out.println("\n--- Enviando via " + notificacao.getTipo() + " ---");
        notificacao.enviar(mensagem);
    }
}