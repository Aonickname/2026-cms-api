package com.malgn.content.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "contents")
@Getter
//@NoArgsConstructor(access = AccessLevel.PROTECTED)
@NoArgsConstructor
public class Content extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private Long viewCount = 0L;

    @Builder
    public Content(String title, String description) {
        this.title = title;
        this.description = description;
        this.viewCount = 0L;
    }

    public void addViewCount() {
        this.viewCount++;
    }

    public void update(String title, String description) {
        this.title = title;
        this.description = description;
    }
}
