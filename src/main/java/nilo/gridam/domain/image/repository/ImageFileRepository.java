package nilo.gridam.domain.image.repository;

import nilo.gridam.domain.diary.entity.Hashtag;
import nilo.gridam.domain.enums.ImageSource;
import nilo.gridam.domain.image.entity.ImageFile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ImageFileRepository extends JpaRepository<ImageFile, Long> {
    Optional<ImageFile> findByApiImageIdAndImageSource(String apiImageId, ImageSource imageSource);
}
