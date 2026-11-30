package br.com.issler.acheiQI.controllers;

import br.com.issler.acheiQI.database.models.ItemEntity;
import br.com.issler.acheiQI.database.models.UserEntity;
import br.com.issler.acheiQI.dtos.CreateItemDTO;
import br.com.issler.acheiQI.dtos.ItemResponse;
import br.com.issler.acheiQI.dtos.ItemsResponse;
import br.com.issler.acheiQI.dtos.FinderResponse;
import br.com.issler.acheiQI.enums.itemCategoryEnum;
import br.com.issler.acheiQI.services.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.format.DateTimeFormatter;
import java.util.List;

@RestController
@RequestMapping("/v1/items")
@RequiredArgsConstructor
@Validated
public class ItemController {
    private final ItemService itemService;

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public void save(@Valid @RequestBody CreateItemDTO dto, @AuthenticationPrincipal UserEntity user) throws Exception {
        itemService.save(dto, user);
    }

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public ItemsResponse getAll(@RequestParam(required = false) itemCategoryEnum category) {
        List<ItemEntity> items = itemService.getAll(category);
        System.out.println(category);

        List<ItemResponse> itemsResponse = items.stream().map(item -> ItemResponse.builder()
                .id(item.getId().toString())
                .title(item.getTitle())
                .description(item.getDescription())
                .imageUrl(item.getImageUrl())
                .location(item.getLocation())
                .date(item.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")))
                .category(item.getCategory().getValue())
                .qiUnit(item.getQiUnit().getValue())
                .finder(FinderResponse.builder()
                        .name(item.getUser().getName())
                        .phone(item.getUser().getPhone())
                        .qiAffiliation(item.getUser().getAffiliation().getValue())
                        .build())
                .build()).toList();

        return ItemsResponse.builder().items(itemsResponse).build();
    }
}
