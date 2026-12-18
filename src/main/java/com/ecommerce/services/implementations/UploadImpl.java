package com.ecommerce.services.implementations;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.models.Product;
import com.ecommerce.repositories.IProductRepository;
import com.ecommerce.services.interfaces.IUploadServices;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
public class UploadImpl implements IUploadServices {

    private final Path uploadPath;
    private final IProductRepository productR;

    public UploadImpl(
            @Value("${app.upload.dir:uploads}") String uploadDir,
            IProductRepository productR) {

        this.uploadPath = Paths.get(uploadDir)
                .toAbsolutePath()
                .normalize();

        this.productR = productR;

        init();
    }

    private void init() {
        try {
            if (Files.notExists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
        } catch (IOException e) {
            throw new RuntimeException("upload_invalid_create", e);
        }
    }

    @Override
    public String saveImage(MultipartFile file, Integer id) throws Exception {
        log.debug("saveImage {}", id);

        Assert.isTrue(!file.isEmpty(), () -> "upload_empty");

        Product product = productR.findById(id)
                .orElseThrow(() -> new EcommerceException("prodotto not found"));

        String uniqueName = buildFileName(file);

        Path destinationFile = uploadPath.resolve(uniqueName).normalize();

        log.debug("uniqueName: {}", uniqueName);

        try {
            Files.copy(
                    file.getInputStream(),
                    destinationFile,
                    StandardCopyOption.REPLACE_EXISTING
            );

            log.debug("After copy");

            product.setImage(uniqueName);

            productR.save(product);

        } catch (IOException e) {
            throw new EcommerceException("upload_save_error");
        }

        return uniqueName;
    }

    @Override
    public String buildUrl(String filename) {

        return ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .pathSegment("images", filename)
                .build()
                .encode()
                .toUriString();
    }

    /*
     * Normalize internal file name
     */
    private String buildFileName(MultipartFile file) {

        String original = file.getOriginalFilename();

        if (original == null || original.isBlank()) {
            original = "image";
        }

        original = original.replace("\\", "/");

        original = original.substring(original.lastIndexOf("/") + 1);

        String originalName = original.trim().replaceAll("\\s+", "_");

        int extensionIndex = originalName.lastIndexOf(".");

        String extension = "";

        if (extensionIndex > 0) {
            extension = originalName.substring(extensionIndex);
            originalName = originalName.substring(0, extensionIndex);
        }

        return originalName + "-" + UUID.randomUUID() + extension;
    }

}
