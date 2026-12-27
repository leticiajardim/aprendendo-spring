package com.Leticia.aprendendoSpring.business;

import com.Leticia.aprendendoSpring.infrastucture.entity.Usuario;
import com.Leticia.aprendendoSpring.infrastucture.exceptions.ConflictException;
import com.Leticia.aprendendoSpring.infrastucture.exceptions.ResourceNotFaundException;
import com.Leticia.aprendendoSpring.infrastucture.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public Usuario salvaUsuario(Usuario usuario){
        try {
            emailExistente(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return usuarioRepository.save(usuario);
        }catch (ConflictException e) {
            throw new ConflictException("Email ja cadastrado", e.getCause());
        }
    }

    public void emailExistente(String email){
       try{
           boolean existe = verificaEmailExistente(email);
           if(existe){
               throw new RuntimeException("Email ja cadastrado " + email);
           }
       }catch (ConflictException e){
           throw new ConflictException("Email ja cadastrado ", e.getCause());
       }
    }


    public boolean verificaEmailExistente(String Email){
        return usuarioRepository.existsByEmail(Email);
    }
    public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRepository.findByEmail(email).orElseThrow(
                ()-> new ResourceNotFaundException("Email nao encontrado " + email));
    }
    public void deletaUsuarioPorEmail(String email){
        usuarioRepository.deleteByEmail(email);

    }
}
