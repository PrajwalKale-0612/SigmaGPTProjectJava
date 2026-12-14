import { useEffect, useState } from 'react';
import { v4 as uuidv4 } from 'uuid';
import Sidebar from './Sidebar.jsx';
import ChatWindow from './ChatWindow.jsx';
import './App.css';
import { getThreads } from './api.js';
export default function App() {
  const [threadId, setThreadId] = useState(uuidv4());
  const [threads, setThreads] = useState([]);
  const [messages, setMessages] = useState([]);
  const [newChat, setNewChat] = useState(true);

  async function refreshThreads() {
    try { setThreads(await getThreads()); } catch (e) { console.error(e); }
  }
  useEffect(() => { refreshThreads(); }, []);

  function createNewChat() {
    setThreadId(uuidv4());
    setMessages([]);
    setNewChat(true);
  }

  return <div className="app">
    <Sidebar threads={threads} currentThreadId={threadId}
      onNewChat={createNewChat}
      onSelectThread={async id => {
        try {
          const loaded = await (await import('./api.js')).getMessages(id);
          setThreadId(id); setMessages(loaded); setNewChat(false);
        } catch (e) { alert(e.message); }
      }}
      onDeleteThread={async id => {
        try {
          const { deleteThread } = await import('./api.js');
          await deleteThread(id);
          if (id === threadId) createNewChat();
          await refreshThreads();
        } catch (e) { alert(e.message); }
      }} />
    <ChatWindow threadId={threadId} messages={messages} setMessages={setMessages}
      newChat={newChat} setNewChat={setNewChat} refreshThreads={refreshThreads} />
  </div>;
}



// import { BrowserRouter, Routes, Route } from "react-router-dom";
// import Registration from "./Registration";
// // import Login from "./Login";
// import Chat2 from "./Chat2";
// function App() {
//     return (
//         <BrowserRouter>
//             <Routes>
//                 <Route path="/" element={<Registration />} />
//                 <Route path="/register" element={<Registration />} />
//                 <Route path="/chat" element={<Chat2/>} />
//                 {/* <Route path="/login" element={<Login/>} /> */}
//                 {/* <Route path="/chat" element={<Chat />} /> */}
//             </Routes>
//         </BrowserRouter>
//     );
// }


