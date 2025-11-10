package br.com.Futenilson.Futenilson;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class Controller {

    @GetMapping("home")
    public String acessoInicial(){
        return "Acesso Inicial";
    }

    @PostMapping("provisorio")
    public String postAlgo(){
        return "Acesso post";
    }

    @DeleteMapping("deleteprov")
    public String deleteAlgo(){
        return "Acesso Delete";
    }

}
