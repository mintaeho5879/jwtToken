package com.green.greengram.entity.feed;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
@EqualsAndHashCode
public class FeedPicIds implements Serializable {
    private long feedId;
    @Column(length=50)
    private String pic;
}
