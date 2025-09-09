package com.ssbmFantasy.spring_boot.service;

import com.ssbmFantasy.spring_boot.api.model.Player;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PlayerService {
    private List<Player> list;

    public PlayerService(){
        list = new ArrayList<>();
        list.add(new Player("zain", 1, "Marth"));
        list.add(new Player("cody", 2, "Fox"));
        list.add(new Player("hbox", 3, "Puff"));
    }
    public Optional<Player> getPlayer(Integer seed) {
        Optional optional = Optional.empty();
        for (Player player: list) {
            if(player.getRank()==seed) return optional.of(player);
        }
        return optional;
    }
}
