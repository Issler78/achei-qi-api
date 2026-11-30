package br.com.issler.acheiQI.database.repositories;

import br.com.issler.acheiQI.database.models.ItemEntity;
import br.com.issler.acheiQI.enums.itemCategoryEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface IItemRepository extends JpaRepository<ItemEntity, UUID> {

    List<ItemEntity> findByCategory(@Param("category") itemCategoryEnum category);
}
