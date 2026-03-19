package org.example;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.io.IOException;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class StorageService {
    private final ObjectMapper mapper;

    public StorageService(ObjectMapper mapper) {
        this.mapper = mapper;
    }

    public void exportPizzas(List<Pizza> pizzas, String filePath) throws IOException {
        List<Pizza> sortedPizzas = pizzas.stream()
                .sorted(Comparator.comparingDouble(Pizza::getPrice))
                .collect(Collectors.toList());

        mapper.writeValue(new File(filePath), sortedPizzas);
    }

    public List<Pizza> importPizzas(String filePath) throws IOException {
        return mapper.readValue(new File(filePath), new TypeReference<List<Pizza>>() {});
    }
}