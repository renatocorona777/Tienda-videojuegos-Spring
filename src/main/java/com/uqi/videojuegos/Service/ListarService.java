package com.uqi.videojuegos.Service;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller

public class ListarService {
    @RequestMapping("/")
    public String ListarVideojuego(){
        //Busqueda de los juegos
        return "listado";
    

    }
}
