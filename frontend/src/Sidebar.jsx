import './Sidebar.css';

export default function Sidebar({ threads, currentThreadId, onNewChat, onSelectThread, onDeleteThread }) {
  return <aside className="sidebar">
    <button className="new-chat" onClick={onNewChat}>＋ <span>New chat</span></button>
    <ul className="history">
      {threads.map(t => <li key={t.threadId} className={t.threadId === currentThreadId ? 'highlighted' : ''}>
        <button className="thread-title" onClick={() => onSelectThread(t.threadId)}>{t.title}</button>
        <button className="delete" aria-label="Delete chat" onClick={() => onDeleteThread(t.threadId)}>×</button>
      </li>)}
    </ul>
    <div className="sign">SigmaGPT</div>
  </aside>;
}
