# Tourly - Jetpack Compose HomeScreen

A complete Jetpack Compose implementation using **Material 3** that exactly matches the provided design screenshot. Built with modern Android development practices.

## 📱 Features Implemented

### ✅ HomeScreen Layout (Exact Design Match)
- **Top Profile Row**: 48dp circular profile image, welcome text, notification & settings buttons
- **Search Bar**: 56dp height, 28dp corner radius, light green background with dropdown
- **Action Cards**: Doctor & SOS cards (120dp x 120dp) with Material ripple effects
- **Ad Banner**: 120dp height with green border and centered text
- **Bottom Navigation**: Material3 NavigationBar with 4 items and green highlighting

### ✅ Navigation & Screens
- Complete Navigation Compose setup with NavHost
- Routes: "home", "doctor", "sos", "notifications", "profile", "settings"
- Placeholder composables for all screens
- Proper navigation handling with lambda callbacks

### ✅ Material 3 Design System
- Exact color scheme (#4CAF50 primary, #C8E6C9 light green)
- Material 3 components (NavigationBar, Card, OutlinedTextField)
- Proper typography and spacing
- Ripple effects and touch feedback

## 🚀 Quick Setup

### 1. Project Requirements
- **minSdk**: 21 (Android 5.0)
- **targetSdk**: 33+
- **Language**: Kotlin
- **UI**: Jetpack Compose with Material 3

### 2. Dependencies (already in build.gradle)
```kotlin
dependencies {
    // Compose BOM
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation.compose)
}
```

### 3. Files Created

#### Compose Screens
- `ui/screens/HomeScreen.kt` - Complete home screen composable
- `ui/screens/OtherScreens.kt` - Placeholder screens (Doctor, SOS, etc.)

#### Navigation
- `ui/navigation/AppNavigation.kt` - NavHost with all routes

#### Theme
- `ui/theme/Theme.kt` - Material 3 theme setup
- `ui/theme/Color.kt` - Color definitions
- `ui/theme/Type.kt` - Typography setup

#### Main Activity
- `MainActivity.kt` - Updated for Compose with setContent

## 🎨 Design Specifications (Exact Match)

### Colors
- **Primary Green**: #4CAF50 (bottom navigation, active states)
- **Light Green**: #C8E6C9 (buttons, search bar, card backgrounds)
- **White**: #FFFFFF (backgrounds)
- **Dark Text**: #212121 (primary text)
- **Hint Text**: #757575 (placeholder text)

### Layout Specifications
- **Profile Image**: 48dp circular with gray background
- **Search Bar**: 56dp height, 28dp corner radius
- **Action Cards**: 120dp x 120dp, 16dp corner radius
- **Ad Banner**: 120dp height with 1dp green border
- **Bottom Nav**: Material green background with white icons

### Spacing & Padding
- **Top Row**: horizontal = 16.dp, vertical = 12.dp
- **Search Bar**: horizontal = 16.dp
- **Action Cards**: horizontal = 24.dp
- **Ad Banner**: horizontal = 16.dp

## 🔧 Key Implementation Details

### HomeScreen Composable Structure
```kotlin
@Composable
fun HomeScreen(
    onNavigateToDoctor: () -> Unit,
    onNavigateToSOS: () -> Unit,
    onNavigateToNotifications: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    Column(modifier = Modifier.fillMaxSize()) {
        // 1. Top Profile Row
        // 2. Search Bar with Dropdown
        // 3. Middle Action Cards
        // 4. Ad Banner
        // 5. Bottom Navigation
    }
}
```

### Search Bar with Dropdown
```kotlin
var selectedLocation by remember { mutableStateOf("") }
var expanded by remember { mutableStateOf(false) }
val locations = listOf("Galle", "Unawatuna", "Mirissa")

OutlinedTextField(
    value = selectedLocation,
    onValueChange = { selectedLocation = it },
    placeholder = { Text("Where Are You At ?") },
    trailingIcon = { Icon(Icons.Default.Search, "Search") },
    colors = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = Color(0xFFC8E6C9),
        unfocusedContainerColor = Color(0xFFC8E6C9)
    ),
    shape = RoundedCornerShape(28.dp),
    readOnly = true
)

DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
    locations.forEach { location ->
        DropdownMenuItem(
            text = { Text(location) },
            onClick = {
                selectedLocation = location
                expanded = false
            }
        )
    }
}
```

### Action Cards with Navigation
```kotlin
Card(
    modifier = Modifier
        .size(120.dp)
        .clickable { onNavigateToDoctor() },
    colors = CardDefaults.cardColors(containerColor = Color(0xFFC8E6C9)),
    shape = RoundedCornerShape(16.dp)
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.LocalHospital, "Doctor", modifier = Modifier.size(32.dp))
        Text("Doctor", fontSize = 16.sp, fontWeight = FontWeight.Medium)
    }
}
```

### Bottom Navigation with Highlighting
```kotlin
NavigationBar(containerColor = Color(0xFF4CAF50)) {
    NavigationBarItem(
        icon = {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF388E3C)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Home, "Home", tint = Color.White)
            }
        },
        label = { Text("Home", color = Color.White) },
        selected = true,
        onClick = { /* Already in home */ }
    )
    // ... other navigation items
}
```

### Navigation Setup
```kotlin
@Composable
fun AppNavigation(navController: NavHostController) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                onNavigateToDoctor = { navController.navigate("doctor") },
                onNavigateToSOS = { navController.navigate("sos") },
                onNavigateToNotifications = { navController.navigate("notifications") },
                onNavigateToProfile = { navController.navigate("profile") },
                onNavigateToSettings = { navController.navigate("settings") }
            )
        }
        composable("doctor") { DoctorScreen() }
        composable("sos") { SosScreen() }
        composable("notifications") { NotificationsScreen() }
        composable("profile") { ProfileScreen() }
        composable("settings") { SettingsScreen() }
    }
}
```

## 🏃‍♂️ Running the App

1. **Open in Android Studio**
2. **Sync Project** - Gradle will resolve Compose dependencies
3. **Run on Emulator/Device** - The app launches with the Compose home screen
4. **Test Navigation** - Tap buttons and navigation items to verify functionality

## 📋 Testing Checklist

- [ ] Profile image displays as 48dp circle
- [ ] Welcome text shows "Hi, Welcome Back" and "John Doe"
- [ ] Notification and Settings buttons are clickable circles
- [ ] Search bar shows dropdown with locations on tap
- [ ] Location selection updates search text
- [ ] Doctor card navigates to DoctorScreen
- [ ] SOS card navigates to SosScreen
- [ ] Bottom navigation highlights home with green background
- [ ] All navigation items work correctly
- [ ] Ad banner displays with green border
- [ ] Material 3 colors and styling match design exactly
- [ ] Ripple effects work on all clickable elements

## 🎯 Project Structure

```
app/src/main/java/com/example/tourly/
├── MainActivity.kt
├── ui/
│   ├── screens/
│   │   ├── HomeScreen.kt
│   │   └── OtherScreens.kt
│   ├── navigation/
│   │   └── AppNavigation.kt
│   └── theme/
│       ├── Theme.kt
│       ├── Color.kt
│       └── Type.kt
└── ...
```

## ✨ Key Features

### Material 3 Components Used
- `NavigationBar` & `NavigationBarItem` for bottom navigation
- `Card` & `CardDefaults` for action cards
- `OutlinedTextField` & `OutlinedTextFieldDefaults` for search bar
- `DropdownMenu` & `DropdownMenuItem` for location selection
- `Icon` with Material Icons for all UI elements

### State Management
- `remember` for local state (selected location, dropdown visibility)
- `mutableStateOf` for reactive UI updates
- Navigation state managed by NavController

### Design System Compliance
- Exact color values from design specification
- Proper spacing and padding as specified
- Material 3 elevation and ripple effects
- Consistent typography with explicit font weights

## 🚀 Ready to Use!

The Jetpack Compose implementation is complete and ready to run. All files are properly structured and follow modern Android development best practices. Simply open the project in Android Studio and run it to see the beautiful Material 3 home screen that exactly matches your design requirements!

### Next Steps for Enhancement
- Add real profile image loading with Coil/Glide
- Implement actual ad integration
- Add animations and transitions
- Connect to backend APIs
- Implement real functionality for Doctor/SOS features

