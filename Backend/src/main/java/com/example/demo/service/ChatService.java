//
//package com.example.demo.service;
//
//import java.util.HashMap;
//import java.util.List;
//import java.util.Map;
//import java.util.Optional;
//import java.util.UUID;
//
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//
//import com.example.demo.DAO.ChatDao;
//import com.example.demo.entity.ChatMessage;
//import com.example.demo.entity.ChatThread;
//
//@Service
//public class ChatService {
//
//    private final ChatDao chatDao;
//    private final OpenAIService openAIService;
//
//    public ChatService(ChatDao chatDao, OpenAIService openAIService) {
//        this.chatDao = chatDao;
//        this.openAIService = openAIService;
//    }
//
//    // Send message and get AI reply
////    @Transactional
//    public Map<String, String> sendMessage(String threadId, String userMessage) {
//
//        if (userMessage == null || userMessage.trim().isEmpty()) {
//            throw new IllegalArgumentException("Message cannot be empty");
//        }
//
//        // Find existing thread or create new thread
//        ChatThread chatThread = chatDao
//                .getThreadByThreadId(threadId)
//                .orElseGet(() -> new ChatThread(
//                        threadId == null || threadId.isBlank()
//                                ? UUID.randomUUID().toString()
//                                : threadId
//                ));
//
//        // Set title for first message
//        if (chatThread.getMessages().isEmpty()) {
//            String title = userMessage.trim();
//
//            if (title.length() > 40) {
//                title = title.substring(0, 40) + "...";
//            }
//
//            chatThread.setTitle(title);
//        }
//
////        // Save user message
////        ChatMessage userChat = new ChatMessage("user", userMessage);
////        chatThread.addMessage(userChat);
////
////        chatDao.saveThread(chatThread);
////
////        // Get AI response
////        String aiReply = openAIService.getAIResponse(userMessage);
//        
//        
//        
//     // Save user message
//        ChatMessage userChat = new ChatMessage("user", userMessage);
//
//        chatThread.addMessage(userChat);
//
//        chatDao.saveThread(chatThread);
//
//        // Fetch complete conversation history
//        ChatThread updatedThread = chatDao
//                .getThreadByThreadId(chatThread.getThreadId())
//                .orElseThrow(() -> new RuntimeException("Thread not found"));
//
//        // Send complete history to OpenAI
//        String aiReply = openAIService.getAIResponse(
//                updatedThread.getMessages()
//        );
//
//        // Save assistant message
//        ChatMessage assistantChat = new ChatMessage("assistant", aiReply);
//        chatThread.addMessage(assistantChat);
//
//        chatDao.saveThread(chatThread);
//
//        // Return response to frontend
//        Map<String, String> response = new HashMap<>();
//        response.put("reply", aiReply);
//
//        return response;
//    }
//
//    // Get all chat threads
//    @Transactional(readOnly = true)
//    public List<ChatThread> getAllThreads() {
//        return chatDao.getAllThreads();
//    }
//
//    // Get messages of a particular thread
//    @Transactional(readOnly = true)
//    public List<ChatMessage> getThreadMessages(String threadId) {
//
//        Optional<ChatThread> optionalThread =
//                chatDao.getThreadByThreadId(threadId);
//
//        if (optionalThread.isEmpty()) {
//            throw new RuntimeException("Chat thread not found");
//        }
//
//        return optionalThread.get().getMessages();
//    }
//
//    // Delete a thread
//    @Transactional
//    public void deleteThread(String threadId) {
//
//        if (!chatDao.threadExists(threadId)) {
//            throw new RuntimeException("Chat thread not found");
//        }
//
//        chatDao.deleteThread(threadId);
//    }
//}





package com.example.demo.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.DAO.ChatDao;
import com.example.demo.entity.ChatMessage;
import com.example.demo.entity.ChatThread;

@Service
public class ChatService {

    private final ChatDao chatDao;
    private final GeminiService geminiService;

    public ChatService(
            ChatDao chatDao,
            GeminiService geminiService) {

        this.chatDao = chatDao;
        this.geminiService = geminiService;
    }

    // Send message and get AI reply
    public Map<String, String> sendMessage(
            String threadId,
            String userMessage) {

        if (userMessage == null || userMessage.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Message cannot be empty");
        }

        // Find existing thread or create new thread
        ChatThread chatThread = chatDao
                .getThreadByThreadId(threadId)
                .orElseGet(() -> new ChatThread(
                        threadId == null || threadId.isBlank()
                                ? UUID.randomUUID().toString()
                                : threadId
                ));

        // Set title for first message
        if (chatThread.getMessages().isEmpty()) {

            String title = userMessage.trim();

            if (title.length() > 40) {
                title = title.substring(0, 40) + "...";
            }

            chatThread.setTitle(title);
        }

        // Save user message
        ChatMessage userChat =
                new ChatMessage("user", userMessage);

        chatThread.addMessage(userChat);

        chatDao.saveThread(chatThread);

        // Fetch complete conversation history
        ChatThread updatedThread = chatDao
                .getThreadByThreadId(chatThread.getThreadId())
                .orElseThrow(() ->
                        new RuntimeException("Thread not found"));

        // Send history to Gemini
        String aiReply = geminiService.getGeminiResponse(
                updatedThread.getMessages()
        );

        // Save assistant message
        ChatMessage assistantChat =
                new ChatMessage("assistant", aiReply);

        updatedThread.addMessage(assistantChat);

        chatDao.saveThread(updatedThread);

        // Return response to frontend
        Map<String, String> response = new HashMap<>();

        response.put("reply", aiReply);

        return response;
    }

    // Get all chat threads
    @Transactional(readOnly = true)
    public List<ChatThread> getAllThreads() {

        return chatDao.getAllThreads();
    }

    // Get messages of a particular thread
    @Transactional(readOnly = true)
    public List<ChatMessage> getThreadMessages(
            String threadId) {

        Optional<ChatThread> optionalThread =
                chatDao.getThreadByThreadId(threadId);

        if (optionalThread.isEmpty()) {
            throw new RuntimeException("Chat thread not found");
        }

        return optionalThread.get().getMessages();
    }

    // Delete a thread
    @Transactional
    public void deleteThread(String threadId) {

        if (!chatDao.threadExists(threadId)) {
            throw new RuntimeException("Chat thread not found");
        }

        chatDao.deleteThread(threadId);
    }
}



