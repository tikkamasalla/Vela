# Vela Maps - Privacy

What leaves your phone, where it goes, and what does not. Vela asks Google's public web
endpoints for some things, so Google does see some of your requests, the way it sees a
logged-out browser's. They are not tied to an account.

## In short

- **Nothing of Google's is needed on your phone.** No account, no API key, no Play Services. One
  Google library, `play-services-location`, is in the app for the timeline alone and is asked only
  with the timeline on, on a phone that has Play Services. Google's public servers answer the app's anonymous requests. That is the design, the
  same as NewPipe's for YouTube. It is not a claim of zero Google contact.
- **There is no Vela server.** No backend, no account, no analytics, no crash reporting, no ad
  SDK. Nothing you do is sent to the project.
- **Browsing the map asks Google for one thing by default: its map tiles.** Land, parks,
  water, buildings, places and their names come from Google's map, one request for each new area you look at. The request
  carries no cookie, account or key, and an area is not asked for again for 30 days. Google sees your
  IP address and which squares of the map you look at. Settings > Map > "Detailed map from Google"
  turns it off.
- **Without those tiles the places on the map are not Google's, by default.** The businesses you pan past are then
  Vela data: Overture Maps and AllThePlaces, positioned with OpenStreetMap, built in Vela's
  repository and streamed from its releases, or read from a downloaded region. Settings >
  Places > "Place icons on the map" is set to **Vela data** out of the box. **Both** adds one
  Google request each time the map settles, and **Google** asks on every pan. Where Vela has
  no place data for the view, every setting asks Google as **Google** does.
- **Vela asks Google directly from your phone** for searching (autocomplete as you type, and
  the search when you submit), for opening a place (hours, reviews, photos, busy times), for the
  address of a pin you drop, and for driving routes and their traffic. Google sees your IP
  address, the search text, the pin, and the map area or the trip's endpoints. It does not see
  a Google account, and no key labels the traffic as Vela's. The one possible label is a header
  Android's WebView adds; see below.
- **One switch turns Google off:** Settings > Privacy > "Use Vela without Google". The first run
  asks the same question before the map loads. With Google on, the Privacy page lists every
  smaller switch in one place: reviews, photos, tapped-place lookups, the traffic requests.
  With the main switch on, search
  uses OpenStreetMap (the Photon geocoder) and your downloaded regions, routes come from the
  open routers with live driving times from Bing when "Driving times from Bing" is on, and no
  request goes to a Google host. One exception:
  opening a shared short link (`maps.app.goo.gl/...`) asks Google's link shortener where it
  points, once, with no cookies. "Open shared Google Maps links" under the same switch refuses
  those links.
- **Bing's street pictures (Microsoft) are asked for too, unless you turn them off.** When you open
  Street View where Google has no picture, with Google off, or in Google's limited view, Vela asks
  Bing. Settings > Privacy >
  "Street pictures from Bing" turns it off. While you look, the pictures ahead of you are asked for
  too, before you walk to them. **Opening a place** asks Bing for the small picture above its card,
  and for the large one of an address, a dropped pin or a stop,
  before Google is asked, unless photos are off or load only on a tap.
  too, before you walk to them.
  those links. With the traffic overlay on as well, its colors come from Bing (Microsoft); "Traffic
  colors from Bing" in the same place turns that off.
- **Bing Maps (Microsoft) is asked too, unless you turn it off.** When a place page lacks its hours,
  phone, website or address, or when you open its reviews, Vela asks Bing for that place, with
  Google on or off. Settings > Privacy > "Fill missing details from Bing" and "Reviews from other
  sites" turn it off.
- **Restaurant Guru is asked about restaurants, unless you turn it off.** When you open the reviews
  of a restaurant, cafe or bar, or open one that has no rating without Google, Vela looks it up on
  restaurantguru.com. Settings > Privacy > "Restaurant Guru ratings and reviews" turns it off.
- **Apple Maps, Bing Maps and DuckDuckGo are asked too, unless you turn them off.** When you open a
  place, Vela also asks these three about it, with Google on or off, and shows what Google leaves
  empty. With Google off, a search is sent to them as well. Settings > Privacy > "Fill missing place
  details from" has a switch for each.
- **A few open services** get small, specific requests (map tiles, routing, address lookups,
  transit boards, terrain). The table lists them.
- **Your places, history and settings stay on the phone.** There is no cloud sync.
- **"Save trip"** asks the services below what opening the place, its routes, its departures and Street View would ask, all at once, and
  OpenFreeMap for the map along the way. The copy stays on the phone. Dismissing the "Download offline maps" card of a long drive
  keeps the destination's position to about 100 m on the phone, so the card stays away there; "Delete all offline data" clears it.

## What each service receives

| Service | When | What it gets |
|---|---|---|
| **Vela's own place data** (GitHub releases) | browsing the map with "Vela data", and a search answered without Google where no region is downloaded | your IP, and which byte ranges of a file you read, which implies your rough map area |
| **google.com** (autocomplete) | as you type in the search box, each time you pause, from the second character (the remote settings can move this to the fifth, never earlier) | your IP, the text so far, the map view (center and span), and a cookie that lasts only while Vela runs. When the map shows somewhere 50 km or more from you, a second request centered on your position |
| **google.com** (search) | every search you submit; a tap on a place on the map; a house address you type, when none of the autocomplete's suggestions is that address near the map, at the same pause as the autocomplete; a search along a route; importing a Google Takeout list | your IP, the query (for a tap, the place's name), the map view (for a tap, the tapped spot). When you search from inside the view, a second request over about 2.5 km around your position so nearby places rank first. A search along a route asks around the route's middle, or on a route over 25 km up to ten views 20 km apart along it. A Takeout import searches each place's name near where its Google id puts it, one place at a time. The same short-lived cookie |
| **google.com** (places on the map) | with "Place icons on the map" on **Both** (one request after you stop panning) or **Google** (as you pan), and on **Vela data** where Vela has no place data for the view | your IP, the map area |
| **google.com** (place details, photos, reviews) | opening a place | your IP, the place's name and address or Google's id for it (a place off Google's map tiles is asked by its id alone), and the Google session cookie (below). Photos and reviewers' pictures load from Google's image hosts (`googleusercontent.com`, `ggpht.com`) |
| **google.com** (a city's or a country's page) | opening a city, a region or a country with "City and country pages" on (Settings > Places, on by default): two searches for its hotels and sights, and for a city Google Travel's page about it and one hidden page with its weather by month | your IP, the city's name and region, and for the hidden page the Google session cookie (below) |
| **google.com** (hotel prices) | you pick other dates or guests on a hotel's page | your IP, the hotel's Google id, the dates and the number of guests, and the Google session cookie (below) |
| **google.com** (place details, photos, reviews) | opening a place; for the first photos also each search result you scroll to, unless "Load photos" is off, photos wait for a tap, or low data mode is on | your IP, the place's name and address or Google's id for it, and the Google session cookie (below). Photos and reviewers' pictures load from Google's image hosts (`googleusercontent.com`, `ggpht.com`) |
| **google.com** (shared lists, My Maps) | opening a shared Google Maps list link, or a Google My Maps link | your IP, the list's or the map's id, and the same short-lived cookie. A My Maps map's marker icons load from Google's icon server (`mt.googleapis.com`), or from the addresses the map's author gave them |
| **google.com** (a point's address) | long-pressing to drop a pin, tapping a house number, a building or an unnamed icon, picking a point with "Choose on map", and opening a link that is only a coordinate, when the phone has not looked up the same spot (within about 10 m) in the last 30 days. "Look up dropped pins on Google" (Settings > Privacy) or "Use Vela without Google" turns it off, and the address then comes from the phone or Nominatim | your IP, that one coordinate (as the point and as the center of a map view about 1.5 km tall), and the same short-lived cookie |
| **google.com** (directions) | opening a place's page when your last directions were by car, so the drive is there when you tap Directions (one request, kept five minutes; not under Low data, while you are moving, for a place 500 km away or more, or with "Live traffic only when I tap" on; "Get the drive as a place opens" in Settings > Places turns it off); planning a driving route, a walking route once, and a cycling route when the bike-lanes setting is off or its routers have no answer | your IP, and the coordinates of the start, the end and any stops. When the end is a place found on Google, its name, address and Google id too. The start is your position when you route from "Your location". Google's answer is the route you drive. A drive is asked twice, the second time with tolls avoided, to show a no-toll route beside a toll one; Settings > Navigation > "No-toll route option" turns the second off |
| **google.com** (a point's address) | long-pressing to drop a pin, tapping your own location dot (and again every 50 m while its sheet is open), tapping a house number, a building or an unnamed icon, picking a point with "Choose on map", and opening a link that is only a coordinate, when the phone has not looked up the same spot (within about 10 m) in the last 30 days. "Look up dropped pins on Google" (Settings > Privacy) or "Use Vela without Google" turns it off, and the address then comes from the phone or Nominatim | your IP, that one coordinate (as the point and as the center of a map view about 1.5 km tall), and the same short-lived cookie |
| **google.com** (directions) | showing the travel time to Home and Work while you are away from them (the map on the screen, at most every 5 minutes, or the search page opened; Settings > Search turns it off); planning a driving route, a walking route once, and a cycling route when the bike-lanes setting is off or its routers have no answer | your IP, and the coordinates of the start, the end and any stops. When the end is a place found on Google, its name, address and Google id too. The start is your position when you route from "Your location". Google's answer is the route you drive. A drive is asked twice, the second time with tolls avoided, to show a no-toll route beside a toll one; Settings > Navigation > "No-toll route option" turns the second off |
| **google.com** (directions) | planning a driving route, a walking route once, each walk of a transit trip you start, and a cycling route when the bike-lanes setting is off or its routers have no answer | your IP, and the coordinates of the start, the end and any stops. When the end is a place found on Google, its name, address and Google id too. The start is your position when you route from "Your location". Google's answer is the route you drive. A drive is asked twice, the second time with tolls avoided, to show a no-toll route beside a toll one; Settings > Navigation > "No-toll route option" turns the second off |
| **google.com** (directions) | planning a driving route, a walking route once, and a cycling route when the bike-lanes setting is off or its routers have no answer; opening a drive's sheet, five times for the drive time at other hours (not with "Use less data") | your IP, and the coordinates of the start, the end and any stops. When the end is a place found on Google, its name, address and Google id too. The start is your position when you route from "Your location". Google's answer is the route you drive. A drive is asked twice, the second time with tolls avoided, to show a no-toll route beside a toll one; Settings > Navigation > "No-toll route option" turns the second off |
| **google.com** (directions, during a drive) | when you leave the route, and every 2 minutes or so for traffic (every 45 seconds or so, a few times, while stuck in traffic the route did not show; every 20 seconds or so, up to six times, while the route lacks Google's line, its live traffic or some street names, as after a reroute or a start with no signal). The remote settings can move these between every minute and every 10 minutes, between every 20 seconds and every 2 minutes while stuck, and between every 10 seconds and every 2 minutes for a route that lacks them, never outside that | your IP, your current position and the destination (with its name, address and Google id when it is a Google place). Settings > Navigation > "Live traffic re-checks while navigating" turns the periodic one off |
| **google.com** (directions, during a drive) | when you leave the route, and every minute or so, and after a turn, for traffic and the other routes on the map (every 2 minutes or so with "Use less data"; every 45 seconds or so, a few times, while stuck in traffic the route did not show; every 20 seconds or so, up to six times, while the route lacks Google's line, its live traffic or some street names, as after a reroute or a start with no signal). The remote settings can move these between every minute and every 10 minutes, between every 20 seconds and every 2 minutes while stuck, and between every 10 seconds and every 2 minutes for a route that lacks them, never outside that | your IP, your current position and the destination (with its name, address and Google id when it is a Google place). Settings > Navigation > "Live traffic re-checks while navigating" turns the periodic one off |
| **google.com** (hidden pages) | the features only a browser engine gets, listed under "The hidden pages" | your IP, the page's address (the place, or a transit trip's endpoints), the Google session cookie, and whatever Google's own page script collects |
| **google.com / googleapis.com** (Street View) | opening Street View, walking between panoramas, going back in time; with photos loading by themselves, the picture on each step of a walk or ride whose list you open (the step's point), and the Street View picture above a Google listing's place card | your IP, the place's coordinate or a panorama id, then image tile coordinates. For the picture above the card, the panorama Google's reply named, or, when it named none, the listing's coordinate to find the nearest one |
| **google.com / googleapis.com** (Street View) | opening Street View, walking between panoramas, going back in time, with a small picture of each date on the row of dates while photos load by themselves; with photos loading by themselves, the Street View picture above a Google listing's place card | your IP, the place's coordinate or a panorama id, then image tile coordinates. For the picture above the card, the panorama Google's reply named, or, when it named none, the listing's coordinate to find the nearest one |
| **google.com / googleapis.com** (Street View) | opening Street View, walking between panoramas, going back in time; with photos loading by themselves, the Street View picture above a Google listing's place card and the large one on the page of an address, a dropped pin or a stop, where Bing has none | your IP, the place's coordinate or a panorama id, then image tile coordinates. For the picture above the card, the panorama Google's reply named, or, when it named none, the listing's coordinate to find the nearest one |
| **google.com** (Order and Reserve pages) | you tap Order or Reserve | your IP, that page's address and Google's cookies, as in a browser. A partner you pick there opens in your browser |
| **bing.com**, **translate.googleapis.com** (translation) | you tap Translate on an Order or Reserve page; Google's only when Bing's does not answer, and never with "Use Vela without Google" | your IP and the page's visible text. Not what you type into the page |
| **wolt.com** (restaurant menus) | only with "Use Vela without Google" on: food places in your results or a food place you open, once in 12 hours for an area of about 2 km | your IP and a point in that area; for a restaurant found there, its page name |
| **A restaurant's own website** (menu link) | only with "Use Vela without Google" on, when you open a food place that Wolt does not have | your IP, as any visit to the site |
| **google.com** (Order and Reserve pages) | you tap Order or Reserve | your IP, that page's address and Google's cookies, as in a browser. A partner you pick there opens in your browser |
| **modelscope.cn** (the text reader), **cdn.jsdelivr.net** and **storage.googleapis.com** (languages) for photo translation | you download the text reader or a language in Settings > Offline maps | your IP, as any download. Photos are read and translated on the phone and are never sent |
| **bing.com**, **translate.googleapis.com** (translation) | you open a menu in another language (Settings > Places turns that off), or tap Translate on a menu, an About tab, the updates of a place, or an Order or Reserve page; Google's only when Bing's does not answer, and never with "Use Vela without Google" | your IP and the text to translate. Not what you type into a page |
| **ecb.europa.eu** (exchange rates) | you turn on Convert prices in a photo, at most every 12 hours | your IP. The answer is one file with every rate |
| **cdn.jsdelivr.net**, **latest.currency-api.pages.dev** (exchange rates) | a photo has a price in a currency the European Central Bank does not list, at most once a day | your IP. The answer is one file with every rate |
| **bing.com**, **translate.googleapis.com** (translation) | you open a menu, or a place whose description, owner's text or posts are in another language than the app (two switches in Settings > Places turn that off), or tap Translate there or on an Order or Reserve page; Google's only when Bing's does not answer, and never with "Use Vela without Google" | your IP and the text to translate. Not what you type into a page |
| **google.com / googleapis.com** (Street View) | opening Street View, walking between panoramas, going back in time; with photos loading by themselves, the Street View picture above a Google listing's place card | your IP, the place's coordinate or a panorama id, then image tile coordinates. For the picture above the card, the panorama Google's reply named, or, when it named none, the listing's coordinate to find the nearest one |
| **google.com / googleapis.com** (Street View) | opening Street View, walking between panoramas, going back in time; with photos loading by themselves, the picture on each step of a walk or ride whose list you open (the step's point), the picture of the destination in the route sheet (the route's end), and the Street View picture above a Google listing's place card | your IP, the place's coordinate or a panorama id, then image tile coordinates. For the picture above the card, the panorama Google's reply named, or, when it named none, the listing's coordinate to find the nearest one |
| **google.com/maps/vt** (traffic layer) | "Live traffic overlay" on (Settings > Map, off by default) | your IP, the tile coordinates in view |
| **Bing** (Microsoft, `t0` to `t3-traffic.tiles.virtualearth.net`) | "Live traffic overlay" and "Use Vela without Google" both on, unless "Traffic colors from Bing" (Settings > Privacy, on by default) is off | your IP, the tile coordinates in view |
| **google.com/maps/vt/proto** (land, water and buildings) | looking at a part of the map the phone has not kept in the last 30 days, with "Detailed map from Google" on (Settings > Map, on by default); in a drive at most one request every 20 seconds; never offline, under Low data or with "Use Vela without Google" | your IP, the squares of the map on and just around the screen, the app's language and the country of the phone's language setting. No cookie, and not your position as such |
| **google.com/maps/vt/icon** (landmark drawings, station signs) | a landmark or a transit system Google pictures is on the map for the first time, with "Detailed map from Google" on; kept on the phone afterwards; never under Low data or with "Use Vela without Google" | your IP and the name of the picture (which landmark or system). No cookie |
| **google.com/maps/vt/proto** (land, water, buildings, places and names) | looking at a part of the map the phone has not kept in the last 30 days, with "Detailed map from Google" on (Settings > Map, on by default); in a drive at most one request every 20 seconds; close in, at times one more for the small place dots; never offline, under Low data or with "Use Vela without Google" | your IP, the squares of the map on and just around the screen, the app's language and the country of the phone's language setting. No cookie, and not your position as such |
| **google.com/maps/vt/proto** (land, water, buildings, places and names) | looking at a part of the map the phone has not kept in the last 30 days, with "Detailed map from Google" on (Settings > Map, on by default); in a drive at most one request every 20 seconds; close in, at times one more for the small place dots, and once a drive for the squares just before its turns (their painted lanes); never offline, under Low data or with "Use Vela without Google" | your IP, the squares of the map on and just around the screen, the app's language and the country of the phone's language setting. No cookie, and not your position as such |
| **google.com/maps/vt/proto** (land, water and buildings) | looking at a part of the map the phone has not kept in the last 30 days, with "Detailed map from Google" on (Settings > Map, on by default); in a drive at most one request every 20 seconds, for the ground and, with "Street paint" on, for the crosswalks of the next 3 km of the route; never offline, under Low data or with "Use Vela without Google" | your IP, the squares of the map on and just around the screen or along the road ahead, the app's language and the country of the phone's language setting. No cookie, and not your position as such |
| **mt1.google.com** (satellite close-ups) | satellite view, zoomed in past the deepest level Esri has for the view (often 17 to 19 outside towns), unless Google is off | your IP, tile coordinates |
| **maps.app.goo.gl**, **goo.gl**, **g.co** | opening a shared short Google Maps link | your IP and that link. No cookies |
| **OpenFreeMap** | viewing the map; with the traffic overlay on, reading its roads; planning a drive or a reroute, to read its street names; starting a drive with "Save the map along the route" on (Settings > Offline maps, on by default); a voice search with Vela's own speech recognizer | your IP, which map tiles you pan over; for street names, the street tiles the route crosses (48 at most), unless a downloaded region holds them; for a drive, the tiles along its route, all at once; for a voice search, the street tiles within about 3 km of the map's center |
| **OpenFreeMap** | viewing the map; planning a drive or a reroute, to read its street names; starting a drive with "Save the map along the route" on (Settings > Offline maps, on by default); a voice search with Vela's own speech recognizer | your IP, which map tiles you pan over, and at town zoom the next closer tiles of the same view, to name its villages and neighborhoods; for street names, the street tiles the route crosses (48 at most), unless a downloaded region holds them; for a drive, the tiles along its route, all at once; for a voice search, the street tiles within about 3 km of the map's center |
| **Open-Meteo** (`api.open-meteo.com`, `air-quality-api.open-meteo.com`) | Settings > Map "Weather on the map" (on by default) and the map is showing: at most every 20 minutes for one area, and after a move of 8 km | your IP and the map's center rounded to two decimals (about a kilometer), never your own position |
| **OpenStreetMap Nominatim** (the town over the weather page) | opening the weather page | your IP and the same rounded point |
| **US National Weather Service** (`api.weather.gov`, `mapservices.weather.noaa.gov`) | Settings > Map "Weather and hazard alerts" on (off by default) and the map, your position or a planned route is in the US: the list of warnings at most every 5 minutes and the outlines of the zones it names; tapping a warning | your IP; the list carries no location, the outlines asked for are those near the view or the route, and a tap sends that spot rounded to 3 decimals (about 100 m) |
| **National weather services** (MeteoAlarm for 38 European countries, Environment and Climate Change Canada, Japan, Australia, New Zealand, Brazil, Mexico, India and about 25 more; `WorldAlertFeeds` has the list) and **GDACS** (`gdacs.org`, where no national feed is) | the same switch on, for a country the map, your position or a planned route is in, at most every 10 to 30 minutes | your IP and a request for that country's list; no location, except that MeteoAlarm's outlines are named by the map tiles of the warning areas and Indonesia's service gets the box you are looking at |
| **Bing Maps** (`bing.com/maps`, `dev.virtualearth.net`) | planning a direct driving route while "Use Vela without Google" and "Driving times from Bing" are both on (not offline, not under Low data, not on a trip with stops). At most once every 5 minutes per 200 m start/end cell; the page's session key is read once into memory and refreshed at most once an hour after a 401 or 403 | your IP, and the start and destination coordinates. No cookies, account or saved key |
| **Esri World Imagery** | satellite view (off by default) | your IP, tile coordinates, and the view's bounds (to label the imagery date). From zoom 15, how deep Esri's imagery goes at five points: the center and the corners of a box twice the size of the view |
| **OpenTopoMap** | the Topographic map type (off by default) | your IP, tile coordinates |
| **Photon** (komoot's OpenStreetMap geocoder) | typing text that starts with a house number, every search with "Use Vela without Google" on, searches in the minute after Google refuses one, and a car search whose Google reply fails | your IP, the typed text, a bias point (the map center or your position) |
| **Wanderlog** | opening a place Google gave no rating, hours, photos, phone or reviews for; at most once in six days per place, not with "Use Vela without Google" | your IP, a browser-style user agent, Google's id of the place, or its name and position |
| **Yandex Maps** | the same, when the sites before it had nothing | your IP, a browser-style user agent, the place's name and position |
| **KAYAK** | the same, for a hotel | your IP, a browser-style user agent, the hotel's name and town |
| **Tripadvisor, Fresha** | the same, for a place that has a link to them | your IP, a browser-style user agent, the place's number or page there |
| **Trip.com** (also `m.ctrip.com`) | the same, for a sight | your IP, a browser-style user agent, the sight's name, then its number there |
| **Komoot** | the same, for a peak, a lake, a trail or the like | your IP, a browser-style user agent, the place's position |
| **Naver Map, KakaoMap** | the same, for a place in South Korea | your IP, a browser-style user agent, the place's name, for Naver also its position |
| **Affluences** | opening a library, a museum or a pool in western Europe | your IP, a browser-style user agent, the place to about 100 m |
| **Crunch Fitness** (`www.crunch.com`), **McFIT, John Reed, FitX** (`api.magicline.com`) | opening one of their gyms, again every five minutes while it is open | your IP, a browser-style user agent, which gym |
| **Yandex Maps** | opening a place without busy hours, in Turkey, Russia, the Caucasus, Central Asia, Belarus, Serbia and the Emirates, or a mall anywhere; once a week | your IP, a browser-style user agent, the place's name and position |
| **Osservaprezzi** (Italy), **data.economie.gouv.fr** (France), **goriva.si** (Slovenia), **PetrolSpy** (Australia, New Zealand), **E-Control** (Austria) | a gas station there without a price is among the results or opened | your IP, a browser-style user agent, the station's area, for E-Control its position |
| **mzoe-gor.hr** (Croatia), **Bencina en Línea** (Chile), **OK** (Denmark), **FuelWatch** (Western Australia), **CNE** (Mexico) | the same | your IP, a browser-style user agent; the same address for everybody |
| **ParkWhiz, SpotHero** | opening "Parking nearby" in the US or Canada | your IP, a browser-style user agent, the point to about 100 m, and the next two hours |
| **The open data portals of Paris, Ghent, Basel, Bologna, Nantes and Strasbourg** | opening "Parking nearby" there | your IP, a browser-style user agent, for Paris the area |
| **Naver Map, KakaoMap, Yandex Maps, Panoramax** (street pictures; `panorama.pstatic.net`, `map0.daumcdn.net`, `pano.maps.yandex.net`) | opening Street View in South Korea, Turkey, Russia to Central Asia, Belarus or France where Google and Bing have no picture, or where Google's is over two years old | your IP, a browser-style user agent, the spot to about 1 m, then which pictures you look at |
| **ChargePoint** (`mc.chargepoint.com`) | opening a charging station in North America or western Europe; every minute while it stays on the screen | your IP, a browser-style user agent, the station's surroundings, about 400 m each way |
| **Alberta Health Services, edwaittimes.ca, Hong Kong's Hospital Authority and Immigration Department, US Customs and Border Protection, Taipei City Sports Centers** | opening a hospital, a border crossing or a sports center there; every five minutes while it stays on the screen | your IP and a browser-style user agent; nothing about the place |
| **The Bureau of Transportation Statistics** (`data.bts.gov`) | the first border crossing you open in a month, for the list of ports | your IP and a browser-style user agent |
| **Vail Resorts, Waitz** | opening one of eleven ski areas; a hall or a library of UC San Diego or UC Santa Barbara | your IP, a browser-style user agent, which mountain or campus |
| **VACAN** | opening a restaurant in Japan | your IP, a browser-style user agent, the place to about 1 km, then its number there |
| **Transport for London** | opening a Tube station | your IP, a browser-style user agent, the station's position to about 10 m, then its number |
| **Just Eat, Jalan, Caloo, OpenRice, Firmy.cz, GreatSchools, data.cms.gov, OnTheSnow, SafariBookings** | the same as Wanderlog's row, each only for its country and kind of place (SPEC 5.18) | your IP, a browser-style user agent, and the place's name; for Just Eat its postcode only, for data.cms.gov its ZIP code only, for OnTheSnow its state too |
| **MassTimes, BeachSafe** | opening a Catholic church, or a beach in Australia | your IP, a browser-style user agent, the place's position |
| **Wikimedia Commons** | opening a sight, a hospital, a school or a church nobody else has a photo of | your IP, Vela's name, the place's position |
| **Wiener Linien, SL, iRail, transport.opendata.ch, busrouter.sg, KMB, MTR, Amtraker, Transport for London** (departures) | a departure board in Vienna, Stockholm, Switzerland, Singapore, Hong Kong or London, of a train in Belgium or of Amtrak, when the open timetable has few live times; again every 30 s while it is open | your IP, a browser-style user agent (iRail sees Vela's name), which stop; Amtraker, the list of all trains, not even that |
| **Amap** (`tm.amap.com`), **Yandex Maps** (`core-jams-rdr-cache.maps.yandex.net`) | "Live traffic overlay" on and the map over mainland China, or over Russia or Kazakhstan, where the usual tile has no color; never with their switch off (Settings > Places > "Other sites") | your IP, Vela's name, the tile coordinates in view |
| **Hong Kong's Transport Department** (`resource.data.one.gov.hk`) | the same over Hong Kong, every two minutes at most | your IP and Vela's name, not where you look |
| **ArcGIS** (`geocode.arcgis.com`) | with "Use Vela without Google" on, or when Google refuses or finds nothing: up to four requests once you pause typing, one for a search you send, one for a dropped pin nobody else can name; never with its switch off or "Use less data" on | your IP, a browser-style user agent, the typed text and the middle of the map or your position to about 1 km; for a pin, that point |
| **Gelbe Seiten, YellowPages.ca, local.ch, Openingstijden.nl** | opening a place in Germany, Canada, Switzerland or the Netherlands whose hours nobody before them has; at most once in six days per place | your IP, a browser-style user agent, the place's name with its postal code or town; for local.ch only its phone number, for Openingstijden.nl also its street |
| **The business registers of San Francisco and Vancouver** | opening a place there whose hours nobody has, once a week per place | your IP, a browser-style user agent, the place's name and position |
| **OSM Nominatim** | the same moments as a point's address above, when "Use Vela without Google" is on or Google's answer fails or names nothing, and the phone has no house number for the spot: none looked up there in the last 30 days, and none in a downloaded region's addresses | your IP, that one coordinate |
| **OSM Nominatim** (borders) | opening a town, a region or a country, or a park or a neighborhood the map does not name, with "Outline the open place" on: once per area in 30 days, a town at times twice. Not with "Use less data" | your IP, the name of the place and a box around it, or its point |
| **Wikidata and Who's On First** (a town's border) | the same setting, for a town whose border Nominatim does not find | your IP, which town |
| **Transitous** (open transit data) | transit stops at street zoom, colored rail lines while "Highlight transit lines" is on, bike-share stations at street zoom while "Bike share" is on (refreshed every minute while Vela is on screen; the remote settings can set this between every 30 seconds and every 10 minutes), every departure board (refreshed every 30 s while open), the real path of a transit trip you expand, transit directions when Google is off or has only a walk for the trip, and each bike route leaving now while the "Bike share" chip is on in the Bike tab | your IP, the map area, a stop's id or coordinate, the trip's two stops, or a transit trip's start and destination. For bike-share trips, the trip's start and end and the area around them |
| **Water, wind and UV** (Open-Meteo `marine-api.open-meteo.com` and `api.open-meteo.com`; for lakes and fjords `alplakes-api.eawag.ch`, `rajapinnat.ymparisto.fi`, `api.met.no`, `apps.glerl.noaa.gov`, `waterservices.usgs.gov`, `www.ndbc.noaa.gov`) | you open the page of a beach, a lake, a marina or a pier with "Water, wind and UV at beaches" on (Settings > Places, on by default) | your IP and the place's position rounded to about a kilometer |
| **Road agencies** (closures, crashes and roadworks) | "Closures" on (Layers, or Settings > Map, off by default), browsing the map zoomed in to a metro area or closer, and again every few minutes while Vela is on screen; the same with the traffic layer on, and once along a drive you plan or start, while "Closures with traffic and on your route" is on (Settings > Map, on by default); a tap on a sign from a US or Canadian 511 site loads its text. Only the agencies whose area is on the map: `api.open511.gov.bc.ca`, `ws.mapserver.transports.gouv.qc.ca`, `511on.ca`, `511.alberta.ca`, `data.calgary.ca`, `www.manitoba511.ca`, `hotline.gov.sk.ca`, `511.gnb.ca`, `511.novascotia.ca`, `511.gov.pe.ca`, `511nl.ca`, `511yukon.ca`, `511.alaska.gov`, `511la.org`, `newengland511.org`, `www.nvroads.com`, `drivenc.gov`, `www.ctroads.org`, `511ga.org`, `fl511.com`, `az511.com`, `511pa.com`, `511wi.gov`, `511.idaho.gov`, `api.dx.ne-compass.com`, `mn.carsprogram.org`, `travelfiles.dot.nd.gov`, `wzdx.e-dot.com`, `storage.googleapis.com` (Kentucky's own file, kept on Google's storage; not asked with "Use Vela without Google" on), `ai.blyncsy.io`, `api.mdottraffic.com`, `traveler.modot.org`, `wzdx.wsdot.wa.gov`, `sd.cdn.iteris-atis.com`, `filter.ritis.org`, `udottraffic.utah.gov`, `smartworkzones.njit.edu`, `iowa-atms.cloud-q-free.com`, `tie.digitraffic.fi`, `api.tfl.gov.uk`, `www.livetraffic.com`, `trafficnz.info`, `dit-cms-prod.geohub.sa.gov.au`, `opendata.ndw.nu`, `nap.dgt.es`, `tipi.bison-fute.gouv.fr`, `www.cita.lu`, `www.utic.go.kr`, `www.jartic.or.jp` | your IP, and that you are looking at that state or country, since most answer with one file for all of it. British Columbia's and Korea's servers get the map area, and Japan's the prefectures in it |
| **Transit agencies** (service alerts) | opening a stop, a line or a transit trip, or browsing the map from zoom 12 with the transit lines on, while "Transit service alerts" is on (Settings > Places, on by default): up to three agencies whose area holds the place, at most every 3 minutes each, and once a day the schedule of an agency with an alert in force. The servers are listed in [alert_feeds.json](core/src/main/resources/app/vela/core/data/transit/alert_feeds.json). 151 of the schedules are copies on Google's storage (`storage.googleapis.com`), which are not asked with "Use Vela without Google" on | your IP, and that you are looking at a stop somewhere in that agency's area. Not which stop |
| **Road agencies** (closures, crashes and roadworks) | "Closures" on (Layers, or Settings > Map, off by default), browsing the map zoomed in to a metro area or closer, and again every few minutes while Vela is on screen; the same with the traffic layer on, and once along a drive you plan or start, while "Closures with traffic and on your route" is on (Settings > Map, on by default); a tap on a sign from a US or Canadian 511 site loads its text. Only the agencies whose area is on the map: `api.open511.gov.bc.ca`, `ws.mapserver.transports.gouv.qc.ca`, `511on.ca`, `www.manitoba511.ca`, `hotline.gov.sk.ca`, `511.gnb.ca`, `511.novascotia.ca`, `511.gov.pe.ca`, `511nl.ca`, `511yukon.ca`, `511.alaska.gov`, `511la.org`, `newengland511.org`, `www.nvroads.com`, `drivenc.gov`, `www.ctroads.org`, `511ga.org`, `fl511.com`, `az511.com`, `511pa.com`, `511wi.gov`, `511.idaho.gov`, `api.dx.ne-compass.com`, `mn.carsprogram.org`, `travelfiles.dot.nd.gov`, `wzdx.e-dot.com`, `storage.googleapis.com` (Kentucky's own file, kept on Google's storage; not asked with "Use Vela without Google" on), `ai.blyncsy.io`, `api.mdottraffic.com`, `traveler.modot.org`, `wzdx.wsdot.wa.gov`, `sd.cdn.iteris-atis.com`, `filter.ritis.org`, `udottraffic.utah.gov`, `smartworkzones.njit.edu`, `iowa-atms.cloud-q-free.com`, `tie.digitraffic.fi`, `api.tfl.gov.uk`, `www.livetraffic.com`, `trafficnz.info`, `dit-cms-prod.geohub.sa.gov.au`, `opendata.ndw.nu`, `nap.dgt.es`, `tipi.bison-fute.gouv.fr`, `www.cita.lu`, `www.utic.go.kr`, `www.jartic.or.jp` | your IP, and that you are looking at that state or country, since most answer with one file for all of it. British Columbia's and Korea's servers get the map area, and Japan's the prefectures in it |
| **Airport security sites** (the airport's own or its security agency's; `flightqueue.com` and Lufthaven's `workers.dev` address where the airport publishes none) | "Airport security wait times" is on (Settings > Places, on by default) and an airport's page is open, its name is on the map from zoom 10, or it is your destination; at most every 3 minutes each | your IP and which airport |
| **Transitous** (open transit data) | transit stops at street zoom, colored rail lines while "Highlight transit lines" is on, bike-share stations at street zoom while "Bike share" is on (refreshed every minute while Vela is on screen; the remote settings can set this between every 30 seconds and every 10 minutes), every departure board (refreshed every 30 s while open), the real path of a transit trip you expand, transit directions when Google is off or has only a walk for the trip, each bike route leaving now while the "Bike share" chip is on in the Bike tab, and a ferry terminal's next 3 days when you tap "Save timetable for offline" | your IP, the map area, a stop's id or coordinate, the trip's two stops, or a transit trip's start and destination. For bike-share trips, the trip's start and end and the area around them |
| **Transitous** (open transit data) | transit stops at street zoom, colored rail lines while "Highlight transit lines" is on, bike-share stations at street zoom while "Bike share" is on (refreshed every minute while Vela is on screen; the remote settings can set this between every 30 seconds and every 10 minutes), every departure board (refreshed every 30 s while open), the real path of a transit trip you expand, transit directions when Google is off or has only a walk for the trip, each bike route leaving now while the "Bike share" chip is on in the Bike tab, and the paths of up to eight runs when you open a stop with "Draw a stop's lines" on (Settings > Map, on by default) | your IP, the map area, a stop's id or coordinate, the trip's two stops, or a transit trip's start and destination. For bike-share trips, the trip's start and end and the area around them |
| **Transitous** (open transit data) | transit stops at street zoom, colored rail lines while "Highlight transit lines" is on, bike-share stations at street zoom while "Bike share" is on (refreshed every minute while Vela is on screen; the remote settings can set this between every 30 seconds and every 10 minutes), every departure board (refreshed every 30 s while open), the real path of a transit trip you expand and of the rides of the listed trips drawn on the map (none under Low data), transit directions when Google is off or has only a walk for the trip, and each bike route leaving now while the "Bike share" chip is on in the Bike tab | your IP, the map area, a stop's id or coordinate, the trip's two stops, or a transit trip's start and destination. For bike-share trips, the trip's start and end and the area around them |
| **Camera operators** (traffic cameras) | opening a camera with "Traffic cameras" on (Layers, or Settings > Map, off by default), and Refresh; a camera you pinned, a few times for each new picture while the layer is on and Vela is on screen. Showing the cameras on the map asks nobody: the list ships with the app. The operators are listed in [tools/cameras/README.md](tools/cameras/README.md), and the camera's window names its server. Four of them have no https, so a network in between can see that picture | your IP, and which camera you opened |
| **Camera operators** (traffic cameras) | opening a camera with "Traffic cameras" on (Layers, or Settings > Map, off by default), and Refresh; a camera you pinned, a few times for each new picture while the layer is on and Vela is on screen. Showing the cameras on the map asks nobody: the list ships with the app. The operators are listed in [tools/cameras/README.md](tools/cameras/README.md), and the camera's window names its server. 25 servers have no https, so a network in between can see that picture | your IP, and which camera you opened |
| **worldwatcher.live** and **YouTube** (live views) | opening a camera whose window says "Web page": worldwatcher.live names the broadcast, and YouTube gives its video. Never with "Use Vela without Google" on, when the window only offers the page | your IP, and which view you opened |
| **Transitous** (open transit data) | transit stops at street zoom, colored rail lines while "Highlight transit lines" is on, bike-share stations at street zoom while "Bike share" is on (refreshed every minute while Vela is on screen; the remote settings can set this between every 30 seconds and every 10 minutes), every departure board (refreshed every 30 s while open), the real path, fare and alerts of a transit trip you open, transit directions when Google is off or has only a walk for the trip, and each bike route leaving now while the "Bike share" chip is on in the Bike tab | your IP, the map area, a stop's id or coordinate, the trip's two stops, or a transit trip's start and destination. For bike-share trips, the trip's start and end and the area around them |
| **Mobility Database** (`share.mobilitydata.org`) and a transit agency's own live feed | opening a transit trip that leaves within 45 minutes, to say how full its vehicle is; the list of feeds once a week; not with "Use less data" | your IP. The feed is the whole agency's, so it does not say which trip you opened |
| **Open-Meteo** (`archive-api.open-meteo.com`, `marine-api.open-meteo.com`, `api.open-meteo.com`) | opening the page of a city, a region or a country with "City and country pages" on, but not with "Use less data" | your IP and the point of that city or of the country's capital, for its climate, its water temperature and its weather now |
| **Wikipedia**, **Wikivoyage**, **Wikidata** and **NASA POWER** (`en.wikipedia.org`, `en.wikivoyage.org`, `www.wikidata.org`, `power.larc.nasa.gov`) | the same page with "Use Vela without Google" on, but not with "Use less data" | your IP and the area's name, and for NASA its point. The pictures load from `upload.wikimedia.org` |
| **Transitous** (open transit data) | transit stops at street zoom, colored rail lines while "Highlight transit lines" is on, moving buses and trains from zoom 11 while "Transit vehicles" is on and no agency feed covers the view (asked again every 30 seconds while Vela is on screen), up to five spots around such vehicles once an hour, and the stops of one you tap, bike-share stations at street zoom while "Bike share" is on (refreshed every minute while Vela is on screen; the remote settings can set this between every 30 seconds and every 10 minutes), every departure board (refreshed every 30 s while open), the real path of a transit trip you expand, transit directions when Google is off or has only a walk for the trip, and each bike route leaving now while the "Bike share" chip is on in the Bike tab | your IP, the map area, a stop's id or coordinate, the trip's two stops, or a transit trip's start and destination. For bike-share trips, the trip's start and end and the area around them |
| **Transit agencies** (their vehicle feeds and schedules) | the map from zoom 11 while "Transit vehicles" is on (off by default): the live feeds of up to three agencies whose area is in view, every 15 seconds while Vela is on screen, and each one's schedule once a week. The feeds are the ones without a key in the Mobility Database's public catalog, and one built in (`data.calgary.ca`) | your IP. The feed's address is the same for everyone, so an agency learns that you look at its area, not where |
| **Mobility Database** | its catalog of transit feeds, once a week while "Transit vehicles" is on, and most agencies' schedules, which it mirrors. Both are in Google's cloud storage (`storage.googleapis.com`), so nothing here is asked with "Use Vela without Google" on | your IP |
| **AWS** (terrain tiles) | hillshade relief | your IP, tile coordinates |
| **FOSSGIS OSRM** | every route you plan and every reroute; a place whose page you open, for the minutes of the drive there (Settings > Places turns this off); the walks of a transit trip you expand, to draw them along the streets | your IP, the start, end and stop coordinates, and during a reroute your position and heading. For a transit trip's walk, its two ends: the trip's start or end and a stop, or two stops. For a search along a route, your position, points on the route and the places it found, to price the minutes each place adds. Its turn instructions are used wherever its roads match the route. Where Google's route turns at a junction OSRM's route leaves another way, two points 40 m either side of that turn, to check the turn is allowed |
| **AWS** (terrain tiles) | hillshade relief, and the height of a walk or bike route while its panel is open | your IP, tile coordinates |
| **FOSSGIS Valhalla** | a driving route where Google's path and OSRM's differ; a drive with an Avoid switch on when Google gives no route and no downloaded region does; bike routes with "Bike routes prefer bike lanes and quiet streets" on (the default) and no downloaded region | your IP. For a drive, the coordinates along the stretches that differ, to get their street names, or the start and end of an avoiding drive, and two points either side of a turn OSRM finds banned. For a bike route, the start, end and stops. For a GPX track you open, the track's points, once per app session, to match it to the roads |
| **FOSSGIS Valhalla** | a driving route where Google's path and OSRM's differ; a driving plan that ended with one route, once, to ask for other routes; a drive with an Avoid switch on when Google gives no route and no downloaded region does; bike routes with "Bike routes prefer bike lanes and quiet streets" on (the default) and no downloaded region | your IP. For a drive, the coordinates along the stretches that differ, to get their street names, or the start and end of an avoiding drive or of a plan that ended with one route, and two points either side of a turn OSRM finds banned. For a bike route, the start, end and stops. For a GPX track you open, the track's points, once per app session, to match it to the roads |
| **FOSSGIS OSRM** | every route you plan and every reroute; the walks of a transit trip you expand, to draw them along the streets; for a listed bus ride with no other path, the road through its stops | your IP, the start, end and stop coordinates, and during a reroute your position and heading. For a transit trip's walk, its two ends: the trip's start or end and a stop, or two stops. For a search along a route, your position, points on the route and the places it found, to price the minutes each place adds. Its turn instructions are used wherever its roads match the route. Where Google's route turns at a junction OSRM's route leaves another way, two points 40 m either side of that turn, to check the turn is allowed |
| **FOSSGIS Valhalla** | a driving route where Google's path and OSRM's differ; a drive with an Avoid switch on when Google gives no route and no downloaded region does; bike routes with "Bike routes prefer bike lanes and quiet streets" on (the default) and no downloaded region; each drive of up to 120 km in the route list, for its unpaved roads (not with "Use less data") | your IP. For a drive, the coordinates along the stretches that differ, to get their street names, the points of a listed drive, or the start and end of an avoiding drive, and two points either side of a turn OSRM finds banned. For a bike route, the start, end and stops. For a GPX track you open, the track's points, once per app session, to match it to the roads |
| **NDW** (Dutch national road data) | a drive whose route enters the Netherlands, with "Bridge openings" on (the default), then every 5 minutes while a movable bridge is on the route | your IP. A plain file download, the same for everyone |
| **Overpass** (OpenStreetMap) | only where no baked region file covers the spot: traffic lights and stop signs, the opt-in speed camera layer, and with "Lights and stop signs in directions" on the lights along a route when its drive starts; the lights and stop signs of each drive in the route list (not with "Use less data"); saving an area with "Download an area" where no place pack covers it; the license plate cameras for the few seconds at launch before the bundled list loads. When every server refuses, none is asked for a minute | your IP, a bounding box. For a route, points along it. For a saved area, its places, and its addresses and streets over about 20 km around it |
| **Overpass** (OpenStreetMap) | only where no baked region file covers the spot: traffic lights and stop signs, the opt-in speed camera layer, and with "Lights and stop signs in directions" on the lights along a route when its drive starts; saving an area with "Download an area" where no place pack covers it; the license plate cameras for the few seconds at launch before the bundled list loads; "Parking nearby" when you open the list. When every server refuses, none is asked for a minute | your IP, a bounding box. For "Parking nearby", the middle of the map or the car park whose page it is on. For a saved area, its places, and its addresses and streets over about 20 km around it |
| **ThemeParks.wiki, Queue-Times** | opening a theme park, with their switches under Settings > Places > "Live numbers" on | your IP, which park |
| **MobiData BW** (free parking spaces in Germany) | opening the "Parking nearby" list in Germany, with its switch on | your IP, the point the list is for, rounded to about 100 m |
| **data.gov.hk, data.gov.sg** (free parking spaces) | opening that list in Hong Kong or Singapore, with their switches on | your IP; the same address for everybody |
| **DGEG** (fuel prices in Portugal) | a gas station in Portugal among the results or opened, once a day, with its switch on | your IP; the same address for everybody |
| **Overpass** (OpenStreetMap) | only where no baked region file covers the spot: traffic lights and stop signs, the opt-in speed camera layer, and with "Lights and stop signs in directions" on the lights along a route when its drive starts; saving an area with "Download an area" where no place pack covers it; the license plate cameras for the few seconds at launch before the bundled list loads; with "Indoor plans" on (Settings > Map, on by default), zoomed in on a building, once per building. When every server refuses, none is asked for a minute | your IP, a bounding box. For an indoor plan, the point in the middle of the screen. For a saved area, its places, and its addresses and streets over about 20 km around it |
| **Overpass** (OpenStreetMap) | once for a drive, for the lanes before the turns the router knows none for (the points just before those turns, 30 at most, no more after a reroute onto the same roads; never under Low data); else only where no baked region file covers the spot: traffic lights and stop signs, the opt-in speed camera layer, and with "Lights and stop signs in directions" on the lights along a route when its drive starts; saving an area with "Download an area" where no place pack covers it; the license plate cameras for the few seconds at launch before the bundled list loads. When every server refuses, none is asked for a minute | your IP, a bounding box, or for a drive's lanes the points just before its turns, which show the way it takes. For a saved area, its places, and its addresses and streets over about 20 km around it |
| **Overpass** (OpenStreetMap) | Street paint (Settings > Map, on by default): the streets of the map on screen up close and of the road ahead in a drive, in squares of about 500 m, each asked for once in 30 days. The rest only where no baked region file covers the spot: traffic lights and stop signs, the opt-in speed camera layer, and with "Lights and stop signs in directions" on the lights along a route when its drive starts; saving an area with "Download an area" where no place pack covers it; the license plate cameras for the few seconds at launch before the bundled list loads. When every server refuses, none is asked for a minute | your IP, a bounding box. For a saved area, its places, and its addresses and streets over about 20 km around it |
| **Overpass** (OpenStreetMap) | only where no baked region file covers the spot: traffic lights and stop signs, the opt-in speed camera layer, and with "Lights and stop signs in directions" on the lights along a route when its drive starts; saving an area with "Download an area" where no place pack covers it; the license plate cameras for the few seconds at launch before the bundled list loads; with "Outline the open place" on, the border of an area Nominatim does not answer for, by its name around its point. When every server refuses, none is asked for a minute | your IP, a bounding box. For a saved area, its places, and its addresses and streets over about 20 km around it |
| **Overpass** (OpenStreetMap) | only where no baked region file covers the spot: traffic lights and stop signs, the opt-in speed camera layer, and with "Lights and stop signs in directions" on the lights along a route when its drive starts; saving an area with "Download an area" where no place pack covers it; opening a place whose features Google leaves out, for what OpenStreetMap says about it; the license plate cameras for the few seconds at launch before the bundled list loads. When every server refuses, none is asked for a minute | your IP, a bounding box. For a saved area, its places, and its addresses and streets over about 20 km around it |
| **raw.githubusercontent.com, api.github.com, GitHub Pages** | at launch (settings file, map fonts), the settings file again every 15 minutes or so while Vela is on screen (for project notices), about once a day for the update check, once after an update for the What's new notes, and a tap on the offline globe, to check the connection | your IP. A plain file download |
| **github.com** (Tesseract's reading model) | the first time you use "Read a sign" in the parking timer, once | your IP. A plain file download, the same for everyone. The photo and its text stay on the phone |
| **velamaps.org** (Cloudflare Pages) | when the settings file is asked for (above) and GitHub does not answer | your IP. A plain file download, the same for everyone |
| **GitHub release files** | downloading regions, areas, speech models and app updates; streaming the place, building and house-number layers as you browse; streaming speed limits around you and on the road ahead while you drive, where no downloaded region holds the road; the road features file (traffic lights, stop signs, crossings, speed humps and speed cameras) of a region you view at street zoom or drive through, once, and again when it is rebuilt; the station table of a region whose transit stops you view, while its remote switch is on and no downloaded region has one there, once, and again when it is rebuilt; a low-detail world map with your first download | your IP, and which file or byte range is fetched, which implies your rough map area |
| **GitHub release files** (toll prices, plate cameras) | at launch, a small manifest for each, and the file when it has a newer version | your IP. The files are the same for everyone |
| **GitHub release files** (sherpa-onnx project) | downloading a voice from the voice library | your IP, and which voice |
| **Bing Maps** (Microsoft, `tiles.virtualearth.net`, `t0.ssl.ak.tiles.virtualearth.net`) | opening a place, a saved one or a dropped pin included (for the small picture above its card and the large one of an address, a pin or a stop, when photos load by themselves), opening Street View where Google has no picture, with Google off, or in Google's limited view, and walking on from there, with Settings > Privacy > "Street pictures from Bing" on (on by default) | your IP, a box of up to 200 m to each side of the spot, which pictures you view or could step to next (up to 6 ahead are loaded before you walk there), and a browser's User-Agent. No cookie is sent or kept |
| **Bing Maps** (Microsoft, `tiles.virtualearth.net`, `t0.ssl.ak.tiles.virtualearth.net`) | opening Street View where Google has no picture, with Google off, or in Google's limited view, and walking on from there, with Settings > Privacy > "Street pictures from Bing" on (on by default) | your IP, a box of up to 200 m to each side of the spot, which pictures you view or could step to next (up to 6 ahead are loaded before you walk there), and a browser's User-Agent. No cookie is sent or kept |
| **gasbuddy.com** (fuel prices) | with "Fuel prices from GasBuddy" on (the default), in the United States, Canada and Mexico: you open a gas station, or a search lists gas stations and Google has no price for one of them; at most every 15 minutes for the same square kilometer | your IP, a point at the station, and a cookie that lasts until Vela is closed |
| **Bing Maps** (Microsoft, `www.bing.com`) | opening a place page with no hours, phone number, website or address, with Settings > Privacy > "Fill missing details from Bing" on (on by default) | your IP, the place's name, address and point, and a browser's User-Agent. No cookie is sent or kept |
| **Bing Maps** (Microsoft, `www.bing.com`) | opening a place page with no hours, phone number, website or address, with Settings > Privacy > "Fill missing details from Bing" on; opening a place's reviews, with "Reviews from other sites" on (both on by default) | your IP, the place's name, address and point, and a browser's User-Agent. No cookie is sent or kept |
| **Bing Maps** (Microsoft, `www.bing.com`) | opening a place page with no hours, phone number, website or address, with Settings > Privacy > "Fill missing details from Bing" on; opening a place's reviews, and reading on in them (at most 18 requests per place), with "Reviews from other sites" on (both on by default) | your IP, the place's name, address and point, and a browser's User-Agent. No cookie is sent or kept |
| **Restaurant Guru** (`search.restaurantguru.com`, `restaurantguru.com`) | opening the reviews of a restaurant, cafe or bar, with Settings > Privacy > "Restaurant Guru ratings and reviews" on (on by default); opening one that has no rating, with Google off or for a place on Vela's own map that is not looked up on Google. A search and a page, once a day per restaurant (up to four requests where the first search or page is not the right one); up to 10 lists of more reviews, for a tap on "More reviews" each. Nothing for an hour after the site refuses | your IP, the restaurant's name and point, which page or list was opened, and a browser's User-Agent. No cookie is sent or kept. With "Load photos" on, the pictures of the reviewers shown are loaded from where that page links to them: its own picture servers, or the review site's (Google's for a copy of a Google review, never with Google off), which then see your IP |
| **Apple Maps** (`maps.apple.com`, `cdn.apple-mapkit.com`, `api.apple-mapkit.com`) | opening a place, with Settings > Privacy > "Fill missing place details from" > Apple Maps on (on by default); with Google off also a search, and result rows without a rating or photo as you scroll to them; the place's photos when shown | your IP, the place's name, street and point, or the words you searched and the area on screen, and a browser's User-Agent. No cookie is sent or kept. The access token Apple's page gives every visitor is held in memory for half an hour |
| **Bing Maps** (Microsoft, `www.bing.com`) | opening a place, with its switch there on (on by default); with Google off also result rows the others do not know; the place's photos when shown | your IP, the place's name, address and point, a browser's User-Agent, and a cookie with fixed page settings and the place's time offset, the same for everyone there |
| **DuckDuckGo** (`duckduckgo.com`) | opening a place, with its switch there on (on by default); with Google off also searches | your IP, the place's name, address and point, or the words you searched and the area on screen, and a browser's User-Agent. No cookie is sent or kept |
| **GitHub release files** (UK fuel prices) | a gas station in the UK shows up in your results or on a place page without a price; at most every 3 hours after that | your IP. The file is the same one nationwide for everyone, so it says only that you looked at a UK gas station |
| **Gault&Millau** (`www.gaultmillau.com`, `search.gaultmillau.com`: a restaurant's score) | opening a restaurant in one of about 20 countries the guide covers (not the US or Canada), once a month per restaurant, and the guide's search page once a week; not with Settings > Places > "Gault&Millau scores" off or in low data mode | your IP and a circle of 300 m around the restaurant | no account, no cookie; the key sent is the site's own public search key |
| **La Liste** (`www.laliste.com`: a restaurant's score) | opening a restaurant within 40 km of one of the guide's 80 cities, once a month per city; not with Settings > Places > "La Liste scores" off or in low data mode | your IP and the city; the restaurant is looked for on the phone | no account, no key, no cookie |
| **Food safety and health authorities** (their open data and public web pages, no key: the UK Food Standards Agency, US cities, counties and states, health authorities in Canada, national authorities in Europe, Australia and Asia; for Finland `oivakartta.fi` and for Canada, where no authority's own source answered, `passorfail.ca` and `openwarning.com`, three third-party sites that republish the official results) | opening the page of a restaurant, cafe, bar or other food place in a covered area with Settings > Places "Health inspections" on (default); the answer is kept 7 days on the phone; never offline, never for other places; no Google request | your IP and that place's name, street address or position, to the authority that covers it. The bundled lists (Denmark, Norway, Latvia, Germany, Ireland, Hungary, Florida, Los Angeles County, Nevada, New South Wales, Sydney, South Korea, Taiwan) answer on the phone with no request |
| **Food safety and health authorities** (their open data and public web pages, no key: the UK Food Standards Agency, US cities, counties and states, health authorities in Canada, national authorities in Europe, Australia and Asia; for Finland `oivakartta.fi` and for Canada, where no authority's own source answered, `passorfail.ca` and `openwarning.com`, three third-party sites that republish the official results) | opening the page of a restaurant, cafe, bar or other food place in a covered area with Settings > Places "Health inspections" on (default); the answer is kept 30 days on the phone; never offline, never for other places; no Google request | your IP and that place's name, street address or position, to the authority that covers it. The bundled lists (Denmark, Norway, Latvia, Germany, Ireland, Hungary, Florida, Los Angeles County, Nevada, New South Wales, Sydney, South Korea, Taiwan) answer on the phone with no request |
| **Food safety and health authorities** (their open data and public web pages, no key: the UK Food Standards Agency, US cities, counties and states, health authorities in Canada, national authorities in Europe, Australia and Asia; for Finland `oivakartta.fi` and for Canada, where no authority's own source answered, `passorfail.ca` and `openwarning.com`, three third-party sites that republish the official results) | opening the page of a restaurant, cafe, bar or other food place in a covered area with Settings > Places "Health inspections" on (default); the answer is kept 30 days on the phone; never offline, never for other places; no Google request | your IP and that place's name, street address or position, to the authority that covers it. The bundled lists (Denmark, Norway, Latvia, Germany, Ireland, Hungary, Florida, Los Angeles County, Nevada, New South Wales, Sydney, South Korea, Taiwan, Quebec) answer on the phone with no request |
| **Food safety and health authorities** (their open data and public web pages, no key: the UK Food Standards Agency, US cities, counties and states, health authorities in Canada, national authorities in Europe, Australia and Asia; for Finland `oivakartta.fi` and for Canada, where no authority's own source answered, `passorfail.ca` and `openwarning.com`, three third-party sites that republish the official results) | opening the page of a restaurant, cafe, bar or other food place in a covered area with Settings > Places "Health inspections" on (default); the answer is kept 30 days on the phone; never offline, never for other places; no Google request | your IP and that place's name, street address or position, to the authority that covers it. The bundled lists (Denmark, Norway, Latvia, Germany, Ireland, Hungary, Florida, Los Angeles County, Nevada, New South Wales, Sydney, South Korea, Taiwan, Ecuador, Guam, Surabaya, Bangladesh, Nepal, Khyber Pakhtunkhwa) answer on the phone with no request |
| **Food safety and health authorities** (their open data and public web pages, no key: the UK Food Standards Agency, US cities, counties and states, health authorities in Canada, national authorities in Europe, Australia and Asia; for Finland `oivakartta.fi` and for Canada, where no authority's own source answered, `passorfail.ca` and `openwarning.com`, three third-party sites that republish the official results) | opening the page of a restaurant, cafe, bar or other food place in a covered area, or listing one among the first ten results of a search, with Settings > Places "Health inspections" on (default); the answer is kept 30 days on the phone; never offline, never for other places; no Google request | your IP and that place's name, street address or position, to the authority that covers it. On unmetered data, resting the map over a region whose authority publishes one file for all of it downloads that file, with no place named. The bundled lists (Denmark, Norway, Latvia, Germany, Ireland, Hungary, Florida, Los Angeles County, Nevada, New South Wales, Sydney, South Korea, Taiwan) answer on the phone with no request |
| **Bing's web translator**, and Google's when Bing gives nothing and Google is on | opening the inspection page of a place whose result is in another language | your IP and the result's text, never the place |
| **Police and open-data crime sources** (about 60 keyless public open-data portals: `data.police.uk` for England, Wales and Northern Ireland, Eurostat `crim_gen_reg` for Europe, city/national open-data portals in North America, Europe, Asia-Pacific and Latin America, `crimemapping.com` for eight US cities, plus `cityalert.live` CC BY 4.0 recent incidents; one source answers a place) | opening a place sheet, route planner or Safety page with Settings > Places "Safety notes" on (default); or turning on the Safety map layer in Layers (off by default); never offline; no Google request | your IP and the place snapped to a 275 m grid cell (the cell center), or for the UK a 450 m box over the last 12 months; one Overpass request for local building and transit-stop density when adjusting street counts; in Tokyo, Israel and Hong Kong one Nominatim lookup for the name of the area; with the Safety layer on, one Nominatim search for the boundary of the US city or county on screen; for 24 US cities the FBI's Crime Data Explorer page and `api.usa.gov`; in Western Australia the state's site and its boundary service; at most once a month a plain file fetch from `crimewatches.com` for the world table; most bundled national, municipal and neighborhood tables answer completely offline without sending a request |
| **Police and open-data crime sources** (about 60 keyless public open-data portals: `data.police.uk` for England, Wales and Northern Ireland, Eurostat `crim_gen_reg` for Europe, city/national open-data portals in North America, Europe, Asia-Pacific and Latin America, `crimemapping.com` for eight US cities, plus `cityalert.live` CC BY 4.0 recent incidents; one source answers a place) | opening a place sheet, route planner or Safety page with Settings > Places "Safety notes" on (default); or turning on the Safety map layer in Layers (off by default); never offline; no Google request | your IP and the place snapped to a 275 m grid cell (the cell center), or for the UK a 450 m box over the last 12 months; one Overpass request for local building and transit-stop density when adjusting street counts; in Tokyo, Israel and Hong Kong one Nominatim lookup for the name of the area; with the Safety layer on, one Nominatim search for the boundary of the US city or county on screen; for 24 US cities the FBI's Crime Data Explorer page and `api.usa.gov`; at most once a month a plain file fetch from `crimewatches.com` for the world table; most bundled national, municipal and neighborhood tables answer completely offline without sending a request |
| **Police and open-data crime sources** (about 60 keyless public open-data portals: `data.police.uk` for England, Wales and Northern Ireland, Eurostat `crim_gen_reg` for Europe, city/national open-data portals in North America, Europe, Asia-Pacific and Latin America, `crimemapping.com` for eight US cities, plus `cityalert.live` CC BY 4.0 recent incidents; one source answers a place) | opening a place sheet, route planner or Safety page with Settings > Places "Safety notes" on (default); or turning on the Safety map layer in Layers (off by default); never offline; no Google request | your IP and the place snapped to a 275 m grid cell (the cell center), or for the UK a 450 m box over the last 12 months; one Overpass request for local building and transit-stop density when adjusting street counts; in Tokyo and Hong Kong one Nominatim lookup for the name of the area; with the Safety layer on, one Nominatim search for the boundary of the US city or county on screen; for 24 US cities `api.usa.gov`; in Western Australia the state's site and its boundary service; at most once a month a plain file fetch from `crimewatches.com` for the world table; most bundled national, municipal and neighborhood tables answer completely offline without sending a request |
>>
=======
| **Police and open-data crime sources** (about 60 keyless public open-data portals: `data.police.uk` for England, Wales and Northern Ireland, Eurostat `crim_gen_reg` for Europe, city/national open-data portals in North America, Europe, Asia-Pacific and Latin America, `crimemapping.com` for eight US cities, plus `cityalert.live` CC BY 4.0 recent incidents; one source answers a place) | opening a place sheet, route planner or Safety page with Settings > Places "Safety notes" on (default); or turning on the Safety map layer in Layers (off by default); never offline; no Google request | your IP and the place snapped to a 275 m grid cell (the cell center), or for the UK a 450 m box over the last 12 months; one Overpass request for local building and transit-stop density when adjusting street counts; in Tokyo and Hong Kong one Nominatim lookup for the name of the area; with the Safety layer on, one Nominatim search for the boundary of the US city or county on screen; for 24 US cities `api.usa.gov`; at most once a month a plain file fetch from `crimewatches.com` for the world table; most bundled national, municipal and neighborhood tables answer completely offline without sending a request |
>>>>>>> fork/pr/safety-wa-table
| **Police and open-data crime sources** (about 60 keyless public open-data portals: `data.police.uk` for England, Wales and Northern Ireland, Eurostat `crim_gen_reg` for Europe, city/national open-data portals in North America, Europe, Asia-Pacific and Latin America, `crimemapping.com` for eight US cities, plus `cityalert.live` CC BY 4.0 recent incidents; one source answers a place) | opening a place sheet, route planner or Safety page, or listing a place among the first three results of a search, with Settings > Places "Safety notes" on (default); resting the map in an area, at most once per source and run and only on unmetered data; or turning on the Safety map layer in Layers (off by default); never offline; no Google request | your IP and the place snapped to a 275 m grid cell (the cell center), or for the UK a 450 m box over the last 12 months; one Overpass request for local building and transit-stop density when adjusting street counts; in Tokyo and Hong Kong one Nominatim lookup for the name of the area; with the Safety layer on, one Nominatim search for the boundary of the US city or county on screen; for 24 US cities `api.usa.gov`; in Western Australia the state's site and its boundary service; at most once a month a plain file fetch from `crimewatches.com` for the world table; most bundled national, municipal and neighborhood tables answer completely offline without sending a request |

None of these receives a Google account, a name, a device id or your contacts.

The remote settings (the signed settings file Vela reads at launch) can point the OSRM,
Valhalla, Transitous and Overpass requests at another server, which then gets what the table
lists for the service it replaces. They can also turn off the requests to Overpass, Transitous
and Nominatim, and the open router's route requests. They can move Vela's own addresses (the
repository, its release files, the settings file and the website), to `https` addresses only,
for when the project moves.

The signed remote settings can change the address of a Google request, but only to one of the
Google hosts above: `www.google.com`, `google.com`, `maps.googleapis.com`,
`streetviewpixels-pa.googleapis.com` or `mt1.google.com`. A settings file that names any other
host is refused whole.

Settings > Privacy > "Live traffic only when I tap" keeps a planned route on the open routers
alone until you tap Show traffic on the route list. Until then Google is not asked.

## Google, specifically

Google sees the most. Per request it receives your IP address, the search text or the
coordinates, the map area, a browser's User-Agent, the consent cookies (`SOCS` / `CONSENT`,
seeded so the EU consent wall does not block you; they carry no identity) and Google's own
logged-out session cookie. Before the first of them in each session (each time Vela starts, and
after a new session starts), it opens the Google Maps start page once, as a browser would, to be
handed that cookie. A session that has never loaded one of Google's pages also loads the start page
once in a hidden page, about 10 seconds later, for the cookie its script sets. Vela sends these
requests over Cronet, Chrome's network stack, and as Chrome for Android.

What Google does not get from Vela:

- **A Google account.** Vela never signs in.
- **An API key.** Vela's requests are not stamped as coming from an app. The exception is the
  hidden pages below: Android's WebView adds the app's package name
  (`X-Requested-With: app.vela`) to every request it makes itself, and apps cannot turn that
  off. Vela sends those pages' requests over its own network stack instead, which leaves the
  header off. A request Vela cannot carry that way still has it.
- **A device id.** What Google keeps is its own session cookie, the same thing any logged-out
  browser gets. There is one, kept on the phone's storage like a browser's, and every request to
  Google carries it: searches, autocomplete, directions, opened places and the hidden pages. While
  it lasts, Google can link what is asked under it into one history with no name attached. It lasts
  until you start a new one: **Settings > Privacy > Google session** does that every week, every day
  or every time Vela opens if you pick so, and has a button to do it now.
  - When Google answers a search, directions or place request with HTTP 400, Vela starts a new
    session, as the button does, at most once every 10 minutes.

**The limited view.** Google gives some signed-out sessions, new ones especially, a trimmed
answer: fewer photos per page, popular times missing, and a "More reviews" button that loads
nothing. It is decided per session, not per IP address. Vela notices and says so in one line on
the place sheet and under Settings > Privacy > Google session. It usually lifts by itself.
Starting a new session rarely helps, because new sessions start out limited, which is why Vela
keeps one by default.

**Compared with the Google Maps app:** there you are normally signed in, so Google ties every
search, route and stop to your account. With Vela it is closer to `google.com/maps` in a
private browser window: Google sees the IP and the individual requests and cannot link them to
an account. Your IP is still visible to Google and to every service in the table. To hide that
too, run Vela over a VPN or Tor.

| What Google gets | Google Maps app | Google Maps web | Vela |
| --- | --- | --- | --- |
| Tied to your Google account | Yes, always signed in | Yes unless incognito | Never. There is no login |
| A persistent device identifier | Yes (device and ad IDs via Play Services) | Browser cookies | No account, no app key. A logged-out session cookie that you can replace weekly, daily or at every start, and an IP like any website visitor |
| Your precise GPS position | Continuously while open, plus Location History if enabled | While the tab is open | Never while browsing. Searches send the map area and can ask about a small area around you. A route from your location sends that point. During a drive, reroutes and the optional traffic re-check send your current position |
| Every pan and zoom of the map | Yes, their servers render the map | Yes | No, with "Place icons on the map" on Vela data (the default), where Vela has place data. On Both, one places request with the map area after you stop panning |
| Your searches | Yes, saved to your account history | Yes | The text reaches Google anonymously, as you type and when you search |
| Place pages you open | Yes | Yes | The lookup reaches Google anonymously, under the session cookie above |
| Turn-by-turn routes | Yes, full trip telemetry | Yes | Google is asked for the route between two points, and again during the drive for reroutes and the optional traffic re-check. Your GPS trail as a whole never leaves the phone |
| Saved places, home, work | Stored on their servers | Stored on their servers | Stored only on your phone |
| Ad profile building | Feeds your ads profile | Feeds your ads profile | Nothing to attach it to |
| Works with no Google contact at all | No | No | Yes: "Use Vela without Google" online, and downloaded regions offline |

## The hidden pages

Some of Google's data is only served to a real browser engine. For these Vela loads a
`google.com/maps` page in a hidden, logged-out WebView and reads the result:

- **Reviews:** a place's first reviews, loaded when you scroll to them, and the full-screen
  reviews page when you open it. Settings > Places > "Show reviews" turns reviews off, and
  "Load reviews only when I tap" waits for a button.
- **Photos, as a fallback:** the first photos, each "More photos" page and the photo tabs (Menu, Latest, a
  dish) are plain requests to Google Search and Maps.
  The gallery page, which also carries the Menu tab, is loaded only when those come back empty
  or cannot page further.
- **Popular times and missing details:** only when the search reply and a plain follow-up
  request both came back without them.
- **Transit directions**, and a run's stop list when the open transit data has none.
- **Departure boards** where Transitous has no board for the stop, or one without line colors or with few
  live times. A stop opened from its own map icon is first looked up by its name at its place.
- **A shared place link that names only Google's place id** (`maps?cid=`), opened in Vela: the
  page says where the place is.

Settings > Performance > "Load all photos and reviews" (off by default) makes every place you
open walk its whole gallery and up to 50 reviews, which means more page loads.

Popular times come from Google Search: a hidden `google.com/search` page for the place, asked when
its details came without a week, and once in 15 minutes for a place that is open now, for how busy it
is at the moment. A remote setting, on, takes reviews from Search too, 20 at a time. Both send the
is at the moment. A second remote setting, on, takes reviews from Search too, 20 at a time. Both send the
same things as the Maps pages: the place's name and address or Google's id for it, and the session
cookie. Popular times are kept on the phone for 7 days (15 minutes with a live value, 1 day for a
place with none) and deleted by Android's Clear cache, "Clear history" and "Clear map cache".
"Use less data" leaves the live value out. A movie theater's showtimes come from one more such page, for
the theater's name and, when that is not enough, its city.

This is the one place Google's own JavaScript runs on your phone. It runs with no login, but
like any browser visit to Google it can set cookies or fingerprint the browser. Ad and tracker
requests are answered on the phone and never leave it. The page's own pings to Google (what loaded,
how long it took, the account bar) go out by default, as from any browser; **Settings > Privacy >
"Block Google's page telemetry"** answers those on the phone too. Nothing Vela shows depends on any of them. If you never open a Google place, transit
directions, or a board outside Transitous's coverage, no hidden page loads.

**You can see the numbers.** Settings > Privacy > "Requests to Google" counts every request
Vela sends to Google, today and over the last week, by purpose, including what the hidden pages
load. It is counted on your phone and sent nowhere. The only Google traffic it leaves out is
map tiles (the traffic layer and some satellite imagery).
map tiles the map draws itself (the traffic layer and some satellite imagery). The requests for
land, buildings and places are counted, as "Map detail".

## What stays on your phone

Stored locally and never transmitted:

- Saved places, Home and Work, your lists, saved routes, recently viewed places, recent
  searches, parking history
- The place or search that was open when Android ended Vela in the background, for 30 minutes, so it can
  open again
  searches, parking history, the parking timer and its note
- **The opening view**: one picture of the map as it opens at your location, without your dot,
  so the next start shows a whole map at once. It is in the app's cache, is replaced by a later
  start (at most every half hour), is not used after a day, and is deleted by "Clear recents",
  Settings > Privacy > "Clear history" and Android's Clear cache
- Settings
- Downloaded regions and areas
- Places you opened while online, kept so they open offline ("Keep viewed places for offline")
- Recent activity: the places you looked at, got directions to, called, shared or saved, with the time (300 at most).
  It stays on the phone; a cross takes one line away and Settings > Privacy > "Clear history" empties it.
- The addresses of spots you dropped a pin on or tapped in the last 30 days (2,000 at most), so
  the same spot is not looked up twice. They are in the app's cache: Android's Clear cache
  deletes them, and so do Settings > Privacy > "Clear history" and Settings > Offline maps >
  "Clear map cache"

Uninstalling the app removes all of it.

**Contacts (off by default).** With Settings > Search > "Search your contacts" on, typing a
contact's name suggests their saved postal addresses, with the contact's photo and the address
label from your address book. The contact list is read and matched on the phone; the
permission is asked when you flip the switch. If you pick a suggestion, the address text is
looked up as if you had typed it: it goes to Google's search, to Photon with "Use Vela without
Google" on, or to the downloaded region's address index offline. The result opens under the
contact's name on this phone only. The name is never sent anywhere.

**Your position.** Vela asks the phone's GPS for its position while the map is open or a
drive runs. The phone's network location, which on many phones finds you from nearby Wi-Fi and
cell towers by asking a server run by the phone's maker or location service, is asked only
until the GPS has a good fix and again when the GPS has had none for 5 seconds (indoors, in a
tunnel). Vela sends your position to no one for this.

**Pictures on the steps of a walk or ride.** The point of each step on the screen goes to Google, which
answers with the Street View picture there. Settings that turn off photos, or "Use Vela without
Google", or Low data mode stop it.

**Steps on a walk (off by default).** With Settings > Navigation > "Count steps on a walk" on, Vela reads
the phone's step sensor while a walk is guided and shows the count on the screen. Android 10 and
later ask for the "Physical activity" permission when you switch it on. The count stays in the
phone's memory until the next walk and is not saved or sent.

**The destination's picture in the route sheet.** With the route sheet open to its steps, the end of the
route goes to Google, which answers with the Street View picture there. The same settings stop it.
**Google's install verifier.** Vela checks whether the phone has Google's developer verifier,
to decide whether to show the "Keep Vela updating" notice. The answer stays on the phone.

**The timeline (off by default).** With Settings > Privacy > "Timeline" on, Vela saves where the phone goes in files of its
own on the phone. It never leaves the phone: no server gets it, it is not in the device backup, and nothing in Vela sends
it. A notification shows while it records. Vela asks for location only while the phone moves. On a phone with Google Play
services, they tell Vela when the phone starts and stops moving and give it the location, so Google's code on the phone
sees both, under the phone's own Google settings; Vela sends it nothing. Without them the phone's own sensors and GPS do
this. "Delete the whole timeline" removes every saved day, and turning the timeline off keeps what was saved until you do.

**What you did with a place.** Vela keeps on the phone when you opened a place, got directions to it, called, shared or saved
it, the last 300 of these, for "Your visits and history" on its page. It never leaves the phone and is in no backup. The
page's "Delete" removes one place's, and Settings > Privacy > "Clear history" all of it.

**Saving where you park (off by default).** With Settings > Map > "Save where I park" on, the
phone works out where the car was left from the location fixes Vela already gets during a drive
and keeps the spot on the phone, like the P button does. Nothing is sent anywhere. Its option
"Also when the car's Bluetooth disconnects" asks for two more permissions when you turn it on:
Nearby devices, to tell a car's Bluetooth from headphones, and location all the time, so that
when the car's Bluetooth drops with Vela closed, Vela can take one location fix and save the
spot. Vela uses location in the background for nothing else. Turning the option off stops it;
Android's settings take the permissions back.

## No tracking

Vela has no analytics, no advertising, no crash reporting, and no telemetry of its own that
runs without you turning it on. The Google pages Vela loads in hidden WebViews never send their
logging pings or ad requests. Their account bar's background calls go out by default, and
Settings > Privacy can block them. The app
makes network requests only to the services in the table, only when a feature needs them. It is
GPLv3: every request is in
[`core/data/google`](core/src/main/java/app/vela/core/data/google),
[`app/web`](app/src/main/java/app/vela/web) and [`SPEC.md`](SPEC.md).

## Voice search (optional)

The search bar's mic turns speech into a query one of two ways:

- **On your phone.** If you download one of the speech models (Settings > Search; the default
  is Whisper tiny, about 58 MB, in English and Whisper base, about 91 MB, in other languages),
  the mic records into Vela and transcribes on the device. The
  model is downloaded once from Vela's GitHub releases. The audio is never written to disk and
  never leaves the phone. Vela asks for the microphone permission the first time you tap the
  mic.
- **Another voice app.** With an installed voice-input app (FUTO Voice Input, for example),
  the mic hands off through Android's speech-recognition intent. That app records the audio.
  Vela gets the recognized text back and needs no microphone permission for this path.

With neither available, the mic offers to download Vela's own model. Settings > Search turns
the feature off.

## Diagnostics (off by default)

Settings > Diagnostics > "Share diagnostics" keeps a short local log of what the app did:
searches, routes computed, parsing failures, navigation events. It exists so you can export it
and hand it to a developer.

- **Vela uploads nothing.** The log is a small file on your phone. It leaves only when you tap
  "Export debug session" and choose where to send it.
- **It can contain** your search terms, the start and end coordinates of routes, a drive's
  destination name, distance and time, GPS-gap markers, and for the reviews page Google's id
  for the place and how the page loaded. No account, no contacts, no continuous location trail.
- **Turning it off deletes the log.** An export rounds coordinates to about 1 km. "Redact
  places in exports" goes further for a report you mean to post publicly: coordinates round to
  about 10 km, and searches, destinations, links and place names become `[redacted]`.

## Trip recording

Settings > Diagnostics > "Save my trips (for replay)" is a second switch and more revealing than
diagnostics. A new
install asks on its first screens, with "Save my drives on this phone" and "Delete drives after
30 days" both on; installs from before October 23, 2026 keep the setting they had, and their
drives are not deleted until they turn the second switch on under Settings > Diagnostics.

- When on, Vela records the GPS trace of each drive to a file on your phone, so a trip can be
  replayed later to test turn-by-turn, or attached to a bug report.
- With "Delete drives after 30 days" on, a drive is deleted 30 days after it ended, checked at
  every launch and every drive's start.
- This is your exact movement, the most sensitive thing the app stores. Vela never uploads it.
  A trace leaves the phone only when you tap Share on a trip and choose where to send it.
- **Share trims the private ends first, and the dialog always opens on a trim.** At the distance
  you pick (200, 400 or 800 m), it deletes every recorded point that close to the start, the end,
  the recorded destination, and your Home and Work, along with the trip's name, the destination in
  the file header, the spoken directions at either end, and the start of the saved route line.
  Timestamps are rebased to zero. The middle of the drive is kept at full precision, because
  that is where a bug lives. The dialog shows what it removed, and the first remaining
  coordinate, before anything leaves the phone. The untrimmed file is the "0 m" choice, which you
  have to pick, and the copy on your phone is never modified.
- **Several trips at once** (Select trips > Share) go out as one zip, every trip trimmed at one
  distance. A trip too short to keep anything is left out, never sent untrimmed. At "0 m" every
  trip goes untrimmed.
- "Save to phone" writes a trip's full trace to a folder you pick on the phone.
- Recorded trips have Replay, Share, Save to phone, Rename and Delete in Settings > Diagnostics.

There is no traffic-sharing or location-sharing feature. If one is ever added it will need a
server and a new consent screen, and this file will change the day it ships.

*Something inaccurate here? Open an issue.*
