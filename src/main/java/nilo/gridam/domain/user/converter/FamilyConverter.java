package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.user.entity.Family;

import java.util.UUID;

public class FamilyConverter {

    public static Family toFamily() {
        return Family.builder()
                .code(UUID.randomUUID().toString().substring(0, 6)) // 예시: 6자리 랜덤 코드
                .build();
    }
}
