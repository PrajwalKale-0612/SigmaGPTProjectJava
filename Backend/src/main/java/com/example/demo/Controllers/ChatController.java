
package com.example.demo.Controllers;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.ChatMessage;
import com.example.demo.entity.ChatThread;
import com.example.demo.service.ChatService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    // Send message and get AI reply
    @PostMapping("/chat")
    public ResponseEntity<Map<String, String>> sendMessage(
            @RequestBody Map<String, String> request) {

        String threadId = request.get("threadId");
        String message = request.get("message");

        Map<String, String> response =
                chatService.sendMessage(threadId, message);

        return ResponseEntity.ok(response);
    }

    // Get all threads
    @GetMapping("/thread")
    public ResponseEntity<List<ChatThread>> getAllThreads() {

        List<ChatThread> threads = chatService.getAllThreads();

        return ResponseEntity.ok(threads);
    }

    // Get messages of a particular thread
    @GetMapping("/thread/{threadId}")
    public ResponseEntity<List<ChatMessage>> getThreadMessages(
            @PathVariable String threadId) {

        List<ChatMessage> messages =
                chatService.getThreadMessages(threadId);

        return ResponseEntity.ok(messages);
    }

    // Delete a thread
    @DeleteMapping("/thread/{threadId}")
    public ResponseEntity<Map<String, String>> deleteThread(
            @PathVariable String threadId) {

        chatService.deleteThread(threadId);

        return ResponseEntity.ok(
                Map.of("message", "Thread deleted successfully")
        );
    }
}
