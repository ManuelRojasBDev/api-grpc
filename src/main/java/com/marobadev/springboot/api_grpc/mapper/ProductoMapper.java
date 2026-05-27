package com.marobadev.springboot.api_grpc.mapper;

import org.springframework.stereotype.Component;

import com.marobadev.springboot.api_grpc.model.Producto;
import com.marobadev.springboot.api_grpc.proto.ProductoProto;

@Component
public class ProductoMapper {

    public Producto toEntity(ProductoProto.Producto p) {     
        return new Producto(
            p.getId(), 
            p.getNombre(), 
            p.getDescripcion(), 
            p.getPrecio()
        ); 
    }

    public ProductoProto.Producto toProto(Producto p) {
        return ProductoProto.Producto.newBuilder()
            .setId(p.getId())
            .setNombre(p.getNombre())
            .setDescripcion(p.getDescripcion())
            .setPrecio(p.getPrecio())
            .build();
    }
}
