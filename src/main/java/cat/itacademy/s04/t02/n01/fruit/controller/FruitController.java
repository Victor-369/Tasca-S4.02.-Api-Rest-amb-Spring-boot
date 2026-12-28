package cat.itacademy.s04.t02.n01.fruit.controller;

import cat.itacademy.s04.t02.n01.fruit.dto.FruitDto;
import cat.itacademy.s04.t02.n01.fruit.dto.FruitFromDatabaseDto;
import cat.itacademy.s04.t02.n01.fruit.service.FruitService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class FruitController {
    private final FruitService fruitService;

    public FruitController(FruitService fruitService) {
        this.fruitService = fruitService;
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/fruits")
    public FruitFromDatabaseDto createFruit(@RequestBody FruitDto fruitDto) {
        return this.fruitService.createFruit(fruitDto);
    }
}
