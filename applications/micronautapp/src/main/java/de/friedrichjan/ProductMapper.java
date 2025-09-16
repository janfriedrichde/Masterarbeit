package de.friedrichjan;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.JSR330)
public interface ProductMapper {
    ProductDto map(Product product);
}
