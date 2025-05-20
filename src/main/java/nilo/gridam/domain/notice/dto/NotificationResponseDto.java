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
            private Long entityId;
            private NoticeType noticeType;
            private String title;
            private String message;
            private boolean checked;
            private String createdAt;
        }
    }
}
