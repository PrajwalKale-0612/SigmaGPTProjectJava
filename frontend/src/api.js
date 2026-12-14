const API = 'http://localhost:8081/api';

export async function sendChat(threadId, message) {
  const response = await fetch(`${API}/chat`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ threadId, message })
  });
  const data = await response.json();
  if (!response.ok) throw new Error(data.error || 'Chat request failed');
  return data.reply;
}
export async function getThreads() {
  const response = await fetch(`${API}/thread`);
  if (!response.ok) throw new Error('Could not load chat history');
  return response.json();
}
export async function getMessages(threadId) {
  const response = await fetch(`${API}/thread/${encodeURIComponent(threadId)}`);
  const data = await response.json();
  if (!response.ok) throw new Error(data.error || 'Could not load messages');
  return data;
}
export async function deleteThread(threadId) {
  const response = await fetch(`${API}/thread/${encodeURIComponent(threadId)}`, { method: 'DELETE' });
  const data = await response.json();
  if (!response.ok) throw new Error(data.error || 'Could not delete thread');
  return data;
}
