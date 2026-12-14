
package com.example.demo.DAO;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.ChatThread;

public interface ChatDao {

    ChatThread saveThread(ChatThread chatThread);

    Optional<ChatThread> getThreadByThreadId(String threadId);

    List<ChatThread> getAllThreads();

    boolean threadExists(String threadId);

    void deleteThread(String threadId);
}
