package com.Leticia.aprendendoSpring.controller;

import com.Leticia.aprendendoSpring.business.UsuarioService;
import com.Leticia.aprendendoSpring.controller.dtos.UsuarioDto;
import com.Leticia.aprendendoSpring.infrastucture.entity.Usuario;
import com.Leticia.aprendendoSpring.infrastucture.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.net.Authenticator;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final AuthenticationManager  authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping

    public ResponseEntity<Usuario> salvaUsuario(@RequestBody Usuario usuario){
         return ResponseEntity.ok(usuarioService.salvaUsuario(usuario));
    }
    @PostMapping("/login")

    public String login(@RequestBody UsuarioDto usuarioDto){
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(usuarioDto.getEmail(),
                        usuarioDto.getSenha())
        );
        return "Bearer" + jwtUtil.generateToken(authentication.getName());
    }
    @GetMapping
    public  ResponseEntity<Usuario> buscarUsuarioPorEmail(@RequestParam("email") String email){
        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }
    @DeleteMapping("/{email}")
    public ResponseEntity<Void>deletaUsuarioPorEmail(@PathVariable String email){
        usuarioService.deletaUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }
}
