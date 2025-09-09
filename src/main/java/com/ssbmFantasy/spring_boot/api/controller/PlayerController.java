package com.ssbmFantasy.spring_boot.api.controller;

import com.ssbmFantasy.spring_boot.api.model.Player;
import com.ssbmFantasy.spring_boot.service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;


@RestController
public class PlayerController {
    private PlayerService playerService;

    @Autowired
    public PlayerController(PlayerService playerService){
        this.playerService = playerService;
    }
    @CrossOrigin(origins = "http://localhost:5173")
    @GetMapping("/player")
    public Player getPlayer(@RequestParam Integer seed){
        Optional player = playerService.getPlayer(seed);
        if(player.isPresent()) return (Player) player.get();
        return null;
    }
}
