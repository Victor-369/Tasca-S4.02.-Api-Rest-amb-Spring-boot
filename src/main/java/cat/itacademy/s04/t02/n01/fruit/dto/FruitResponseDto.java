package cat.itacademy.s04.t02.n01.fruit.dto;

import cat.itacademy.s04.t02.n01.fruit.model.Fruit;

public record FruitResponseDto(Long id, String name, int weightInKilos) {
    public static FruitResponseDto from(Fruit fruit) {
        return new FruitResponseDto(fruit.getId(), fruit.getName(), fruit.getWeightInKilos());
    }
}
