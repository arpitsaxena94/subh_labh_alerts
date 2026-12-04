SHUBH LABH Alerts PWA package

INSTALL INTO YOUR EXISTING SPRING BOOT PROJECT:
1. Copy index.html, manifest.webmanifest, sw.js and the icons folder into:
   src/main/resources/static/
2. Ensure the backend project still contains its existing /api/health and /api/state endpoints.
3. Commit and push the changes to GitHub; Render will redeploy.
4. Open https://shubh-labh-alerts.onrender.com/ in Android Chrome.
5. Chrome menu (three dots) > Install app (or Add to Home screen).

Cloud sync:
- This frontend reads /api/state when it opens and sends updates with PUT /api/state.
- The browser keeps a local copy as fallback if the network/API is unavailable.
- The API is same-origin; do not put database credentials in frontend files.

Notifications:
- Browser notification permission is requested from the app button.
- Reminder checks run while the app page is open. A PWA service worker alone does not provide scheduled push notifications while the app is closed; that needs a push server and subscription flow.
