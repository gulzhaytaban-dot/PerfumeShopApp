# Perfume Shop App

A shopping app for one category: perfume. Users can browse perfumes, view details, and add them to favorites/cart.

## Group Members
- Ahemeili Nuerjuma
- Aisha Zholdybayeva
- Talshyn Altynbekkyzy
- Lashyn 

## Main Features
- Home screen search: search bar at the top filters perfumes by name while typing
- Perfume detail screen (navigation with perfumeId)
- Favorites / cart screen
- MVVM architecture with ViewModel + StateFlow
- Navigation Compose
- Home screen: 2-column grid of perfume cards (PerfumeCard, HomeScreen) with data from PerfumeViewModel (StateFlow)
- Cart screen: add to cart, quantity +/-, remove item, total price (CartViewModel with StateFlow)
- Real perfume data from DummyJSON API (Retrofit + PerfumeRepository)
- Export cart items to a CSV file using Android's file picker.
- Switch between light and dark mode from the top app bar. The app remembers the selected theme after restart.
- Show product volume on the detail screen when the value is greater than 0 ml.
## Tech
Kotlin, Jetpack Compose, Material 3, MVVM with ViewModel and StateFlow,
Navigation Compose, Retrofit, Gson, Coil, Room, Preferences DataStore,
and Android's Storage Access Framework.

## Local storage (Room)
- `CartEntity` — cart row (perfume data + quantity)
- `CartDao` — insert, getAll (Flow), getById, updateQuantity, delete, clear
- `AppDatabase` — Room database `perfume_shop.db`
- `CartRepository` — maps entities to `CartItem` and exposes `items: Flow`

## Search (Home)
- `PerfumeSearch.kt` - `filterByName` extension (case-insensitive, trims spaces)
- `PerfumeViewModel` - `searchQuery`, `filteredPerfumes`, `onSearchQueryChange`, `onClearSearch`
- `PerfumeSearchBar` - search field with search icon, clear button, and Search keyboard action
- `HomeScreen` - search bar on top, "no results" state
- `PerfumeSearchTest` - unit tests for the filter

## Screenshots

| Light mode | Dark mode |
| --- | --- |
| ![Home screen in light mode](docs/screenshots/home-light.png) | ![Home screen in dark mode](docs/screenshots/home-dark.png) |

## Week 14 Contributions

| Team member | Contribution |
| --- | --- |
| Ahemeili Nuerjuma | Added cart export to CSV. |
| [Search team member] | Added Home screen search by perfume name. |
| [Favorites team member] | Assigned to the Favorites screen and Room persistence. |
| Lashyn | Moved the dark mode switch to the top app bar, hid zero-volume values on the detail screen, cleaned up obsolete TODO comments, and updated the README with screenshots. |

## Run the app

1. Open the project in Android Studio and wait for Gradle sync.
2. Select an Android emulator or a connected Android device.
3. Select the `app` configuration and click **Run**.
