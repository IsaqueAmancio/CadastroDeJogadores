package net.fut.CadastroDeJogadores;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class Controller {


    @GetMapping("/salve")
    public String teste(){
        return "SALVEEEEEE";
    }

}
