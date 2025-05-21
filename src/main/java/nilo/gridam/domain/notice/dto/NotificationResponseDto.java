package nilo.gridam.domain.notice.dto;

import lombok.*;
import nilo.gridam.domain.enums.NoticeType;

import java.util.List;

@Getter
@Setter
@Builder
public class NotificationResponseDto {

    @Getter
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class NotiList {
        private List<Noti> notiList;
        private Long nextCursor;
        private boolean hasNext;

        @Getter
        @AllArgsConstructor
        @NoArgsConstructor
        @Builder
        public static class Noti {
            private Long id;
            private NoticeType noticeType;
            private Long entityId;
            private String imageUrl;
            private String message;
            private String content;
            private boolean checked;
            private String createdAt;
        }
    }
}
