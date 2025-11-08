# 🚀 Android Coffee Shop App - დეტალური ინსტრუქცია

## 📋 შინაარსი

1. [Android Studio-ს დაყენება](#1-android-studios-დაყენება)
2. [პროექტის გახსნა](#2-პროექტის-გახსნა)
3. [Emulator-ის კონფიგურაცია](#3-emulator-ის-კონფიგურაცია)
4. [აპლიკაციის გაშვება](#4-აპლიკაციის-გაშვება)
5. [კოდის ახსნა](#5-კოდის-ახსნა)
6. [როგორ შევცვალო დიზაინი](#6-როგორ-შევცვალო-დიზაინი)

---

## 1. Android Studio-ს დაყენება

### Windows-ისთვის:

1. გადადი: https://developer.android.com/studio
2. Download **Android Studio**
3. გაუშვი `.exe` ფაილი
4. Installation Wizard-ში:
   - დააჭირე "Next" → "Next"
   - აირჩიე "Standard" Installation
   - დაელოდე ჩამოტვირთვას (დაახლოებით 2-3GB)
5. Finish-ის შემდეგ გაეშვება Android Studio

### Mac-ისთვის:

1. Download Android Studio `.dmg`
2. გადაიტანე Applications საქაღალდეში
3. გახსენი Android Studio

### პირველი გაშვება:

- თუ ეკითხება SDK-ს შესახებ: დააჭირე "Next" და Install
- დაელოდე SDK ჩამოტვირთვას

---

## 2. პროექტის გახსნა

1. **გახსენი Android Studio**

2. **Import პროექტი:**
   - Welcome Screen-ზე: დააჭირე "Open"
   - ან: File → Open

3. **აირჩიე საქაღალდე:**
   - Navigate: `C:\Users\PC\Desktop\android-coffee-app`
   - დააჭირე "OK"

4. **Gradle Sync:**
   - Android Studio ავტომატურად დაიწყებს Gradle Sync-ს
   - ქვედა მარჯვენა კუთხეში ეჩვენება progress
   - **დაელოდე დასრულებას** (2-5 წუთი პირველ ჯერზე)
   
   თუ რამე error გამოვიდა:
   ```
   File → Invalidate Caches → Invalidate and Restart
   ```

5. **SDK Download (თუ მოთხოვს):**
   - თუ ეკითხება "SDK not found": დააჭირე "Install SDK"
   - დაელოდე ჩამოტვირთვას

---

## 3. Emulator-ის კონფიგურაცია

### Virtual Device-ის შექმნა:

1. **Device Manager-ის გახსნა:**
   - ზედა პანელზე: Tools → Device Manager
   - ან: View → Tool Windows → Device Manager
   - ან: მარჯვენა პანელზე დააჭირე 📱 icon-ს

2. **Create Device:**
   - დააჭირე "Create Device" ღილაკს
   
3. **აირჩიე Hardware:**
   - Category: **Phone**
   - Select: **Pixel 6** (რეკომენდებული)
   - დააჭირე "Next"

4. **System Image:**
   - აირჩიე **API Level 34** (Android 14.0)
   - თუ არ არის Download-ში: დააჭირე Download ღილაკს გვერდით
   - დაელოდე ჩამოტვირთვას
   - დააჭირე "Next"

5. **Verify Configuration:**
   - AVD Name: `Pixel 6 API 34`
   - დააჭირე "Finish"

6. **Test Emulator:**
   - Device Manager-ში დააჭირე ▶️ (Play) icon-ს
   - პირველ ჯერზე ინიციალიზაცია 2-3 წუთი სჭირდება
   - უნდა გაიხსნას Android მოწყობილობა

---

## 4. აპლიკაციის გაშვება

### მეთოდი 1: Run ღილაკი

1. **ზედა პანელზე:**
   - აირჩიე Device: `Pixel 6 API 34`
   - დააჭირე ▶️ **Run** ღილაკს (მწვანე)

2. **დაელოდე Build-ს:**
   - ქვევით ჩანს "Building..." progress
   - პირველ ჯერზე 1-2 წუთი
   - შემდეგ ჯერზე 10-20 წამი

3. **App გაეშვება:**
   - Emulator-ში გაიხსნება Coffee Shop App
   - უნდა დაინახო Welcome Screen შავი background-ით

### მეთოდი 2: Keyboard Shortcut

- Windows/Linux: **Shift + F10**
- Mac: **Control + R**

### თუ Error გამოვიდა:

**"Failed to install APK":**
```
Build → Clean Project
Build → Rebuild Project
შემდეგ Run კიდევ ერთხელ
```

**"Gradle Build Failed":**
```
File → Sync Project with Gradle Files
```

---

## 5. კოდის ახსნა

### პროექტის სტრუქტურა (მარცხენა Panel):

```
android-coffee-app/
├── app/src/main/java/com/coffeeshop/app/
│   ├── MainActivity.kt              # აქედან იწყება App
│   ├── screens/
│   │   ├── WelcomeScreen.kt        # პირველი გვერდი
│   │   └── DetailScreen.kt         # მესამე გვერდი
│   ├── navigation/
│   │   └── NavGraph.kt             # Navigation
│   └── ui/theme/
│       ├── Color.kt                # ფერები
│       └── Theme.kt                # Theme
```

### როგორ ვნახო Preview:

1. **გახსენი ფაილი:** `WelcomeScreen.kt`
2. **ზედა მარჯვენა კუთხე:** დააჭირე "Split" ან "Design"
3. **ჩანს Preview:** UI გარეშე Run-ის

თუ Preview არ ჩანს:
- დარწმუნდი რომ ფაილში არის `@Preview` annotation
- View → Tool Windows → Preview

### ძირითადი Concepts:

#### 1. Composable ფუნქცია

```kotlin
@Composable
fun WelcomeScreen(onGetStartedClick: () -> Unit) {
    // UI კოდი
}
```

- `@Composable` = ეს არის UI ფუნქცია
- `onGetStartedClick: () -> Unit` = callback ფუნქცია (როცა ღილაკს დააჭერს)

#### 2. Layout ელემენტები

```kotlin
Column {  // ვერტიკალური განლაგება
    Text("Title")
    Button(onClick = {}) { Text("Click") }
}

Row {  // ჰორიზონტალური განლაგება
    Icon(...)
    Text("Rating")
}
```

#### 3. State Management

```kotlin
var selectedSize by remember { mutableStateOf("M") }
```

- `remember` = შეინახავს value-ს Recomposition-ის შემდეგაც
- `mutableStateOf` = როცა შეიცვლება, UI ავტომატურად განახლდება

#### 4. Navigation

```kotlin
navController.navigate(Routes.DETAIL)  // გადადი Detail გვერდზე
navController.popBackStack()           // დაბრუნდი უკან
```

---

## 6. როგორ შევცვალო დიზაინი

### ფერების შეცვლა:

**ფაილი:** `app/src/main/java/com/coffeeshop/app/ui/theme/Color.kt`

```kotlin
val CoffeeBrown = Color(0xFFC67C4E)  // შეცვალე Hex Code
```

Hex ფერის პოვნა: https://colorhunt.co/

### ტექსტის შეცვლა:

**Welcome Screen სათაური:**

**ფაილი:** `WelcomeScreen.kt`, ხაზი 61

```kotlin
Text(
    text = "შენი ახალი ტექსტი აქ",  // შეცვალე
    fontSize = 32.sp,
    fontWeight = FontWeight.Bold,
    color = Color.White
)
```

### ღილაკის სტილის შეცვლა:

**ფაილი:** `WelcomeScreen.kt`, ხაზი 89

```kotlin
Button(
    onClick = onGetStartedClick,
    modifier = Modifier
        .fillMaxWidth()
        .height(56.dp),
    shape = RoundedCornerShape(16.dp),  // კუთხეების სიმრგვალე
    colors = ButtonDefaults.buttonColors(
        containerColor = CoffeeBrown  // ფერი
    )
)
```

### სურათის შეცვლა:

#### მეთოდი 1: სხვა URL

**ფაილი:** `WelcomeScreen.kt`, ხაზი 49

```kotlin
AsyncImage(
    model = "შენი-ახალი-URL-აქ",  // შეცვალე
    contentDescription = "Coffee cup"
)
```

#### მეთოდი 2: Local სურათი

1. **დააკოპირე სურათი:**
   - სურათს დააკოპირე: `app/src/main/res/drawable/`
   - სახელი: `coffee_cup.jpg`

2. **შეცვალე კოდი:**
```kotlin
Image(
    painter = painterResource(R.drawable.coffee_cup),
    contentDescription = "Coffee cup"
)
```

### ზომის შეცვლა:

```kotlin
.height(400.dp)  // შეცვალე რიცხვი
.padding(16.dp)  // padding
```

---

## 🐛 ხშირი პრობლემები

### 1. "SDK Location not found"

**გადაწყვეტა:**
```
File → Project Structure → SDK Location
დააჭირე "Download" Android SDK-ზე
```

### 2. "Gradle Sync Failed"

**გადაწყვეტა:**
```
File → Invalidate Caches → Invalidate and Restart
დაელოდე რამდენიმე წუთი
```

### 3. "No connected devices"

**გადაწყვეტა:**
```
Tools → Device Manager → Create Device
გააკეთე Virtual Device ზემოთ მოცემული ინსტრუქციით
```

### 4. "Build Failed: Java version"

**გადაწყვეტა:**
```
File → Settings → Build, Execution, Deployment → Build Tools → Gradle
Gradle JDK: აირჩიე "jbr-17" ან "Android Studio Java"
```

### 5. Emulator ძალიან ნელია

**გადაწყვეტა:**
```
Device Manager → Edit Device (✏️)
Show Advanced Settings
- RAM: 2048 MB
- VM Heap: 256 MB
Enable Hardware Acceleration
```

### 6. სურათები არ ჩაიტვირთა

**გადაწყვეტა:**
- Emulator-ში უნდა იყოს ინტერნეტ
- ან გამოიყენე Local სურათები

---

## 📚 სასწავლო რესურსები

### Kotlin-ის სწავლა:

- [Kotlin Basics](https://kotlinlang.org/docs/basic-syntax.html) (ინგლისურად)
- [Kotlin Tour](https://play.kotlinlang.org/) (Interactive)

### Jetpack Compose:

- [Official Tutorial](https://developer.android.com/courses/pathways/compose)
- [Compose Basics](https://developer.android.com/jetpack/compose/tutorial)

### YouTube Channels (რეკომენდებული):

- **Philipp Lackner** - Android Development
- **CodingWithMitch** - Kotlin & Compose
- **Android Developers** - Official Channel

---

## 🎯 შემდეგი ნაბიჯები

### Level 1: მარტივი ცვლილებები
1. შეცვალე ფერები
2. შეცვალე ტექსტები
3. დაამატე ახალი ღილაკი

### Level 2: ფუნქციონალურობა
1. დაამატე კიდევ ერთი გვერდი
2. შექმენი List ყავის პროდუქტების
3. დაამატე Search ფუნქცია

### Level 3: მონაცემთა მართვა
1. დაამატე ViewModel
2. შექმენი Database Room-ით
3. გამოიყენე API Retrofit-ით

---

## 💡 რჩევები

1. **ყოველთვის Save:** `Ctrl+S` (Windows) / `Cmd+S` (Mac)
2. **Code Formatting:** `Ctrl+Alt+L` (Windows) / `Cmd+Option+L` (Mac)
3. **Auto-Import:** Settings → Editor → Auto Import → Enable
4. **Error-ების კითხვა:** ქვედა panel-ზე "Build" ჩანს რა არის error
5. **Google Search:** თუ error გამოვიდა, copy-paste Google-ში

---

## 🤝 დახმარება

თუ რამე პრობლემა გაქვს:

1. წაიკითხე Error Message-ი
2. შეამოწმე Build Output (ქვედა panel)
3. Google: "kotlin compose [შენი error]"
4. StackOverflow-ზე ძებნა

---

## ✅ Checklist - რა უნდა მუშაობდეს

- [ ] Android Studio გაიხსნა
- [ ] პროექტი Import-ებულია
- [ ] Gradle Sync წარმატებით დასრულდა
- [ ] Emulator იქმნება და იხსნება
- [ ] App ჩაიტვირთა Emulator-ზე
- [ ] Welcome Screen ჩანს
- [ ] "Get Started" ღილაკი მუშაობს
- [ ] Detail Screen იხსნება
- [ ] ზომის არჩევა მუშაობს
- [ ] უკან დაბრუნება მუშაობს

---

**წარმატებები! 🎉**

ახლა გაქვს სრულად მუშა Android აპლიკაცია Kotlin-ში!

