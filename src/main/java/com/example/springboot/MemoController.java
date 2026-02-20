package com.example.springboot;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/memos")
public class MemoController {

    private final MemoService memoService;

    public MemoController(MemoService memoService) {
        this.memoService = memoService;
    }

    @GetMapping
    public List<Memo> getMemos() {
        return memoService.getAllMemos();
    }

    @GetMapping("{id}")
    public Memo getMemoById(@PathVariable Integer id) {
        return memoService.getMemoById(id);
    }

    @PostMapping
    public void addNewMemo(@RequestBody Memo memo) {
        memoService.insertMemo(memo);
    }

    @PutMapping("{id}")
    public void updateMemo(@PathVariable Integer id, @RequestBody Memo memo) {
        memoService.updateMemo(id, memo);
    }

    @DeleteMapping("{id}")
    public void deleteMemo(@PathVariable Integer id) {
        memoService.deleteMemo(id);
    }
}
