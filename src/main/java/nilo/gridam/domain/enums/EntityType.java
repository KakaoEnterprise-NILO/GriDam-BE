package nilo.gridam.domain.enums;

import nilo.gridam.domain.avatar.entity.Avatar;
import nilo.gridam.domain.community.entity.Comment;
import nilo.gridam.domain.community.entity.Post;
import nilo.gridam.domain.diary.entity.Diary;
import nilo.gridam.domain.user.entity.User;

import java.util.UUID;


public enum EntityType {

    USER(User.class, UUID.class),
    DIARY(Diary.class, Long.class),
    POST(Post.class, Long.class),

    AVATAR(Avatar.class, Long.class);

    private final Class<?> entityClass;
    private final Class<?> idType;

    EntityType(Class<?> entityClass, Class<?> idType) {
        this.entityClass = entityClass;
        this.idType = idType;
    }

    public Class<?> getEntityClass() {
        return entityClass;
    }

    public Class<?> getIdType() {
        return idType;
    }

    /** entityId(String)을 실제 타입으로 파싱 */
    public Object parseId(String idStr) {
        if (idType.equals(UUID.class)) {
            return UUID.fromString(idStr);
        } else if (idType.equals(Long.class)) {
            return Long.parseLong(idStr);
        } else if (idType.equals(String.class)) {
            return idStr;
        } else {
            throw new IllegalArgumentException("지원하지 않는 ID 타입: " + idType.getSimpleName());
        }
    }
}

