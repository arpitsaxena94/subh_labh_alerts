(() => {
  const b = document.createElement('button');
  b.textContent = 'Test notification';
  b.style = 'position:fixed;bottom:16px;right:16px;z-index:99999;padding:12px;background:#176b45;color:white;border:0;border-radius:10px';
  b.onclick = async () => {
    if (!('Notification' in window)) return alert('Notifications not supported');
    let p = Notification.permission;
    if (p === 'default') p = await Notification.requestPermission();
    if (p !== 'granted') return alert('Please allow notifications');
    new Notification('SHUBH LABH · Test notification', {
      body: 'Your test notification is working!'
    });
  };
  document.body.appendChild(b);
})();
