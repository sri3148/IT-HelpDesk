const $ = id => document.getElementById(id);
const say = text => $('message').textContent = text;
// Build elements with textContent so user input is never run as HTML (prevents XSS)
function el(tag, text, cls) {
  const e = document.createElement(tag);
  if (text) e.textContent = text;
  if (cls) e.className = cls;
  return e;
}
async function api(url, method = 'GET', body) {
  const res = await fetch(url, { method, headers: { 'Content-Type': 'application/json' }, body: body && JSON.stringify(body) });
  if (!res.ok) throw new Error(`Request failed (${res.status})`);
  return res.json();
}
async function load() {
  const status = $('filter').value;
  const tickets = await api('/api/incidents' + (status ? `?status=${status}` : ''));
  $('list').replaceChildren(...tickets.map(card));
  if (!tickets.length) $('list').append(el('p', 'No tickets here yet.'));
}
function card(t) {
  const box = el('article', '', t.priority);
  box.append(el('h3', `#${t.id} ${t.title}`),
    el('p', `${t.status}, ${t.priority} priority, ${t.category}, raised by ${t.user.name}`),
    el('p', t.description));
  const history = el('ul');
  t.history.forEach(h => history.append(el('li', `${new Date(h.changedAt).toLocaleString()} ${h.status}: ${h.note}`)));
  box.append(history);
  if (t.status === 'RESOLVED') return box;
  const note = el('input');
  note.placeholder = 'What did you do?';
  box.append(note);
  const actions = t.status === 'PENDING' ? [['Start work', 'IN_PROGRESS'], ['Resolve', 'RESOLVED']] : [['Resolve', 'RESOLVED']];
  actions.forEach(([label, next]) => {
    const b = el('button', label);
    b.onclick = async () => {
      if (!note.value.trim()) return say('Write a note before changing the status.');
      try { await api(`/api/incidents/${t.id}/status`, 'PATCH', { status: next, note: note.value }); say('Ticket updated.'); await load(); }
      catch (e) { say(e.message); }
    };
    box.append(b);
  });
  return box;
}
$('form').onsubmit = async e => {
  e.preventDefault();
  try {
    await api('/api/incidents', 'POST', Object.fromEntries(new FormData(e.target)));
    e.target.reset(); say('Ticket created.'); await load();
  } catch (err) { say(err.message); }
};
$('filter').onchange = () => load().catch(e => say(e.message));
load().catch(e => say(e.message));
