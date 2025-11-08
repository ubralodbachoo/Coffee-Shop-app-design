# ☕ Coffee Shop Mobile App

ყავის მაღაზიის მობილური აპლიკაცია Kotlin-ში Jetpack Compose-ით

## 📱 რა არის შექმნილი

ამ პროექტში შექმნილია ორი მთავარი გვერდი:

1. **Welcome Screen (პირველი გვერდი)**
   - მისასალმებელი გვერდი ლამაზი ყავის სურათით
   - სათაური და აღწერა
   - "Get Started" ღილაკი

2. **Detail Screen (მესამე გვერდი)**
   - პროდუქტის დეტალური ინფორმაცია
   - სურათი, სახელი, რეიტინგი (4.8 ⭐)
   - აღწერა "Read More" ფუნქციით
   - ზომის არჩევა (S, M, L)
   - ფასი და "Buy Now" ღილაკი
   - Favorite ღილაკი

## 🛠 ტექნოლოგიები

- **Kotlin** - პროგრამირების ენა
- **Jetpack Compose** - თანამედროვე Android UI framework
- **Material 3** - დიზაინის სისტემა
- **Navigation Compose** - გვერდებს შორის გადასვლა
- **Coil** - სურათების ჩატვირთვა

## 📂 პროექტის სტრუქტურა

```
android-coffee-app/
├── app/
│   ├── src/main/
│   │   ├── java/com/coffeeshop/app/
│   │   │   ├── MainActivity.kt           # მთავარი Activity
│   │   │   ├── screens/
│   │   │   │   ├── WelcomeScreen.kt      # პირველი გვერდი
│   │   │   │   └── DetailScreen.kt       # მესამე გვერდი
│   │   │   ├── navigation/
│   │   │   │   └── NavGraph.kt           # Navigation კონფიგურაცია
│   │   │   └── ui/theme/
│   │   │       ├── Color.kt              # ფერები
│   │   │       ├── Theme.kt              # Theme
│   │   │       └── Type.kt               # Typography
│   │   ├── res/
│   │   │   └── values/
│   │   │       ├── colors.xml
│   │   │       ├── strings.xml
│   │   │       └── themes.xml
│   │   └── AndroidManifest.xml
│   └── build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
└── gradle.properties
```

## 🚀 როგორ გავუშვა პროექტი

### წინაპირობები

1. **Android Studio** (Giraffe 2022.3.1 ან უფრო ახალი)
   - Download: https://developer.android.com/studio

2. **Java Development Kit (JDK) 17**
   - Android Studio-ს ჩაშენებული აქვს

### ნაბიჯები

1. **გახსენი Android Studio**

2. **Import პროექტი**
   - File → Open
   - აირჩიე `android-coffee-app` საქაღალდე
   - დაელოდე Gradle Sync-ს (რამდენიმე წუთი)

3. **შექმენი Virtual Device (Emulator)**
   - Tools → Device Manager
   - Create Device
   - აირჩიე Pixel 6 ან სხვა თანამედროვე მოწყობილობა
   - აირჩიე System Image: API 34 (Android 14)

4. **გაუშვი აპლიკაცია**
   - დააჭირე ▶️ Run ღილაკს
   - ან Shift + F10 (Windows/Linux) / Control + R (Mac)

## 📖 როგორ მუშაობს კოდი

### 1. MainActivity.kt

ეს არის აპლიკაციის შესასვლელი წერტილი (entry point):

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoffeeShopTheme {  // თემის გამოყენება
                val navController = rememberNavController()
                CoffeeNavGraph(navController = navController)  // Navigation
            }
        }
    }
}
```

### 2. WelcomeScreen.kt

პირველი გვერდი:
- `Box` - კონტეინერი შავი background-ით
- `AsyncImage` - სურათის ჩატვირთვა URL-დან
- `Text` - სათაურები და აღწერა
- `Button` - "Get Started" ღილაკი რომელიც გადაგყავს Detail-ზე

### 3. DetailScreen.kt

დეტალური გვერდი:
- `TopAppBar` - ზედა Navigation ბარი
- `AsyncImage` - პროდუქტის სურათი
- `Row` და `Column` - Layout ორგანიზება
- `SizeButton` - ზომის არჩევის ღილაკები
- `remember` - State management (რა ზომა არის არჩეული)

### 4. NavGraph.kt

Navigation კონფიგურაცია:
```kotlin
NavHost(navController, startDestination = Routes.WELCOME) {
    composable(Routes.WELCOME) { WelcomeScreen(...) }
    composable(Routes.DETAIL) { DetailScreen(...) }
}
```

## 🎨 დიზაინის დეტალები

### ფერები (Color.kt)

- **CoffeeBrown** (#C67C4E) - ყავისფერი (ღილაკები, accent)
- **DarkBackground** (#1A1A1A) - შავი background
- **StarYellow** (#FFC107) - ვარსკვლავები

### Composable ფუნქციები

Jetpack Compose-ში UI იწერება `@Composable` ფუნქციებით:

```kotlin
@Composable
fun WelcomeScreen(onGetStartedClick: () -> Unit) {
    // UI კოდი აქ
}
```

## 🔧 შესაძლო პრობლემები და გადაწყვეტა

### Gradle Sync Failed
```bash
File → Invalidate Caches → Invalidate and Restart
```

### Emulator არ იხსნება
- Android Studio → Tools → AVD Manager
- შექმენი ახალი Virtual Device

### Internet-დან სურათები არ ჩაიტვირთა
- Emulator-ში უნდა იყოს ინტერნეტ კავშირი
- Manifest-ში უკვე დამატებულია `INTERNET` permission

## 📝 შენიშვნები

1. **სურათები**: ამჟამად გამოყენებულია Unsplash-ის სურათები URL-ებით. შეგიძლია შეცვალო `drawable` resource-ებით

2. **ფონტები**: ამჟამად გამოყენებულია სისტემური ფონტი. შეგიძლია დაამატო custom fonts

3. **API Integration**: გვერდები ამჟამად static მონაცემებით მუშაობს. შეგიძლია დაამატო Retrofit და real API

## 🎯 შემდეგი ნაბიჯები

რომ გააუმჯობესო აპლიკაცია:

1. დაამატე მეორე გვერდი (Home Screen ყავის სიით)
2. შექმენი Cart (კალათა) functionality
3. დაამატე Animation-ები გვერდებს შორის
4. შექმენი ViewModel-ები მონაცემების მართვისთვის
5. დაამატო Room Database local storage-სთვის

## 📚 დამატებითი რესურსები

- [Jetpack Compose Docs](https://developer.android.com/jetpack/compose)
- [Kotlin Docs](https://kotlinlang.org/docs/home.html)
- [Material 3 Design](https://m3.material.io/)

## 💡 რჩევები დამწყებთათვის

- **Preview**: გამოიყენე `@Preview` annotation-ი რომ დაინახო UI Android Studio-ში
- **Recomposition**: Compose-ში UI ავტომატურად განახლდება როცა State შეიცვლება
- **Modifier**: გამოიყენე `Modifier` styling-სთვის (padding, size, background)

---

შექმნილია Kotlin-ით Jetpack Compose-ის გამოყენებით ❤️

