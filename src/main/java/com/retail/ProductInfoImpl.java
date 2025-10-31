package com.retail;

import ecommerce.ProductInfoGrpc.ProductInfoImplBase;
import ecommerce.ProductInfoOuterClass.Product;
import ecommerce.ProductInfoOuterClass.ProductId;
import io.grpc.stub.StreamObserver;

public class ProductInfoImpl extends ProductInfoImplBase{

    @Override
    public void addProduct(Product request, StreamObserver<ProductId> responseObserver) {
        // TODO Auto-generated method stub
        super.addProduct(request, responseObserver);
    }

    @Override
    public void getProduto(ProductId request, StreamObserver<Product> responseObserver) {
        // TODO Auto-generated method stub
        super.getProduto(request, responseObserver);
    }
    
}
