package nilo.gridam.domain.notice.service;

import nilo.gridam.domain.notice.entity.Notification;

public class NoticeFormatter {

    public String format(Notification notification) {
        String actorName = notification.getActor().getNickname();
        return switch (notification.getNoticeType()) {
            case COMMENT -> actorName + " 님이 댓글을 달았습니다.";
            case COMMENT_LIKE -> actorName + " 님이 댓글을 좋아합니다.";
            case FOLLOW -> actorName + " 님이 팔로우 신청을 했습니다.";
            case FEED -> actorName + " 님이 피드를 생성했습니다.";
            case REACTION -> actorName + " 님이 사용자님의 피드에 " +
                    notification.getActionDetail() + "를 달았습니다.";
        };
    }
}
