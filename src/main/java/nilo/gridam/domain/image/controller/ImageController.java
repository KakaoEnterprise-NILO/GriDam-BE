package nilo.gridam.domain.image.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import nilo.gridam.domain.image.converter.ImageConverter;
import nilo.gridam.domain.image.dto.ImageRequestDto;
import nilo.gridam.domain.image.dto.ImageResponseDto;
import nilo.gridam.domain.image.entity.ImageFile;
import nilo.gridam.domain.image.service.ImageService;
import nilo.gridam.global.base.ApiResponse;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/image")
@Tag(name = "image", description = "이미지 API 입니다.")
public class ImageController {
    private final ImageService imageService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<ImageResponseDto.ImageUpload> uploadImage(
            @RequestPart(value = "file", required = false) MultipartFile file
    ) throws IOException {
        String imageUrl = imageService.uploadImage(file, null);
        return ApiResponse.onSuccess(ImageConverter.toUploadDto(imageUrl));
    }

    //크롤링한 이미지 (경로) 저장
    @PostMapping(value = "/save")
    public ApiResponse<ImageResponseDto.ImageSave> SaveCrawlingImage(@RequestBody ImageRequestDto.SaveImage request) {
        ImageFile imageFile = imageService.saveCrawlingImage(request);
        return ApiResponse.onSuccess(ImageConverter.toSaveDto(imageFile));
    }
}
