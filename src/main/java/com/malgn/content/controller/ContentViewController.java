package com.malgn.content.controller;

import com.malgn.content.domain.Content;
import com.malgn.content.service.ContentService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ContentViewController {

    private final ContentService contentService;

    @GetMapping("/contents")
    public String getContents(@RequestParam(defaultValue = "0") int page, Model model) {

        Pageable pageable = PageRequest.of(page, 10, Sort.by(Sort.Direction.DESC, "id"));

        Page<Content> contentPage = contentService.findAll(pageable);

        model.addAttribute("articles", contentPage);

        return "contentList";
    }

    @GetMapping("/contents/{id}")
    public String getContent(@PathVariable("id") Long id, Model model) {
        Content content = contentService.findById(id);
        model.addAttribute("article", content);

        return "content";
    }

    @GetMapping("/new-content")
    public String newContent(@RequestParam(value = "id", required = false) Long id, Model model) {

        if (id == null) {
            model.addAttribute("article", new Content());
        } else {
            model.addAttribute("article", contentService.findById(id));
        }

        return "newContent";
    }

}
