package br.com.issler.acheiQI.dtos;

import lombok.Builder;

@Builder
public record OptionResponse(
        String value,
        String label
) {}
