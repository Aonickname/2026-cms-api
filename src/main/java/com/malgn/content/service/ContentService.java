package com.malgn.content.service;

import com.malgn.content.domain.Content;
import com.malgn.content.repository.ContentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Sort;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ContentService {

    private final ContentRepository contentRepository;

    // 목록 보기
    public Page<Content> findAll(Pageable pageable) {
        return contentRepository.findAll(pageable);
    }

    // 하나만 보기
    @Transactional
    public Content findById(Long id) {

        contentRepository.updateViewCount(id);

        return contentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("해당 글이 없습니다."));
    }

    // 글 저장하기
    @Transactional
    public Long save(Content content) {
        return contentRepository.save(content).getId();
    }

    // 글 수정하기
    @Transactional
    public void update(Long id, String title, String description) {
        Content content = contentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("수정할 글이 없습니다."));

        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();

        if (!content.getCreateBy().equals(currentUsername) && !isAdmin()) {
            throw new IllegalArgumentException("수정 권한이 없습니다.");
        }

        content.update(title, description);
    }

    // 글 삭제하기
    @Transactional
    public void delete(Long id) {
        Content content = contentRepository.findById(id).orElseThrow();
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();

        if (!content.getCreateBy().equals(currentUsername) && !isAdmin()) {
            throw new IllegalArgumentException("삭제 권한이 없습니다.");
        }
        contentRepository.delete(content);
    }

    private boolean isAdmin() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        if (authentication == null) return false;

        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals("ROLE_ADMIN"));
    }

}
