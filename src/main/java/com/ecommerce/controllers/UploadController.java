package com.ecommerce.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ecommerce.dtos.output.ResponseDTO;
import com.ecommerce.exceptions.EcommerceException;
import com.ecommerce.services.interfaces.IUploadServices;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("rest/utilities")
public class UploadController {

    private final IUploadServices uplS;

    @PostMapping(value = "/admin/upload", consumes = "multipart/form-data")
    public ResponseEntity<ResponseDTO> uploadImage(
            @RequestParam MultipartFile file,
            @RequestParam Integer id) throws Exception {

        ResponseDTO r = new ResponseDTO();

        // Controllo del content type
        if (file.getContentType() == null ||
                !file.getContentType().startsWith("image/")) {

            throw new EcommerceException("upload_invalid");
        }

        r.setMsg(uplS.saveImage(file, id));

        return ResponseEntity.status(HttpStatus.OK).body(r);
    }

    @GetMapping("/public/getUrl")
    public ResponseEntity<ResponseDTO> getUrl(
            @RequestParam(required = true) String filename) throws Exception {

        ResponseDTO r = new ResponseDTO();

        r.setMsg(uplS.buildUrl(filename));

        return ResponseEntity.ok(r);
    }

}
