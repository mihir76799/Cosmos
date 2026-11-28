# Cosmos

An Android app for exploring NASA's Astronomy Picture of the Day (APOD).

## Screenshots
<p>
  <img src="screenshots/home.jpeg" width="200" alt="Home screen">
  <img src="screenshots/detail.jpeg" width="200" alt="Detail screen">
  <img src="screenshots/askAI.jpeg" width="200" alt="Ask AI response">
  <img src="screenshots/favorites.jpeg" width="200" alt="Favorites screen">
</p>

## Features
- Shows up to 5 image entries from the latest APOD list
- Detail screen with the image, date and explanation
- Ask AI for a fact about an entry, using Google Gemini
- Save favorites on your device
- Share images through other apps

## Built With
- Java and XML
- RecyclerView and Material Components
- Volley for network requests
- Glide for image loading
- SharedPreferences for favorites
- NASA APOD API
- Gemini API (`gemini-2.5-flash`)

## Setup
1. Clone the repository:
   `git clone https://github.com/mihir76799/Cosmos.git`
2. Open the project in Android Studio.
3. Get a Gemini API key from [Google AI Studio](https://aistudio.google.com/apikey).
4. Add this line to `local.properties` in the project folder:
   `GEMINI_API_KEY=your_key_here`
5. Sync Gradle and run the app on a device or emulator with Android 7.0 (API 24) or later.

The APOD feed does not need an API key. Never commit your Gemini key. It is built into the APK, so don't share an APK containing your key.
