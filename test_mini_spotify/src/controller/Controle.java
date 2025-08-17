package controller;

import entities.Usuario;

import javax.swing.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Controle {

    HashSet<Usuario> usuarios = new HashSet<>();
//    List<Usuario> usuarios = new ArrayList<>();

    public void cadastrarUsuario(){
        String nome= JOptionPane.showInputDialog("Digite o nome de usuário:");
        String email=JOptionPane.showInputDialog("Digite o email:");
        String senha=JOptionPane.showInputDialog("Digite a senha:");
        if(buscarEmail(email)==null){
            Usuario usuario= new Usuario(nome,email,senha);
            usuarios.add(usuario);
            JOptionPane.showMessageDialog(null,"Cadastrado com sucesso.");
        } else {
            JOptionPane.showMessageDialog(null,"Email já cadastrado.");
        }

    }

    public void listar(){
        StringBuilder sb=new StringBuilder();
        for(Usuario usuario: usuarios) {
            sb.append(usuario+"\n");
        }
        JOptionPane.showMessageDialog(null,sb.toString());
    }

    public void listarPlaylist(){
        StringBuilder sb=new StringBuilder();
        for(Usuario usuario: usuarios) {
            sb.append(usuario.getPlaylists()+"\n");
            //ESTA APARECENDO TODAS AS LISTAS E NÃO APENAS DO USUÁRIO
        }
        JOptionPane.showMessageDialog(null,sb.toString());
    }

    public Usuario buscarEmail(String email) {
        Usuario userEncontrado=null;
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equals(email)) {
                userEncontrado=usuario;
            } else {
                userEncontrado= null;
            }
        }
        return userEncontrado;
    }

    public boolean validarSenha(String senha, String userEmail){
        if (buscarEmail(userEmail)==null){
            JOptionPane.showMessageDialog(null,"Email não encontrado!");
        }
        return buscarEmail(userEmail).getSenha().equals(senha);
    }
}
