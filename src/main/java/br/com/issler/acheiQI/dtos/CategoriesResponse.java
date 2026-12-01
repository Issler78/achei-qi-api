package br.com.issler.acheiQI.dtos;

import lombok.Builder;

import java.util.List;

@Builder
public record CategoriesResponse(
        List<OptionResponse> categories
) {}
