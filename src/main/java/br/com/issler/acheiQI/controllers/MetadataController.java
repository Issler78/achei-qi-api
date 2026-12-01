package br.com.issler.acheiQI.controllers;

import br.com.issler.acheiQI.dtos.CategoriesResponse;
import br.com.issler.acheiQI.dtos.OptionResponse;
import br.com.issler.acheiQI.dtos.QiAffiliationsResponse;
import br.com.issler.acheiQI.dtos.QiUnitsResponse;
import br.com.issler.acheiQI.enums.itemCategoryEnum;
import br.com.issler.acheiQI.enums.qiAffiliationEnum;
import br.com.issler.acheiQI.enums.qiUnitEnum;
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

    @GetMapping("/qi-units")
    public QiUnitsResponse getQiUnits(){
        List<OptionResponse> qiUnits = Arrays.stream(qiUnitEnum.values())
                .map(qiUnit -> OptionResponse.builder()
                        .label(qiUnit.getValue())
                        .value(qiUnit.name())
                        .build()
                ).toList();

        return QiUnitsResponse.builder().qiUnits(qiUnits).build();
    }

    @GetMapping("/qi-affiliations")
    public QiAffiliationsResponse getQiAffiliations(){
        List<OptionResponse> qiAffiliations = Arrays.stream(qiAffiliationEnum.values())
                .map(qiAffiliation -> OptionResponse.builder()
                        .label(qiAffiliation.getValue())
                        .value(qiAffiliation.name())
                        .build()
                ).toList();

        return QiAffiliationsResponse.builder().qiAffiliations(qiAffiliations).build();
    }
}
