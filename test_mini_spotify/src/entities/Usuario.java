package entities;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Usuario {
    private String nome;
    private String email;
    private String senha;
    private List<Playlist> playlists=new ArrayList<>();

    public Usuario(String nome, String email, String senha) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
    }
    public List<Playlist> getPlaylists() {
        return playlists;
    }

    public void criarPlayist(){
        String playlistName=JOptionPane.showInputDialog(null, "Digite o nome da playlist:");
        playlists.add(new Playlist(playlistName));
        JOptionPane.showMessageDialog(null,"A Playlist "+ playlistName+" foi criada.");
    }

    public String listarPlaylists() {
        StringBuilder sb = new StringBuilder();
        for (Playlist playlist : playlists) {
            sb.append(playlist + "\n");
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Usuarios: ");
        sb.append("nome: '").append(nome).append(" | ");
        sb.append(" email: ").append(email).append(" | ");
        sb.append("playlists: ").append(playlists);
        return sb.toString();
    }

    public void setPlaylists(List<Playlist> playlists) {
        this.playlists = playlists;
    }

    public String getNome() {
        return nome;
    }
    public String getSenha() {
        return senha;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Usuario usuario = (Usuario) o;
        return Objects.equals(email, usuario.email);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(email);
    }
}
