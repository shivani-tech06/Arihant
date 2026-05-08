package com.example.arihant.service;

import com.example.arihant.dto.TirthankaraRequest;
import com.example.arihant.entity.Tirthankara;
import com.example.arihant.repository.TirthankaraRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TirthankaraService {

    private final TirthankaraRepository tirthankaraRepository;

    // CREATE
    public Tirthankara createTirthankara(
            TirthankaraRequest request
    ) {

        Tirthankara tirthankara =
                new Tirthankara();

        tirthankara.setName(request.getName());

        tirthankara.setSymbolName(
                request.getSymbolName()
        );

        tirthankara.setBirthplace(
                request.getBirthplace()
        );

        tirthankara.setNirvanaPlace(
                request.getNirvanaPlace()
        );

        return tirthankaraRepository.save(
                tirthankara
        );
    }

    // GET ALL
    public List<Tirthankara> getAllTirthankaras() {

        return tirthankaraRepository.findAll();
    }

    // GET BY ID
    public Tirthankara getTirthankaraById(
            Long id
    ) {

        return tirthankaraRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Tirthankara not found"
                        )
                );
    }

    // UPDATE
    public Tirthankara updateTirthankara(
            Long id,
            TirthankaraRequest request
    ) {

        Tirthankara existingTirthankara =
                getTirthankaraById(id);

        existingTirthankara.setName(
                request.getName()
        );

        existingTirthankara.setSymbolName(
                request.getSymbolName()
        );

        existingTirthankara.setBirthplace(
                request.getBirthplace()
        );

        existingTirthankara.setNirvanaPlace(
                request.getNirvanaPlace()
        );


        return tirthankaraRepository.save(
                existingTirthankara
        );
    }

    // DELETE
    public void deleteTirthankara(Long id) {

        Tirthankara tirthankara =
                getTirthankaraById(id);

        tirthankaraRepository.delete(
                tirthankara
        );
    }
}