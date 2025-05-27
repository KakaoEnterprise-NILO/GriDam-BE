package nilo.gridam.domain.community.service;

import nilo.gridam.domain.community.dto.FeedReactionsRequestDto;
import nilo.gridam.domain.community.entity.FeedReactions;

import java.util.UUID;

public interface FeedReactionsService {
    public FeedReactions reactToFeed(Long feedId, UUID userId, FeedReactionsRequestDto.ReactToFeed request);
}
