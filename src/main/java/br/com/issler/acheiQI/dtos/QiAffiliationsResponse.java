package br.com.issler.acheiQI.dtos;

import lombok.Builder;

import java.util.List;

@Builder
public record QiAffiliationsResponse(
        List<OptionResponse> qiAffiliations
) {}
