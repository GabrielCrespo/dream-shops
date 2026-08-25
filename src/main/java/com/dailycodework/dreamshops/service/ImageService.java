package com.dailycodework.dreamshops.service;

import com.dailycodework.dreamshops.dto.ImageResponse;
import com.dailycodework.dreamshops.exception.ResourceNotFoundException;
import com.dailycodework.dreamshops.model.Image;
import com.dailycodework.dreamshops.model.Product;
import com.dailycodework.dreamshops.repository.ImageRepository;
import com.dailycodework.dreamshops.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.sql.rowset.serial.SerialBlob;
import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Service
public class ImageService {

    private final ImageRepository imageRepository;

    private final ProductRepository productRepository;

    public ImageService(ImageRepository imageRepository, ProductRepository productRepository) {
        this.imageRepository = imageRepository;
        this.productRepository = productRepository;
    }

    public Image getById(Long id) {
        return imageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found!"));
    }

    public List<ImageResponse> save(List<MultipartFile> files, Long productId) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not fount with id: " + productId));

        List<ImageResponse> imageRespons = new ArrayList<>();

        for (MultipartFile file : files) {

            try {

                Image image = new Image();
                image.setFileName(file.getOriginalFilename());
                image.setFileType(file.getContentType());
                image.setImage(new SerialBlob(file.getBytes()));
                image.setProduct(product);

                image = imageRepository.save(image);

                String downloadUrl = "/api/v1/images/image/download/" + image.getId();
                image.setDownloadUrl(downloadUrl);

                image = imageRepository.save(image);

                imageRespons.add(new ImageResponse(image.getId(), image.getFileName(), image.getDownloadUrl()));

            } catch (IOException | SQLException e) {
                throw new RuntimeException(e);
            }
        }

        return imageRespons;
    }

    public ImageResponse update(MultipartFile file, Long id) {

        Image image = imageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Image not found!"));

        try {
            image.setFileName(file.getOriginalFilename());
            image.setFileType(file.getContentType());
            image.setImage(new SerialBlob(file.getBytes()));
            image = imageRepository.save(image);

            return new ImageResponse(image.getId(), image.getFileName(), image.getDownloadUrl());
        } catch (IOException | SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void deleteByid(Long id) {
        imageRepository.findById(id).ifPresentOrElse(imageRepository::delete,
                () -> {
                    throw new ResourceNotFoundException("Image not found with id: " + id);
                });
    }

}
