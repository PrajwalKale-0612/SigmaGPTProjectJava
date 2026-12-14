
package com.example.demo.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.ChatThread;

@Repository
public interface ChatThreadRepository
        extends JpaRepository<ChatThread, Long> {

	@EntityGraph(attributePaths = "messages")
	Optional<ChatThread> findByThreadId(String threadId);

    List<ChatThread> findAllByOrderByUpdatedAtDesc();

    boolean existsByThreadId(String threadId);

    void deleteByThreadId(String threadId);
}
