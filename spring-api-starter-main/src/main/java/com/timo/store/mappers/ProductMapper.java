package com.timo.store.mappers;

import com.timo.store.dtos.*;
import com.timo.store.entities.Product;
import com.timo.store.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "category.id", target = "categoryId")
    ProductDto toDto(Product product);

    Product toEntity(RegisterProductRequest request);
    void update(UpdateProductRequest request, @MappingTarget Product product);

}
