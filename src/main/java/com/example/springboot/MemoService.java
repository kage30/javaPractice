package com.example.springboot;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemoService {
    private final MemoRepository memoRepository;

    public MemoService(MemoRepository memoRepository) {
        this.memoRepository = memoRepository;
    }

    public List<Memo> getAllMemos() {
        return memoRepository.findAll();
    }

    public Memo getMemoById(Integer id) {
        return memoRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        "Memo with id " + id + " not found!"));
    }

    public void insertMemo(Memo memo) {
        memoRepository.save(memo);
    }

    public void updateMemo(Integer id, Memo memo) {
        Memo existingMemo = getMemoById(id);
        existingMemo.setTitle(memo.getTitle());
        existingMemo.setContent(memo.getContent());
        memoRepository.save(existingMemo);
    }

    public void deleteMemo(Integer id) {
        if (!memoRepository.existsById(id)) {
            throw new IllegalStateException("Memo with id " + id + " not found!");
        }
        memoRepository.deleteById(id);
    }
}
