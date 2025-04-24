package nilo.gridam.domain.user.converter;

import nilo.gridam.domain.avatar.entity.Avatar;
import nilo.gridam.domain.user.dto.ChildRequestDto;
import nilo.gridam.domain.user.dto.ChildResponseDto;
import nilo.gridam.domain.user.entity.Child;
import nilo.gridam.domain.user.entity.Family;

import java.util.UUID;

public class ChildConverter {

    public static Child toChild(ChildRequestDto.ChildSignUp request, Family family) {
        return Child.builder()
                .id(UUID.randomUUID())
                .family(family)
                .name(request.getName())
                .age(request.getAge())
                .gender(request.getGender())
                .build();
    }

    public static ChildResponseDto.SignUp toChildSignUpDto(Child child, Avatar avatar) {
        return ChildResponseDto.SignUp.builder()
                .id(child.getId())
                .familyCode(child.getFamily().getCode())
                .avatarUrl(avatar.getImage().getUrl())
                .build();
    }
}
