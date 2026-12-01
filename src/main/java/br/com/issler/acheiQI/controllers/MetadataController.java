package br.com.issler.acheiQI.controllers;

import br.com.issler.acheiQI.dtos.CategoriesResponse;
import br.com.issler.acheiQI.dtos.OptionResponse;
import br.com.issler.acheiQI.enums.itemCategoryEnum;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/v1/metadata")
@RequiredArgsConstructor
public class MetadataController {

    @GetMapping("/categories")
    public CategoriesResponse getCategories() {
        List<OptionResponse> categories = Arrays.stream(itemCategoryEnum.values())
                .map(category -> OptionResponse.builder()
                        .label(category.getValue())
                        .value(category.name())
                        .build()
                ).toList();

        return CategoriesResponse.builder().categories(categories).build();
    }

}
