package com.dailycodework.dreamshops.controller;

import com.dailycodework.dreamshops.dto.ApiResponse;
import com.dailycodework.dreamshops.dto.ImageResponse;
import com.dailycodework.dreamshops.model.Image;
import com.dailycodework.dreamshops.service.ImageService;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("${api.prefix}/images")
public class ImageController {

    private final ImageService imageService;

    public ImageController(ImageService imageService) {
        this.imageService = imageService;
    }

    @PostMapping("/upload")
    public ResponseEntity<ApiResponse> save(@RequestParam List<MultipartFile> files, @RequestParam Long productId) {
        List<ImageResponse> imageRespons = imageService.save(files, productId);
        return ResponseEntity.ok(new ApiResponse("Upload success!", imageRespons));
    }

    @GetMapping("/image/download/{id}")
    public ResponseEntity<Resource> download(@PathVariable Long id) throws SQLException {
        Image image = imageService.getById(id);
        ByteArrayResource resource = new ByteArrayResource(image.getImage().getBytes(1L, (int) image.getImage().length()));
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(image.getFileType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment: filename=\""
                        + image.getFileName() + "\"").body(resource);
    }

    @PostMapping("/image/{id}")
    public ResponseEntity<ApiResponse> update(@RequestBody MultipartFile file, @PathVariable Long id) {
        ImageResponse imageResponse = imageService.update(file, id);
        return ResponseEntity.ok(new ApiResponse("Update Sucess", imageResponse));
    }

    @DeleteMapping("/image/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) {
        imageService.deleteByid(id);
        return ResponseEntity.ok(new ApiResponse("Deleted Sucess", null));
    }

}
