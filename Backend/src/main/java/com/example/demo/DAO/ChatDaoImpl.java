
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.ChatThread;
import com.example.demo.repository.ChatThreadRepository;

@Repository
@Transactional
public class ChatDaoImpl implements ChatDao {

    private final ChatThreadRepository chatThreadRepository;

    public ChatDaoImpl(ChatThreadRepository chatThreadRepository) {
        this.chatThreadRepository = chatThreadRepository;
    }

    @Override
    public ChatThread saveThread(ChatThread chatThread) {
        return chatThreadRepository.save(chatThread);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ChatThread> getThreadByThreadId(String threadId) {
        return chatThreadRepository.findByThreadId(threadId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ChatThread> getAllThreads() {
        return chatThreadRepository.findAllByOrderByUpdatedAtDesc();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean threadExists(String threadId) {
        return chatThreadRepository.existsByThreadId(threadId);
    }

    @Override
    public void deleteThread(String threadId) {
        chatThreadRepository.deleteByThreadId(threadId);
    }
}
