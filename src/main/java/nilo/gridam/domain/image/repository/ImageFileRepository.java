package nilo.gridam.domain.image.repository;

import nilo.gridam.domain.enums.ImageSource;
import nilo.gridam.domain.image.entity.ImageFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.awt.*;
import java.util.Optional;

public interface ImageFileRepository extends JpaRepository<ImageFile, Long> {
    Optional<ImageFile> findByApiImageIdAndImageSource(String apiImageId, ImageSource imageSource);

    @Query(value = "SELECT * FROM image_file WHERE keyword = :keyword ORDER BY RAND() LIMIT 1", nativeQuery = true)
    Optional<ImageFile> findRandomImageByKeyword(@Param("keyword") String keyword);
}
