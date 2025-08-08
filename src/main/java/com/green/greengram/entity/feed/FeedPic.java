package com.green.greengram.entity.feed;

import com.green.greengram.entity.CreatedAt;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@EqualsAndHashCode
public class FeedPic extends CreatedAt {

    @EmbeddedId // 복합키 인데 PK로 쓰겠다는 의미
    private FeedPicIds feedPicIds;

    //관계설정
    @ManyToOne
    @MapsId("feedId")
    @JoinColumn(name="feed_id")
    private Feed feed;
}
