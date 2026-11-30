package br.com.issler.acheiQI.dtos;

import lombok.Builder;

import java.util.List;

@Builder
public record ItemsResponse(
        List<ItemResponse> items
) {}
