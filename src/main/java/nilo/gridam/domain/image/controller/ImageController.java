package nilo.gridam.domain.image.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.image.converter.ImageConverter;
import nilo.gridam.domain.image.dto.ImageRequestDto;
import nilo.gridam.domain.image.dto.ImageResponseDto;
import nilo.gridam.domain.image.entity.Image;
import nilo.gridam.domain.image.service.ImageService;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/image")
@Tag(name = "image", description = "이미지 API 입니다.")
public class ImageController {
    private final ImageService imageService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<ImageResponseDto.ImageUpload> uploadImage(
            @RequestPart(value = "request", required = false) @Valid ImageRequestDto.ImageUpload request,
            @RequestPart(value = "file", required = false) MultipartFile file
    ) throws IOException {
        Image image = imageService.saveImage(request, file);
        return ApiResponse.onSuccess(ImageConverter.toUploadDto(image));
    }
}
