package cat.itacademy.s04.t02.n01.fruit.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import static cat.itacademy.s04.t02.n01.fruit.model.Fruit.MAX_NAME_LENGTH;

public record FruitRequestDto(@NotBlank @Size(max = MAX_NAME_LENGTH) String name, @Positive int weightInKilos) { }
