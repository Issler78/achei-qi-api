package br.com.issler.acheiQI.utils;

import br.com.issler.acheiQI.enums.itemCategoryEnum;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class StringToItemCategoryConverter implements Converter<String, itemCategoryEnum> {

    @Override
    public itemCategoryEnum convert(String source) {
        if (source == null || source.isBlank()) {
            return null;
        }

        String normalized = source.trim();
        for (itemCategoryEnum category : itemCategoryEnum.values()) {
            if (category.getValue().equalsIgnoreCase(normalized) ||
                    category.name().equalsIgnoreCase(normalized)) {
                return category;
            }
        }

        throw new IllegalArgumentException("Categoria inválida: " + source);
    }
}
