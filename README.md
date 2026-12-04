# SHUBH LABH - Alerts & Notifications (Full Stack)
Stack: HTML/CSS/JavaScript, Java 17, Spring Boot 3.4.3, MySQL 8+.

## Included features
- Dashboard counts for active/high-priority/due/unread alerts
- Active alert filters, dismiss, mark all read, refresh checks
- Create/edit/complete/delete reminders; daily/weekly/monthly repeat
- Settings for low stock, expiry, customer/supplier due and monthly sales target
- Browser notifications, JSON backup and restore
- MySQL save/load with localStorage fallback

## Database model
The existing uploaded frontend stores its data as one JavaScript state object. To preserve the original UI and behavior, this conversion stores that whole object as JSON in one MySQL row (`alerts_app_state`, key `main`). It is a working persistence layer, not normalized separate tables. The products/expiry/dues/sales arrays can be populated when import screens or integrations are added.

## Run in Eclipse
1. Extract ZIP and start MySQL from XAMPP.
2. Eclipse -> File -> Import -> Existing Maven Projects -> choose folder containing pom.xml.
3. Right-click project -> Maven -> Update Project.
4. Check application.properties. Default MySQL user is root and password blank; change to match your setup.
5. Run `AlertsApplication.java` as Java Application.
6. Open http://localhost:8080

## API
- GET /api/health
- GET /api/state
- PUT /api/state
- DELETE /api/state

## Limitations
- Browser notifications require permission and the app page to be open.
- This standalone module does not automatically read data from separate POS, Customer, Supplier, Purchase or Barcode apps.
- No authentication or multi-user isolation is included.
