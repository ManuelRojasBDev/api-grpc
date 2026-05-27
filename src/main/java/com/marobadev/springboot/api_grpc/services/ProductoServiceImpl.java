package com.marobadev.springboot.api_grpc.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.grpc.server.service.GrpcService;

import com.google.protobuf.Empty;
import com.marobadev.springboot.api_grpc.mapper.ProductoMapper;
import com.marobadev.springboot.api_grpc.model.Producto;
import com.marobadev.springboot.api_grpc.proto.ProductoProto;
import com.marobadev.springboot.api_grpc.repositories.ProductoRepository;
import com.marobadev.springboot.api_grpc.proto.ProductoServiceGrpc;

import io.grpc.Status;
import io.grpc.stub.StreamObserver;

@GrpcService
public class ProductoServiceImpl extends ProductoServiceGrpc.ProductoServiceImplBase {

    @Autowired
    private ProductoRepository repo;

    @Autowired
    private ProductoMapper mapper;

    @Override
    public void createProducto(ProductoProto.Producto req, StreamObserver<ProductoProto.Producto> resp) {
        Producto saved = repo.save(mapper.toEntity(req));
        resp.onNext(mapper.toProto(saved));
        resp.onCompleted();
    }

    @Override
    public void getProducto(ProductoProto.ProductoId req, StreamObserver<ProductoProto.Producto> resp) {
        Optional<Producto> p = repo.findById(req.getId());

        if (p.isEmpty()) {
            resp.onError(Status.NOT_FOUND
                        .withDescription("Producto no encontrado con Id:" + req.getId())
                        .asRuntimeException()
                    );
            return;
        }
        resp.onNext(mapper.toProto(p.get()));
        resp.onCompleted();
    }

    @Override
    public void updateProducto(ProductoProto.Producto req, StreamObserver<ProductoProto.Producto> resp) {
        Optional<Producto> p = repo.findById(req.getId());

        if (p.isEmpty()) {
            resp.onError(Status.NOT_FOUND
                        .withDescription("Producto no encontrado con Id:" + req.getId())
                        .asRuntimeException()
                    );
            return;
        }
        Producto updated = repo.save(mapper.toEntity(req));
        resp.onNext(mapper.toProto(updated));
        resp.onCompleted();
    }

    @Override
    public void deleteProducto(ProductoProto.ProductoId req, StreamObserver<ProductoProto.Producto> resp) {
        Optional<Producto> p = repo.findById(req.getId());

        if (p.isEmpty()) {
            resp.onError(Status.NOT_FOUND
                        .withDescription("Producto no encontrado con Id:" + req.getId())
                        .asRuntimeException()
                    );
            return;
        }
        repo.deleteById(req.getId());
        resp.onNext(mapper.toProto(p.get()));
        resp.onCompleted();
    }

    @Override
    public void getAllProductos(Empty req, StreamObserver<ProductoProto.Productos> resp) {
        List<ProductoProto.Producto> productos = 
            repo.findAll().stream().map(mapper::toProto).collect(Collectors.toList());

        resp.onNext(ProductoProto.Productos.newBuilder().addAllItems(productos).build());
        resp.onCompleted();
    }
}