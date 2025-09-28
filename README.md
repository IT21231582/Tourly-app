# Tourly - Native Android Home Screen

A complete native Android implementation using **Kotlin + XML layouts** that matches the provided design screenshot. Built with AndroidX and Material Components.

## 📱 Features Implemented

### ✅ Home Screen Layout
- **Profile Section**: Circular profile picture (56dp) with welcome text
- **Search Bar**: AutoCompleteTextView with location dropdown (Galle, Unawatuna, Mirissa)
- **Action Cards**: Doctor and SOS buttons with proper styling and ripple effects
- **Ad Banner**: Placeholder with green border
- **Bottom Navigation**: Four-tab navigation with highlighted home icon

### ✅ Navigation & Activities
- Complete navigation between all screens
- Placeholder activities for Doctor, SOS, Messages, Profile, Settings
- Proper Intent handling and activity lifecycle management

### ✅ Material Design
- Material 3 color scheme (#4CAF50 primary, #C8E6C9 light green)
- Rounded corners and proper spacing
- Ripple effects and touch feedback
- Consistent typography and iconography

## 🚀 Quick Setup

### 1. Project Requirements
- **minSdk**: 21 (Android 5.0)
- **targetSdk**: 33+
- **Language**: Kotlin
- **UI**: XML layouts with Material Components

### 2. Dependencies (add to build.gradle)
```kotlin
dependencies {
    implementation 'androidx.appcompat:appcompat:1.6.1'
    implementation 'com.google.android.material:material:1.9.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
    implementation 'androidx.core:core-ktx:1.10.1'
    
    // For image loading (optional)
    implementation 'com.github.bumptech.glide:glide:4.15.1'
}
```

### 3. Files Created

#### Layout Files
- `res/layout/activity_home.xml` - Main home screen layout
- `res/layout/activity_doctor.xml` - Doctor screen placeholder
- `res/layout/activity_sos.xml` - SOS screen placeholder
- `res/layout/activity_messages.xml` - Messages screen placeholder
- `res/layout/activity_profile.xml` - Profile screen placeholder
- `res/layout/activity_settings.xml` - Settings screen placeholder

#### Menu Files
- `res/menu/bottom_nav_menu.xml` - Bottom navigation menu

#### Drawable Resources
- `res/drawable/circle_background.xml` - Profile picture background
- `res/drawable/circle_button_background.xml` - Icon button background
- `res/drawable/rounded_search.xml` - Search bar background
- `res/drawable/ic_*.xml` - Vector icons for all UI elements

#### Resource Files
- `res/values/colors.xml` - Color definitions
- `res/values/dimens.xml` - Dimension values
- `res/values/strings.xml` - String resources

#### Kotlin Activities
- `HomeActivity.kt` - Main home screen logic
- `DoctorActivity.kt` - Doctor screen
- `SosActivity.kt` - SOS screen
- `MessagesActivity.kt` - Messages screen
- `ProfileActivity.kt` - Profile screen
- `SettingsActivity.kt` - Settings screen

#### Manifest
- Updated `AndroidManifest.xml` with all activity declarations

## 🎨 Design Specifications

### Colors
- **Primary Green**: #4CAF50 (bottom navigation, active states)
- **Light Green**: #C8E6C9 (buttons, search bar, accents)
- **White**: #FFFFFF (backgrounds)
- **Dark Text**: #212121 (primary text)

### Layout Details
- **Profile Picture**: 56dp circular image
- **Search Bar**: 56dp height, 28dp corner radius
- **Action Cards**: 120dp height, 16dp corner radius
- **Ad Banner**: 120dp height with green border
- **Bottom Nav**: Material green background with white icons

### Spacing
- **Margins**: 8dp, 16dp, 20dp, 32dp
- **Padding**: 8dp, 16dp, 24dp
- **Corner Radius**: 8dp, 16dp, 28dp

## 🔧 Key Features

### AutoCompleteTextView Location Search
```kotlin
// Shows dropdown on touch
acLocationSearch.setOnTouchListener { _, event ->
    if (event.action == MotionEvent.ACTION_DOWN) {
        acLocationSearch.showDropDown()
    }
    false
}

// Handles location selection
acLocationSearch.setOnItemClickListener { _, _, position, _ ->
    val selectedLocation = locations[position]
    acLocationSearch.setText(selectedLocation)
    // TODO: Save location preference
}
```

### Navigation Handling
```kotlin
bottomNav.setOnItemSelectedListener { item ->
    when (item.itemId) {
        R.id.nav_home -> true // Already in home
        R.id.nav_messages -> {
            startActivity(Intent(this, MessagesActivity::class.java))
            true
        }
        // ... other navigation items
    }
}
```

### Action Card Click Handlers
```kotlin
cardDoctor.setOnClickListener {
    startActivity(Intent(this, DoctorActivity::class.java))
}

cardSOS.setOnClickListener {
    startActivity(Intent(this, SosActivity::class.java))
}
```

## 📝 Next Steps & Enhancements

### 1. Profile Image Loading
Replace placeholder with real image loading:
```kotlin
// Add Glide dependency first
Glide.with(this)
    .load("https://example.com/profile.jpg")
    .placeholder(R.drawable.ic_person_placeholder)
    .error(R.drawable.ic_person_placeholder)
    .into(ivProfile)
```

### 2. Ad Integration
Replace placeholder with actual ad implementation:
```kotlin
// Example with AdMob
val adView = findViewById<AdView>(R.id.adView)
val adRequest = AdRequest.Builder().build()
adView.loadAd(adRequest)
```

### 3. Location Persistence
Save selected location to SharedPreferences:
```kotlin
val prefs = getSharedPreferences("app_prefs", MODE_PRIVATE)
prefs.edit().putString("selected_location", location).apply()
```

### 4. Real Data Integration
- Connect to backend APIs
- Implement real user profiles
- Add actual doctor/SOS functionality
- Implement messaging system

### 5. UI Enhancements
- Add animations and transitions
- Implement dark mode support
- Add more interactive elements
- Improve accessibility

## 🏃‍♂️ Running the App

1. **Open in Android Studio**
2. **Sync Project** - Let Gradle resolve dependencies
3. **Run on Emulator/Device** - The app will launch with the home screen
4. **Test Navigation** - Tap buttons and navigation items to verify functionality

## 📋 Testing Checklist

- [ ] Profile picture displays correctly
- [ ] Search bar shows location dropdown on touch
- [ ] Location selection updates search text
- [ ] Doctor button navigates to DoctorActivity
- [ ] SOS button navigates to SosActivity
- [ ] Bottom navigation highlights home by default
- [ ] All navigation items work correctly
- [ ] Ad banner placeholder displays
- [ ] Material design colors and styling match design
- [ ] Ripple effects work on clickable elements

## 🎯 Project Structure

```
app/src/main/
├── java/com/example/tourly/
│   ├── HomeActivity.kt
│   ├── DoctorActivity.kt
│   ├── SosActivity.kt
│   ├── MessagesActivity.kt
│   ├── ProfileActivity.kt
│   └── SettingsActivity.kt
├── res/
│   ├── layout/
│   │   ├── activity_home.xml
│   │   ├── activity_doctor.xml
│   │   ├── activity_sos.xml
│   │   ├── activity_messages.xml
│   │   ├── activity_profile.xml
│   │   └── activity_settings.xml
│   ├── menu/
│   │   └── bottom_nav_menu.xml
│   ├── drawable/
│   │   ├── circle_background.xml
│   │   ├── circle_button_background.xml
│   │   ├── rounded_search.xml
│   │   └── ic_*.xml (all icons)
│   └── values/
│       ├── colors.xml
│       ├── dimens.xml
│       └── strings.xml
└── AndroidManifest.xml
```

## ✨ Ready to Use!

The implementation is complete and ready to run. All files are properly structured and follow Android development best practices. Simply open the project in Android Studio and run it to see the beautiful home screen that matches your design requirements!

