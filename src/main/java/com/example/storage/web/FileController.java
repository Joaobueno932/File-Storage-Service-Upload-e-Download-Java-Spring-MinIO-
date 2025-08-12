package com.example.storage.web;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@RestController
@RequestMapping("/files")
public class FileController {
    private final Path root;

    public FileController(@Value("${storage.dir:uploads}") String dir) throws IOException {
        this.root = Paths.get(dir);
        Files.createDirectories(root);
    }

    @PostMapping(value="/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String upload(@RequestPart("file") MultipartFile file) throws IOException {
        Path dest = root.resolve(file.getOriginalFilename());
        Files.copy(file.getInputStream(), dest, StandardCopyOption.REPLACE_EXISTING);
        return dest.getFileName().toString();
    }

    @GetMapping("/{name}")
    public ResponseEntity<byte[]> download(@PathVariable String name) throws IOException {
        Path p = root.resolve(name);
        byte[] bytes = Files.readAllBytes(p);
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + p.getFileName())
            .contentType(MediaType.APPLICATION_OCTET_STREAM)
            .body(bytes);
    }

    @DeleteMapping("/{name}")
    public void delete(@PathVariable String name) throws IOException {
        Files.deleteIfExists(root.resolve(name));
    }
}
