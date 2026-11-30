package br.com.issler.acheiQI.dtos;

import lombok.Builder;

@Builder
public record FinderResponse(
        String name,
        String phone,
        String qiAffiliation
) {}
