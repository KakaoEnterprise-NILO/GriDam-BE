package nilo.gridam.domain.avatar.converter;

import nilo.gridam.domain.avatar.dto.AvatarRequestDto;
import nilo.gridam.domain.avatar.entity.Avatar;
import nilo.gridam.domain.user.dto.ChildRequestDto;
import nilo.gridam.domain.user.entity.Child;

public class AvatarConverter {

    public static Avatar toAvatar(Child child, String avatarName) {
        return Avatar.builder()
                .child(child)
                .name(avatarName)
                .build();
    }

    public static AvatarRequestDto.GenerateAvatar toAvatarRequest(ChildRequestDto.ChildSignUp request) {
        return AvatarRequestDto.GenerateAvatar.builder()
                .color(request.getColor())
                .animal(request.getAnimal())
                .hobby(request.getHobby())
                .build();
    }
}
