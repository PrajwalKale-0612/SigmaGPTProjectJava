import { useState } from 'react';
import { ScaleLoader } from 'react-spinners';
import ReactMarkdown from 'react-markdown';
import rehypeHighlight from 'rehype-highlight';
import 'highlight.js/styles/github-dark.css';
import { sendChat } from './api.js';
import './ChatWindow.css';

export default function ChatWindow({ threadId, messages, setMessages, newChat, setNewChat, refreshThreads }) {
  const [prompt, setPrompt] = useState('');
  const [loading, setLoading] = useState(false);

  async function submit() {
    const message = prompt.trim();
    if (!message || loading) return;
    setPrompt(''); setNewChat(false); setLoading(true);
    setMessages(old => [...old, { role: 'user', content: message }]);
    try {
      const reply = await sendChat(threadId, message);

      setMessages(old => [
        ...old,
        { role: 'assistant', content: reply }
      ]);

    } catch (e) {
      setMessages(old => [
        ...old,
        { role: 'assistant', content: `Error: ${e.message}` }
      ]);

    } finally {
      await refreshThreads();
      setLoading(false);
    }
  }

  return <main className="chatWindow">
    <header className="navbar"><strong>SigmaGPT</strong><span className="userIcon">U</span></header>
    <section className="chats">
      {newChat && <h1>Start a New Chat!</h1>}
      {messages.map((m, i) => <div key={i} className={m.role === 'user' ? 'userDiv' : 'gptDiv'}>
        {m.role === 'user' ? <p className="userMessage">{m.content}</p> :
          <ReactMarkdown rehypePlugins={[rehypeHighlight]}>{m.content}</ReactMarkdown>}
      </div>)}
      {loading && <div className="loader"><ScaleLoader color="#888" /></div>}
    </section>
    <footer className="chatInput">
      <div className="inputBox">
        <textarea value={prompt} placeholder="Ask anything..." rows="2"
          onChange={e => setPrompt(e.target.value)}
          onKeyDown={e => { if (e.key === 'Enter' && !e.shiftKey) { e.preventDefault(); submit(); } }} />
        <button id="submit" onClick={submit} disabled={loading}>➤</button>
      </div>
      <p className="info">SigmaGPT can make mistakes. Check important info.</p>
    </footer>
  </main>;
}
