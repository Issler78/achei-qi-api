package br.com.issler.acheiQI.dtos;

import lombok.Builder;

@Builder
public record ItemResponse(
        String id,
        String title,
        String description,
        String imageUrl,
        String location,
        String date,
        String category,
        String qiUnit,
        FinderResponse finder
) {}
