// Rezo — Liquid Glass Music Web App (Phone-Optimized + Offline Recovery)
const COUNTRIES = [
  { code: 'us', name: 'United States', flag: '🇺🇸' },
  { code: 'in', name: 'India', flag: '🇮🇳' },
  { code: 'gb', name: 'United Kingdom', flag: '🇬🇧' },
  { code: 'jp', name: 'Japan', flag: '🇯🇵' },
  { code: 'kr', name: 'South Korea', flag: '🇰🇷' },
  { code: 'br', name: 'Brazil', flag: '🇧🇷' },
  { code: 'ca', name: 'Canada', flag: '🇨🇦' },
  { code: 'de', name: 'Germany', flag: '🇩🇪' },
  { code: 'fr', name: 'France', flag: '🇫🇷' },
  { code: 'au', name: 'Australia', flag: '🇦🇺' },
  { code: 'ng', name: 'Nigeria', flag: '🇳🇬' },
  { code: 'mx', name: 'Mexico', flag: '🇲🇽' },
];

const CATEGORIES = [
  // Mainstream Genres
  { id: 'pop', name: 'Pop', group: 'genre', emoji: '✨', grad: 'linear-gradient(135deg,#ec4899,#8b5cf6)', q: 'pop hits 2026' },
  { id: 'hiphop', name: 'Hip-Hop/Rap', group: 'genre', emoji: '🎤', grad: 'linear-gradient(135deg,#f97316,#b91c1c)', q: 'hip hop rap' },
  { id: 'rnb', name: 'R&B / Soul', group: 'genre', emoji: '💜', grad: 'linear-gradient(135deg,#6366f1,#4c1d95)', q: 'rnb soul' },
  { id: 'bollywood', name: 'Bollywood & Indian', group: 'genre', emoji: '🎬', grad: 'linear-gradient(135deg,#f59e0b,#dc2626)', q: 'bollywood hits' },
  { id: 'dhh', name: 'Desi Hip-Hop', group: 'genre', emoji: '🔥', grad: 'linear-gradient(135deg,#ef4444,#7c2d12)', q: 'desi hip hop punjabi rap' },
  { id: 'kpop', name: 'K-Pop', group: 'genre', emoji: '💫', grad: 'linear-gradient(135deg,#d946ef,#3b82f6)', q: 'k-pop' },
  { id: 'jpop', name: 'J-Pop', group: 'genre', emoji: '🌸', grad: 'linear-gradient(135deg,#fb7185,#f472b6)', q: 'j-pop anime' },
  { id: 'afrobeats', name: 'Afrobeats', group: 'genre', emoji: '🥁', grad: 'linear-gradient(135deg,#10b981,#f59e0b)', q: 'afrobeats' },
  { id: 'latin', name: 'Latin & Reggaeton', group: 'genre', emoji: '💃', grad: 'linear-gradient(135deg,#eab308,#ea580c)', q: 'reggaeton latin hits' },
  { id: 'edm', name: 'Electronic & Dance', group: 'genre', emoji: '⚡', grad: 'linear-gradient(135deg,#06b6d4,#2563eb)', q: 'electronic dance edm' },
  { id: 'rock', name: 'Rock', group: 'genre', emoji: '🎸', grad: 'linear-gradient(135deg,#dc2626,#1f2937)', q: 'rock hits' },
  { id: 'indie', name: 'Indie & Alt', group: 'genre', emoji: '🌿', grad: 'linear-gradient(135deg,#14b8a6,#0f766e)', q: 'indie alternative' },
  { id: 'jazz', name: 'Jazz', group: 'genre', emoji: '🎷', grad: 'linear-gradient(135deg,#b45309,#1e3a8a)', q: 'jazz classics' },
  { id: 'classical', name: 'Classical', group: 'genre', emoji: '🎻', grad: 'linear-gradient(135deg,#64748b,#334155)', q: 'classical piano' },
  { id: 'movies', name: 'Movie Soundtracks', group: 'genre', emoji: '🍿', grad: 'linear-gradient(135deg,#0ea5e9,#1e1b4b)', q: 'movie soundtrack ost' },
  // Niche & Underground
  { id: 'phonk', name: 'Phonk', group: 'niche', emoji: '🏎️', grad: 'linear-gradient(135deg,#a855f7,#4c1d95)', q: 'phonk drift' },
  { id: 'hyperpop', name: 'Hyperpop', group: 'niche', emoji: '🫧', grad: 'linear-gradient(135deg,#22d3ee,#e879f9)', q: 'hyperpop' },
  { id: 'lofi', name: 'Lo-Fi Beats', group: 'niche', emoji: '☕', grad: 'linear-gradient(135deg,#818cf8,#312e81)', q: 'lofi beats chill' },
  { id: 'synthwave', name: 'Synthwave', group: 'niche', emoji: '🌆', grad: 'linear-gradient(135deg,#f43f5e,#7e22ce)', q: 'synthwave retrowave' },
  { id: 'amapiano', name: 'Amapiano', group: 'niche', emoji: '🌍', grad: 'linear-gradient(135deg,#22c55e,#0d9488)', q: 'amapiano' },
  { id: 'drill', name: 'UK Drill', group: 'niche', emoji: '🖤', grad: 'linear-gradient(135deg,#475569,#0f172a)', q: 'uk drill' },
  { id: 'shoegaze', name: 'Shoegaze', group: 'niche', emoji: '🌫️', grad: 'linear-gradient(135deg,#60a5fa,#475569)', q: 'shoegaze dream pop' },
  { id: 'citypop', name: 'City Pop', group: 'niche', emoji: '🌃', grad: 'linear-gradient(135deg,#38bdf8,#f472b6)', q: 'japanese city pop' },
  { id: 'dnb', name: 'Drum & Bass', group: 'niche', emoji: '🔊', grad: 'linear-gradient(135deg,#10b981,#064e3b)', q: 'drum and bass' },
  { id: 'techno', name: 'Techno & House', group: 'niche', emoji: '🪩', grad: 'linear-gradient(135deg,#3b82f6,#1d4ed8)', q: 'house techno dj' },
  { id: 'ambient', name: 'Ambient', group: 'niche', emoji: '🌌', grad: 'linear-gradient(135deg,#334155,#0f172a)', q: 'ambient soundscape' },
  // Moods & Activities
  { id: 'chill', name: 'Chill', group: 'mood', emoji: '🌊', grad: 'linear-gradient(135deg,#0284c7,#0f766e)', q: 'chill vibes' },
  { id: 'workout', name: 'Workout', group: 'mood', emoji: '💪', grad: 'linear-gradient(135deg,#ef4444,#f97316)', q: 'workout gym hype' },
  { id: 'latenight', name: 'Late Night Drive', group: 'mood', emoji: '🌙', grad: 'linear-gradient(135deg,#1e3a8a,#581c87)', q: 'late night drive' },
  { id: 'focus', name: 'Focus & Study', group: 'mood', emoji: '🎧', grad: 'linear-gradient(135deg,#0d9488,#1e40af)', q: 'study focus instrumental' },
  { id: 'party', name: 'Party', group: 'mood', emoji: '🎉', grad: 'linear-gradient(135deg,#ec4899,#f59e0b)', q: 'party dance hits' },
  { id: 'throwbacks', name: 'Throwbacks', group: 'mood', emoji: '📼', grad: 'linear-gradient(135deg,#f59e0b,#9333ea)', q: '2000s 90s throwback hits' },
  { id: 'djmix', name: 'DJ Mixes', group: 'mood', emoji: '🎛️', grad: 'linear-gradient(135deg,#6366f1,#ec4899)', q: 'dj mix set' },
  { id: 'gaming', name: 'Gaming', group: 'mood', emoji: '🎮', grad: 'linear-gradient(135deg,#7c3aed,#06b6d4)', q: 'gaming phonk edm' },
  { id: 'sleep', name: 'Sleep', group: 'mood', emoji: '💤', grad: 'linear-gradient(135deg,#312e81,#0f172a)', q: 'sleep ambient piano' },
];

// Fallback artwork SVG generator so images never break offline
function makeArt(label, c1 = '#8b5cf6', c2 = '#ec4899') {
  const safe = String(label || 'R').slice(0, 2).toUpperCase().replace(/[<>&]/g, '');
  const svg = `<svg xmlns='http://www.w3.org/2000/svg' width='300' height='300'><defs><linearGradient id='g' x1='0' y1='0' x2='1' y2='1'><stop offset='0%' stop-color='${c1}'/><stop offset='100%' stop-color='${c2}'/></linearGradient></defs><rect width='300' height='300' rx='36' fill='url(#g)'/><text x='150' y='175' font-family='sans-serif' font-weight='800' font-size='96' fill='rgba(255,255,255,0.88)' text-anchor='middle'>${safe}</text></svg>`;
  return 'data:image/svg+xml;charset=utf-8,' + encodeURIComponent(svg);
}

const FALLBACK_TRACKS = [
  { id: 'fb1', title: 'Midnight Glass', artist: 'Rezo Select', album: 'Neon Horizons (2026)', art: makeArt('MG', '#2563eb', '#9333ea'), previewUrl: '' },
  { id: 'fb2', title: 'Velvet Highway', artist: 'Kairo & Luna', album: 'After Hours Drive', art: makeArt('VH', '#ec4899', '#f97316'), previewUrl: '' },
  { id: 'fb3', title: 'Drift Protocol', artist: 'MXZI Style', album: 'Phonk Energy Vol. 4', art: makeArt('DP', '#7c3aed', '#1e1b4b'), previewUrl: '' },
  { id: 'fb4', title: 'Starlight Cinema', artist: 'Aarav Sound', album: 'Blockbuster OST 2026', art: makeArt('SC', '#f59e0b', '#dc2626'), previewUrl: '' },
  { id: 'fb5', title: 'Echoes of 2009', artist: 'Retro Wave', album: 'Going Back Viral', art: makeArt('09', '#06b6d4', '#3b82f6'), previewUrl: '' },
  { id: 'fb6', title: 'Club Solaris (DJ Mix)', artist: 'DJ Nova', album: 'Continuous Set 01', art: makeArt('DJ', '#10b981', '#0f766e'), previewUrl: '' },
  { id: 'fb7', title: 'Golden Hour Lo-Fi', artist: 'Rain & Tape', album: 'Study Sessions', art: makeArt('GH', '#818cf8', '#312e81'), previewUrl: '' },
  { id: 'fb8', title: 'Tokyo Rain 1986', artist: 'City Lights', album: 'City Pop Gems', art: makeArt('TR', '#fb7185', '#6366f1'), previewUrl: '' },
];

// Persistent On-Device State
const state = {
  country: localStorage.getItem('rezo_country') || 'us',
  liked: JSON.parse(localStorage.getItem('rezo_liked') || '[]'),
  playlists: JSON.parse(localStorage.getItem('rezo_playlists') || '[]'),
  recent: JSON.parse(localStorage.getItem('rezo_recent') || '[]'),
  recentSearches: JSON.parse(localStorage.getItem('rezo_searches') || '[]'),
  queue: [],
  queueIdx: -1,
  currentTrack: null,
  isPlaying: false,
  shuffle: false,
  repeat: false,
  activeTab: 'home',
  prevTab: 'home',
  chartMode: 'songs',
  libFilter: 'all',
  catFilter: 'all',
  currentPlaylistId: null,
  synthTimer: null,
  synthCtx: null,
  synthActive: false,
  topSongs: [],
  topAlbums: [],
};

function saveState() {
  localStorage.setItem('rezo_country', state.country);
  localStorage.setItem('rezo_liked', JSON.stringify(state.liked));
  localStorage.setItem('rezo_playlists', JSON.stringify(state.playlists));
  localStorage.setItem('rezo_recent', JSON.stringify(state.recent.slice(0, 30)));
  localStorage.setItem('rezo_searches', JSON.stringify(state.recentSearches.slice(0, 8)));
}

function getCountryObj() {
  return COUNTRIES.find(c => c.code === state.country) || COUNTRIES[0];
}

// Connection toast (never blocks the app!)
function showNetToast(text, isOffline = false, showRetry = false) {
  const el = document.getElementById('netToast');
  document.getElementById('netText').textContent = text;
  document.getElementById('netDot').classList.toggle('offline', isOffline);
  document.getElementById('netRetryBtn').classList.toggle('hidden', !showRetry);
  el.classList.remove('hidden');
  clearTimeout(window._toastTimer);
  if (!isOffline) window._toastTimer = setTimeout(() => el.classList.add('hidden'), 2600);
}

// Bulletproof iTunes Search API fetch with timeout + fallback
async function fetchItunes(term, entity = 'song', limit = 16, country = state.country) {
  const url = `https://itunes.apple.com/search?term=${encodeURIComponent(term)}&country=${country}&media=music&entity=${entity}&limit=${limit}`;
  const ctrl = new AbortController();
  const timer = setTimeout(() => ctrl.abort(), 6000);
  try {
    const res = await fetch(url, { signal: ctrl.signal });
    clearTimeout(timer);
    if (!res.ok) throw new Error('HTTP ' + res.status);
    const data = await res.json();
    const items = (data.results || []).map((r, i) => ({
      id: String(r.trackId || r.collectionId || `${term}-${i}`),
      title: r.trackName || r.collectionName || 'Untitled',
      artist: r.artistName || 'Unknown Artist',
      album: r.collectionName || r.primaryGenreName || '',
      art: (r.artworkUrl100 || '').replace('100x100bb', '400x400bb') || makeArt(r.trackName || 'R'),
      previewUrl: r.previewUrl || '',
      isAlbum: entity === 'album',
    }));
    if (items.length) return { items, live: true };
    throw new Error('Empty');
  } catch (e) {
    clearTimeout(timer);
    return { items: FALLBACK_TRACKS.map((t, i) => ({ ...t, id: `${term}-fb-${i}` })), live: false };
  }
}

// Web Audio gentle ambient preview fallback (so Play ALWAYS works even offline)
function stopSynth() {
  if (state.synthTimer) { clearInterval(state.synthTimer); state.synthTimer = null; }
  state.synthActive = false;
}
function startSynth() {
  stopSynth();
  try {
    if (!state.synthCtx) state.synthCtx = new (window.AudioContext || window.webkitAudioContext)();
    if (state.synthCtx.state === 'suspended') state.synthCtx.resume();
    state.synthActive = true;
    const notes = [261.63, 329.63, 392.00, 493.88, 392.00, 329.63];
    let step = 0;
    const playChord = () => {
      if (!state.isPlaying || !state.synthActive) return;
      const now = state.synthCtx.currentTime;
      const osc = state.synthCtx.createOscillator();
      const gain = state.synthCtx.createGain();
      osc.type = 'sine';
      osc.frequency.setValueAtTime(notes[step % notes.length], now);
      gain.gain.setValueAtTime(0.001, now);
      gain.gain.exponentialRampToValueAtTime(0.06, now + 0.25);
      gain.gain.exponentialRampToValueAtTime(0.001, now + 1.3);
      osc.connect(gain);
      gain.connect(state.synthCtx.destination);
      osc.start(now);
      osc.stop(now + 1.4);
      step++;
    };
    playChord();
    state.synthTimer = setInterval(playChord, 1200);
  } catch (_) {}
}

// Audio Player Controller
const audio = document.getElementById('audioEl');

function isLiked(id) { return state.liked.some(t => t.id === id); }
function toggleLike(track, e) {
  if (e) e.stopPropagation();
  const idx = state.liked.findIndex(t => t.id === track.id);
  if (idx >= 0) state.liked.splice(idx, 1);
  else state.liked.unshift(track);
  saveState();
  updatePlayerUI();
  renderLibrary();
  document.querySelectorAll(`.track-like[data-id="${CSS.escape(track.id)}"]`).forEach(btn => {
    const liked = isLiked(track.id);
    btn.classList.toggle('liked', liked);
    btn.textContent = liked ? '♥' : '♡';
  });
}

function playTrack(track, queue = null, sourceLabel = 'REZO MUSIC') {
  if (!track) return;
  if (queue && queue.length) {
    state.queue = queue;
    state.queueIdx = Math.max(0, queue.findIndex(t => t.id === track.id));
  } else if (!state.queue.length) {
    state.queue = [track];
    state.queueIdx = 0;
  }
  state.currentTrack = track;
  state.isPlaying = true;
  document.getElementById('npSource').textContent = sourceLabel;

  // Save to Recently Played
  state.recent = [track, ...state.recent.filter(t => t.id !== track.id)].slice(0, 30);
  saveState();
  renderRecentHome();

  stopSynth();
  if (track.previewUrl) {
    audio.src = track.previewUrl;
    audio.play().catch(() => {
      document.getElementById('npAudioBadge').textContent = 'Ambient Preview (Offline)';
      startSynth();
    });
    document.getElementById('npAudioBadge').textContent = '30s Live Preview';
  } else {
    audio.pause();
    audio.removeAttribute('src');
    document.getElementById('npAudioBadge').textContent = 'Ambient Preview (Cached)';
    startSynth();
  }
  updatePlayerUI();
}

function togglePlay() {
  if (!state.currentTrack) return;
  state.isPlaying = !state.isPlaying;
  if (state.isPlaying) {
    if (state.currentTrack.previewUrl && audio.src) audio.play().catch(() => startSynth());
    else startSynth();
  } else {
    audio.pause();
    stopSynth();
  }
  updatePlayerUI();
}

function nextTrack() {
  if (!state.queue.length) return;
  if (state.shuffle) state.queueIdx = Math.floor(Math.random() * state.queue.length);
  else state.queueIdx = (state.queueIdx + 1) % state.queue.length;
  playTrack(state.queue[state.queueIdx], state.queue);
}
function prevTrack() {
  if (!state.queue.length) return;
  state.queueIdx = (state.queueIdx - 1 + state.queue.length) % state.queue.length;
  playTrack(state.queue[state.queueIdx], state.queue);
}

audio.addEventListener('timeupdate', () => {
  const dur = audio.duration || 30;
  const pct = Math.min(100, (audio.currentTime / dur) * 100);
  document.getElementById('miniProgressFill').style.width = pct + '%';
  document.getElementById('npSeek').value = pct;
  document.getElementById('npCurrentTime').textContent = fmtTime(audio.currentTime);
  document.getElementById('npDuration').textContent = fmtTime(dur);
});
audio.addEventListener('ended', () => {
  if (state.repeat) playTrack(state.currentTrack, state.queue);
  else nextTrack();
});
document.getElementById('npSeek').addEventListener('input', (e) => {
  const dur = audio.duration || 30;
  audio.currentTime = (Number(e.target.value) / 100) * dur;
});

function fmtTime(s) {
  const m = Math.floor(s / 60);
  const sec = Math.floor(s % 60);
  return `${m}:${sec < 10 ? '0' : ''}${sec}`;
}

function updatePlayerUI() {
  const t = state.currentTrack;
  const mini = document.getElementById('miniPlayer');
  if (!t) { mini.classList.add('hidden'); return; }
  mini.classList.remove('hidden');
  document.getElementById('miniArt').src = t.art;
  document.getElementById('miniTitle').textContent = t.title;
  document.getElementById('miniArtist').textContent = t.artist;
  document.getElementById('miniPlayBtn').textContent = state.isPlaying ? '⏸' : '▶';

  document.getElementById('npArt').src = t.art;
  document.getElementById('npBackdrop').style.backgroundImage = `url('${t.art}')`;
  document.getElementById('npTitle').textContent = t.title;
  document.getElementById('npArtist').textContent = t.artist;
  document.getElementById('npPlayBtn').textContent = state.isPlaying ? '⏸' : '▶';
  const liked = isLiked(t.id);
  const npLike = document.getElementById('npLikeBtn');
  npLike.textContent = liked ? '♥' : '♡';
  npLike.classList.toggle('liked', liked);
  document.getElementById('npViz').classList.toggle('playing', state.isPlaying);
  document.getElementById('npShuffleBtn').classList.toggle('active', state.shuffle);
  document.getElementById('npRepeatBtn').classList.toggle('active', state.repeat);
  renderQueuePanel();
}

function renderQueuePanel() {
  const list = document.getElementById('npQueueList');
  list.innerHTML = '';
  state.queue.slice(state.queueIdx + 1, state.queueIdx + 12).forEach(t => {
    list.appendChild(createTrackRow(t, state.queue));
  });
}

// Reusable UI Builders
function createTrackRow(track, queue, rank = null) {
  const row = document.createElement('div');
  row.className = 'track-row';
  const liked = isLiked(track.id);
  row.innerHTML = `
    <img class="track-art" src="${track.art}" alt="" loading="lazy" />
    ${rank !== null ? `<span class="track-rank">${rank}</span>` : ''}
    <div class="track-meta">
      <div class="track-title">${escapeHtml(track.title)}</div>
      <div class="track-artist">${escapeHtml(track.artist)}</div>
    </div>
    <button class="track-like ${liked ? 'liked' : ''}" data-id="${escapeHtml(track.id)}" aria-label="Like">${liked ? '♥' : '♡'}</button>
  `;
  row.addEventListener('click', () => playTrack(track, queue));
  row.querySelector('.track-like').addEventListener('click', (e) => toggleLike(track, e));
  return row;
}

function createAlbumCard(item, queue, badge = '') {
  const card = document.createElement('div');
  card.className = 'album-card';
  card.innerHTML = `
    ${badge ? `<span class="album-badge">${escapeHtml(badge)}</span>` : ''}
    <img class="album-art" src="${item.art}" alt="" loading="lazy" />
    <div class="album-title">${escapeHtml(item.title)}</div>
    <div class="album-sub">${escapeHtml(item.artist)}</div>
  `;
  card.addEventListener('click', () => playTrack(item, queue));
  return card;
}

function escapeHtml(s) {
  return String(s || '').replace(/[&<>"']/g, m => ({ '&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;' }[m]));
}

// Navigation
function switchTab(tabId) {
  state.prevTab = state.activeTab;
  state.activeTab = tabId;
  document.querySelectorAll('.tab-panel').forEach(p => p.classList.remove('active'));
  const target = document.getElementById(`tab-${tabId}`) || document.getElementById(tabId);
  if (target) target.classList.add('active');
  document.querySelectorAll('.nav-btn').forEach(b => b.classList.toggle('active', b.dataset.tab === tabId));
  window.scrollTo({ top: 0, behavior: 'smooth' });
}

document.querySelectorAll('.nav-btn').forEach(btn => {
  btn.addEventListener('click', () => switchTab(btn.dataset.tab));
});

// Load All Home & New Feeds
async function loadFeeds() {
  const c = getCountryObj();
  document.getElementById('countryLabel').textContent = c.name;
  document.querySelectorAll('.country-label-mirror').forEach(el => el.textContent = c.name);
  document.getElementById('spotlightHeading').textContent = `New in ${c.name}`;
  document.getElementById('topSongsHeading').textContent = `Top Songs: ${c.name}`;
  document.getElementById('top2026Sub').textContent = `This year's biggest albums in ${c.name}`;
  document.getElementById('newChartsHeading').textContent = `Top Charts: ${c.name}`;

  renderQuickPicks();
  renderRecentHome();

  const [topS, topA, movies, dj, retro] = await Promise.all([
    fetchItunes(`top hits ${c.name}`, 'song', 16, c.code),
    fetchItunes(`top albums 2026 ${c.name}`, 'album', 10, c.code),
    fetchItunes(c.code === 'in' ? 'bollywood movie soundtrack' : 'movie soundtrack ost', 'song', 10, c.code),
    fetchItunes('dj mix club house', 'song', 10, c.code),
    fetchItunes('90s 2000s classic hits', 'song', 10, c.code),
  ]);

  state.topSongs = topS.items;
  state.topAlbums = topA.items;

  if (topS.live) showNetToast(`Live • ${c.name}`, false, false);
  else showNetToast('Using Cached Catalog', true, true);

  // Spotlight Hero Cards
  const heroHtml = (items, gradList) => items.slice(0, 4).map((t, i) => {
    const el = document.createElement('div');
    el.className = 'hero-card';
    el.style.background = gradList[i % gradList.length];
    el.innerHTML = `
      <img class="hero-art" src="${t.art}" alt="" loading="lazy" />
      <div>
        <div class="hero-badge">NEW IN ${escapeHtml(c.name.toUpperCase())}</div>
        <div class="hero-title">${escapeHtml(t.title)}</div>
        <div class="hero-sub">${escapeHtml(t.artist)}</div>
      </div>`;
    el.addEventListener('click', () => playTrack(t, items, `SPOTLIGHT • ${c.name.toUpperCase()}`));
    return el;
  });

  const grads = [
    'linear-gradient(135deg, rgba(59,130,246,0.82), rgba(139,92,246,0.72))',
    'linear-gradient(135deg, rgba(236,72,153,0.8), rgba(249,115,22,0.72))',
    'linear-gradient(135deg, rgba(16,185,129,0.78), rgba(14,165,233,0.72))',
  ];
  const sp = document.getElementById('spotlightCarousel');
  sp.innerHTML = '';
  heroHtml(topS.items, grads).forEach(el => sp.appendChild(el));

  const nh = document.getElementById('newHeroCarousel');
  nh.innerHTML = '';
  heroHtml([...topA.items].reverse(), grads.slice().reverse()).forEach(el => nh.appendChild(el));

  // Apple Music 4-Row Ranked Chart Columns
  const cols = document.getElementById('topSongsColumns');
  cols.innerHTML = '';
  for (let i = 0; i < Math.min(12, topS.items.length); i += 4) {
    const col = document.createElement('div');
    col.className = 'chart-col';
    topS.items.slice(i, i + 4).forEach((t, j) => col.appendChild(createTrackRow(t, topS.items, i + j + 1)));
    cols.appendChild(col);
  }

  // Top 2026 Carousel
  fillCarousel('top2026Carousel', topA.items, '2026');
  fillCarousel('newReleasesCarousel', topS.items.slice(4, 14), 'NEW');
  fillCarousel('movieAlbumsCarousel', movies.items, 'OST');
  fillCarousel('updatedPlaylistsCarousel', topA.items.slice(0, 8), 'UPDATED');
  fillCarousel('djMixesCarousel', dj.items, 'DJ MIX');
  fillCarousel('throwbacksCarousel', retro.items, 'VIRAL');
  renderNewChartsList();
  renderNewGenreStrip();
}

function fillCarousel(id, items, badge = '') {
  const wrap = document.getElementById(id);
  wrap.innerHTML = '';
  items.forEach(item => wrap.appendChild(createAlbumCard(item, items, badge)));
}

function renderNewChartsList() {
  const list = document.getElementById('newChartsList');
  list.innerHTML = '';
  const items = state.chartMode === 'songs' ? state.topSongs : state.topAlbums;
  items.slice(0, 8).forEach((t, i) => list.appendChild(createTrackRow(t, items, i + 1)));
}

function renderQuickPicks() {
  const qp = document.getElementById('quickPicksGrid');
  const picks = [
    { name: 'Liked Songs', art: makeArt('♥', '#fa2d48', '#9333ea'), fn: () => { state.libFilter = 'liked'; renderLibrary(); switchTab('library'); } },
    { name: 'Phonk Energy', art: makeArt('PH', '#a855f7', '#312e81'), fn: () => openCategory(CATEGORIES.find(c => c.id === 'phonk')) },
    { name: 'Movie Albums', art: makeArt('OS', '#f59e0b', '#dc2626'), fn: () => openCategory(CATEGORIES.find(c => c.id === 'movies')) },
    { name: 'DJ Mixes', art: makeArt('DJ', '#06b6d4', '#2563eb'), fn: () => openCategory(CATEGORIES.find(c => c.id === 'djmix')) },
    { name: 'Throwbacks', art: makeArt('90', '#f97316', '#9333ea'), fn: () => openCategory(CATEGORIES.find(c => c.id === 'throwbacks')) },
    { name: 'Late Night', art: makeArt('LN', '#1e3a8a', '#581c87'), fn: () => openCategory(CATEGORIES.find(c => c.id === 'latenight')) },
  ];
  qp.innerHTML = '';
  picks.forEach(p => {
    const btn = document.createElement('button');
    btn.className = 'qp-card glass-surface';
    btn.innerHTML = `<img class="qp-art" src="${p.art}" alt="" /><span class="qp-title">${p.name}</span>`;
    btn.addEventListener('click', p.fn);
    qp.appendChild(btn);
  });
}

function renderRecentHome() {
  const wrap = document.getElementById('recentHomeCarousel');
  const items = state.recent.length ? state.recent : FALLBACK_TRACKS;
  fillCarousel('recentHomeCarousel', items.slice(0, 10));
}

function renderNewGenreStrip() {
  const strip = document.getElementById('newGenreStrip');
  strip.innerHTML = '';
  CATEGORIES.slice(0, 12).forEach(cat => {
    const b = document.createElement('button');
    b.className = 'mini-genre-pill';
    b.style.background = cat.grad;
    b.textContent = `${cat.emoji} ${cat.name}`;
    b.addEventListener('click', () => openCategory(cat));
    strip.appendChild(b);
  });
}

// Search & Category Box Grid
function renderCategoryGrid() {
  const grid = document.getElementById('categoryBoxGrid');
  grid.innerHTML = '';
  const list = state.catFilter === 'all' ? CATEGORIES : CATEGORIES.filter(c => c.group === state.catFilter);
  list.forEach(cat => {
    const box = document.createElement('div');
    box.className = 'cat-box';
    box.style.background = cat.grad;
    const tag = cat.group === 'niche' ? 'Niche' : (cat.group === 'mood' ? 'Mood' : 'Genre');
    box.innerHTML = `<span class="cat-box-tag">${tag}</span><span class="cat-box-title">${escapeHtml(cat.name)}</span><span class="cat-box-emoji">${cat.emoji}</span>`;
    box.addEventListener('click', () => openCategory(cat));
    grid.appendChild(box);
  });
}

async function openCategory(cat) {
  if (!cat) return;
  document.querySelectorAll('.tab-panel').forEach(p => p.classList.remove('active'));
  document.getElementById('view-category').classList.add('active');
  const hero = document.getElementById('catHeroCard');
  hero.style.background = cat.grad;
  hero.innerHTML = `<h1>${escapeHtml(cat.name)}</h1><p>Essential mixes, albums & trending tracks</p>`;
  const songsWrap = document.getElementById('catSongsList');
  songsWrap.innerHTML = '<p style="color:var(--text-dim);padding:12px;">Loading tracks…</p>';
  const res = await fetchItunes(cat.q, 'song', 15);
  fillCarousel('catAlbumsCarousel', res.items.slice(0, 8), cat.name);
  songsWrap.innerHTML = '';
  res.items.forEach(t => songsWrap.appendChild(createTrackRow(t, res.items)));
  document.getElementById('catPlayBtn').onclick = () => playTrack(res.items[0], res.items, cat.name.toUpperCase());
  document.getElementById('catShuffleBtn').onclick = () => {
    const rnd = res.items[Math.floor(Math.random() * res.items.length)];
    state.shuffle = true;
    playTrack(rnd, res.items, cat.name.toUpperCase());
  };
}

let searchTimer = null;
const searchInput = document.getElementById('searchInput');
searchInput.addEventListener('input', () => {
  const q = searchInput.value.trim();
  document.getElementById('clearSearchBtn').classList.toggle('hidden', !q);
  clearTimeout(searchTimer);
  if (!q) {
    document.getElementById('searchResultsView').classList.add('hidden');
    document.getElementById('browseCategoriesView').classList.remove('hidden');
    return;
  }
  searchTimer = setTimeout(() => runSearch(q), 320);
});
document.getElementById('clearSearchBtn').addEventListener('click', () => {
  searchInput.value = '';
  searchInput.dispatchEvent(new Event('input'));
});

async function runSearch(q) {
  document.getElementById('browseCategoriesView').classList.add('hidden');
  const wrap = document.getElementById('searchResultsView');
  wrap.classList.remove('hidden');
  wrap.innerHTML = '<p style="color:var(--text-dim);padding:12px;">Searching…</p>';
  state.recentSearches = [q, ...state.recentSearches.filter(x => x.toLowerCase() !== q.toLowerCase())].slice(0, 8);
  saveState();
  renderRecentSearches();
  const [albums, songs] = await Promise.all([
    fetchItunes(q, 'album', 8),
    fetchItunes(q, 'song', 14),
  ]);
  wrap.innerHTML = `
    <section class="section"><h2>Albums</h2><div id="srAlbums" class="snap-carousel album-carousel"></div></section>
    <section class="section"><h2>Songs</h2><div id="srSongs" class="track-list"></div></section>
  `;
  fillCarousel('srAlbums', albums.items);
  const sl = document.getElementById('srSongs');
  songs.items.forEach(t => sl.appendChild(createTrackRow(t, songs.items)));
}

function renderRecentSearches() {
  const wrap = document.getElementById('recentSearchesWrap');
  if (!state.recentSearches.length) { wrap.classList.add('hidden'); return; }
  wrap.classList.remove('hidden');
  wrap.innerHTML = '';
  state.recentSearches.forEach(q => {
    const b = document.createElement('button');
    b.className = 'filter-chip';
    b.textContent = q;
    b.addEventListener('click', () => { searchInput.value = q; searchInput.dispatchEvent(new Event('input')); });
    wrap.appendChild(b);
  });
}

// Library & Playlists
function renderLibrary() {
  const wrap = document.getElementById('libraryContent');
  wrap.innerHTML = '';
  if (state.libFilter === 'all' || state.libFilter === 'liked') {
    const card = document.createElement('div');
    card.className = 'lib-card glass-surface';
    card.innerHTML = `<div class="lib-icon" style="background:linear-gradient(135deg,#fa2d48,#9333ea)">♥</div><div class="track-meta"><div class="track-title">Liked Songs</div><div class="track-artist">${state.liked.length} tracks saved privately</div></div>`;
    card.addEventListener('click', () => openVirtualPlaylist('Liked Songs', state.liked));
    wrap.appendChild(card);
  }
  if (state.libFilter === 'all' || state.libFilter === 'playlists') {
    state.playlists.forEach(pl => {
      const card = document.createElement('div');
      card.className = 'lib-card glass-surface';
      card.innerHTML = `<div class="lib-icon" style="background:linear-gradient(135deg,#3b82f6,#06b6d4)">♫</div><div class="track-meta"><div class="track-title">${escapeHtml(pl.name)}</div><div class="track-artist">${pl.tracks.length} tracks</div></div>`;
      card.addEventListener('click', () => openVirtualPlaylist(pl.name, pl.tracks, pl.id));
      wrap.appendChild(card);
    });
  }
  if (state.libFilter === 'all' || state.libFilter === 'recent') {
    const card = document.createElement('div');
    card.className = 'lib-card glass-surface';
    card.innerHTML = `<div class="lib-icon" style="background:linear-gradient(135deg,#f59e0b,#ef4444)">↺</div><div class="track-meta"><div class="track-title">Recently Played</div><div class="track-artist">${state.recent.length} tracks</div></div>`;
    card.addEventListener('click', () => openVirtualPlaylist('Recently Played', state.recent));
    wrap.appendChild(card);
  }
  if (state.libFilter === 'liked' && !state.liked.length) {
    wrap.innerHTML += `<div class="empty-state glass-surface"><h3>No liked songs yet</h3><p>Tap the heart on any song to save it privately on this device.</p><button class="accent-pill" onclick="switchTab('search')">Explore Music</button></div>`;
  }
}

function openVirtualPlaylist(name, tracks, plId = null) {
  state.currentPlaylistId = plId;
  document.querySelectorAll('.tab-panel').forEach(p => p.classList.remove('active'));
  document.getElementById('view-playlist').classList.add('active');
  document.getElementById('plHeader').innerHTML = `<h1 class="page-title">${escapeHtml(name)}</h1><p class="section-sub">${tracks.length} tracks</p>`;
  document.getElementById('plDeleteBtn').classList.toggle('hidden', !plId);
  const list = document.getElementById('plSongsList');
  list.innerHTML = tracks.length ? '' : '<div class="empty-state glass-surface"><p>This playlist is empty.</p></div>';
  tracks.forEach(t => list.appendChild(createTrackRow(t, tracks)));
  document.getElementById('plPlayBtn').onclick = () => tracks.length && playTrack(tracks[0], tracks, name.toUpperCase());
  document.getElementById('plShuffleBtn').onclick = () => {
    if (!tracks.length) return;
    state.shuffle = true;
    playTrack(tracks[Math.floor(Math.random() * tracks.length)], tracks, name.toUpperCase());
  };
  document.getElementById('plDeleteBtn').onclick = () => {
    state.playlists = state.playlists.filter(p => p.id !== plId);
    saveState();
    renderLibrary();
    switchTab('library');
  };
}

// Modals & Event Wiring
function openCountryModal() {
  const list = document.getElementById('countryList');
  list.innerHTML = '';
  COUNTRIES.forEach(c => {
    const b = document.createElement('button');
    b.className = 'country-item' + (c.code === state.country ? ' active' : '');
    b.textContent = `${c.flag} ${c.name}`;
    b.addEventListener('click', () => {
      state.country = c.code;
      saveState();
      document.getElementById('countryModal').classList.add('hidden');
      loadFeeds();
    });
    list.appendChild(b);
  });
  document.getElementById('countryModal').classList.remove('hidden');
}

document.getElementById('countryBtn').addEventListener('click', openCountryModal);
document.querySelectorAll('.country-btn-mirror').forEach(b => b.addEventListener('click', openCountryModal));
document.querySelectorAll('[data-close]').forEach(b => b.addEventListener('click', () => document.getElementById(b.dataset.close).classList.add('hidden')));
document.getElementById('catBackBtn').addEventListener('click', () => switchTab(state.activeTab));
document.getElementById('plBackBtn').addEventListener('click', () => switchTab('library'));
document.getElementById('goSearchGenresBtn').addEventListener('click', () => switchTab('search'));
document.getElementById('seeAllTopBtn').addEventListener('click', () => openVirtualPlaylist(`Top Songs: ${getCountryObj().name}`, state.topSongs));
document.getElementById('netRetryBtn').addEventListener('click', () => loadFeeds());

document.querySelectorAll('.seg-btn').forEach(b => {
  b.addEventListener('click', () => {
    document.querySelectorAll('.seg-btn').forEach(x => x.classList.remove('active'));
    b.classList.add('active');
    state.chartMode = b.dataset.chartMode;
    renderNewChartsList();
  });
});

document.querySelectorAll('[data-lib]').forEach(b => {
  b.addEventListener('click', () => {
    document.querySelectorAll('[data-lib]').forEach(x => x.classList.remove('active'));
    b.classList.add('active');
    state.libFilter = b.dataset.lib;
    renderLibrary();
  });
});

document.querySelectorAll('[data-cat-filter]').forEach(b => {
  b.addEventListener('click', () => {
    document.querySelectorAll('[data-cat-filter]').forEach(x => x.classList.remove('active'));
    b.classList.add('active');
    state.catFilter = b.dataset.catFilter;
    renderCategoryGrid();
  });
});

document.getElementById('newPlaylistBtn').addEventListener('click', () => {
  document.getElementById('plModalTitle').textContent = 'New Playlist';
  document.getElementById('plModalBody').innerHTML = `
    <input id="plNameInput" class="pl-input" placeholder="My 2026 Mix…" />
    <button id="plCreateConfirm" class="action-btn primary" style="width:100%">Create Playlist</button>`;
  document.getElementById('playlistModal').classList.remove('hidden');
  document.getElementById('plCreateConfirm').onclick = () => {
    const name = document.getElementById('plNameInput').value.trim();
    if (!name) return;
    state.playlists.unshift({ id: 'pl-' + Date.now(), name, tracks: [] });
    saveState();
    renderLibrary();
    document.getElementById('playlistModal').classList.add('hidden');
  };
});

document.getElementById('npAddPlBtn').addEventListener('click', () => {
  if (!state.currentTrack) return;
  document.getElementById('plModalTitle').textContent = 'Add to Playlist';
  const body = document.getElementById('plModalBody');
  body.innerHTML = '';
  if (!state.playlists.length) {
    body.innerHTML = '<p style="color:var(--text-dim);margin-bottom:12px;">Create a playlist first in Library.</p>';
  } else {
    state.playlists.forEach(pl => {
      const b = document.createElement('button');
      b.className = 'country-item';
      b.style.width = '100%';
      b.style.marginBottom = '8px';
      b.textContent = `♫ ${pl.name} (${pl.tracks.length})`;
      b.onclick = () => {
        if (!pl.tracks.some(t => t.id === state.currentTrack.id)) pl.tracks.unshift(state.currentTrack);
        saveState();
        renderLibrary();
        document.getElementById('playlistModal').classList.add('hidden');
        showNetToast(`Added to ${pl.name}`, false, false);
      };
      body.appendChild(b);
    });
  }
  document.getElementById('playlistModal').classList.remove('hidden');
});

// Mini Player & Now Playing Sheet
document.getElementById('miniPlayer').addEventListener('click', () => document.getElementById('nowPlayingModal').classList.remove('hidden'));
document.getElementById('miniPlayBtn').addEventListener('click', (e) => { e.stopPropagation(); togglePlay(); });
document.getElementById('miniNextBtn').addEventListener('click', (e) => { e.stopPropagation(); nextTrack(); });
document.getElementById('npCloseBtn').addEventListener('click', () => document.getElementById('nowPlayingModal').classList.add('hidden'));
document.getElementById('npCloseIcon').addEventListener('click', () => document.getElementById('nowPlayingModal').classList.add('hidden'));
document.getElementById('npPlayBtn').addEventListener('click', togglePlay);
document.getElementById('npNextBtn').addEventListener('click', nextTrack);
document.getElementById('npPrevBtn').addEventListener('click', prevTrack);
document.getElementById('npLikeBtn').addEventListener('click', () => state.currentTrack && toggleLike(state.currentTrack));
document.getElementById('npShuffleBtn').addEventListener('click', () => { state.shuffle = !state.shuffle; updatePlayerUI(); });
document.getElementById('npRepeatBtn').addEventListener('click', () => { state.repeat = !state.repeat; updatePlayerUI(); });
document.getElementById('npQueueBtn').addEventListener('click', () => document.getElementById('npQueuePanel').classList.toggle('hidden'));

// Desktop Phone-Frame Toggle
document.getElementById('toggleFrameBtn').addEventListener('click', (e) => {
  const shell = document.getElementById('appShell');
  const isPhone = shell.classList.toggle('phone-frame');
  shell.classList.toggle('full-width', !isPhone);
  e.target.textContent = isPhone ? 'Switch to Full Width' : 'Switch to Phone Frame';
});

// Online/Offline recovery
window.addEventListener('online', () => { showNetToast('Back Online — Syncing…', false, false); loadFeeds(); });
window.addEventListener('offline', () => showNetToast('Offline — Using Cached Catalog', true, true));

// Register Service Worker
if ('serviceWorker' in navigator) {
  navigator.serviceWorker.register('./sw.js').catch(() => {});
}

// Greeting & Boot
const hr = new Date().getHours();
document.getElementById('greetingText').textContent = hr < 12 ? 'Good Morning' : hr < 18 ? 'Good Afternoon' : 'Good Evening';
renderCategoryGrid();
renderLibrary();
renderRecentSearches();
loadFeeds();
