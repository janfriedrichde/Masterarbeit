package de.friedrichjan;

import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.CDI)
public interface ProductMapper {
    ProductDto map(Product product);
}
