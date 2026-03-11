package com.malgn.content.controller;

import com.malgn.content.domain.Content;
import com.malgn.content.service.ContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/contents")
@RequiredArgsConstructor
public class ContentController {

    private final ContentService contentService;

    @GetMapping
    public Page<Content> getList(Pageable pageable) {

        return contentService.findAll(pageable);
    }

    @PostMapping
    public Long create(@RequestBody Content content) {
        return contentService.save(content);
    }

    @GetMapping("/{id}")
    public Content getDetail(@PathVariable("id") Long id) {
        return contentService.findById(id);
    }

    @PutMapping("/{id}")
    public String update(@PathVariable("id") Long id, @RequestBody Content content) {
        contentService.update(id, content.getTitle(), content.getDescription());

        return "수정이 완료되었습니다.";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable("id") Long id) {
        contentService.delete(id);

        return "삭제가 완료되었습니다.";
    }
}
