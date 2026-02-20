package com.example.springboot;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MemoWebController {

    private final MemoService memoService;

    public MemoWebController(MemoService memoService) {
        this.memoService = memoService;
    }

    @GetMapping("/")
    public String listMemos(Model model) {
        model.addAttribute("memos", memoService.getAllMemos());
        return "list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("memo", new Memo());
        return "form";
    }

    @PostMapping("/create")
    public String createMemo(@ModelAttribute Memo memo) {
        memoService.insertMemo(memo);
        return "redirect:/";
    }

    @GetMapping("/{id}")
    public String showMemoDetail(@PathVariable Integer id, Model model) {
        model.addAttribute("memo", memoService.getMemoById(id));
        return "detail";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Integer id, Model model) {
        model.addAttribute("memo", memoService.getMemoById(id));
        return "form";
    }

    @PostMapping("/{id}/update")
    public String updateMemo(@PathVariable Integer id, @ModelAttribute Memo memo) {
        memoService.updateMemo(id, memo);
        return "redirect:/";
    }

    @PostMapping("/{id}/delete")
    public String deleteMemo(@PathVariable Integer id) {
        memoService.deleteMemo(id);
        return "redirect:/";
    }
}
