# 💻 კოდის მაგალითები - Coffee Shop App

## 📚 სწრაფი რეფერენსი

ამ ფაილში მოცემულია ყველაზე ხშირად გამოყენებადი კოდის ნიმუშები, რომლებიც შეგიძლია copy-paste გააკეთო და მოარგო შენს საჭიროებებს.

---

## 1. 🎨 UI ელემენტები

### 1.1 ღილაკი (Button)

```kotlin
Button(
    onClick = { /* აქ შენი კოდი */ },
    modifier = Modifier
        .fillMaxWidth()              // სრული სიგანე
        .height(56.dp),              // სიმაღლე
    shape = RoundedCornerShape(16.dp), // მომრგვალებული კუთხეები
    colors = ButtonDefaults.buttonColors(
        containerColor = CoffeeBrown  // ფერი
    )
) {
    Text(
        text = "ღილაკის ტექსტი",
        fontSize = 16.sp,
        fontWeight = FontWeight.SemiBold,
        color = Color.White
    )
}
```

### 1.2 ტექსტი (Text)

```kotlin
// დიდი სათაური
Text(
    text = "მთავარი სათაური",
    fontSize = 32.sp,
    fontWeight = FontWeight.Bold,
    color = Color.White,
    textAlign = TextAlign.Center
)

// ჩვეულებრივი ტექსტი
Text(
    text = "ჩვეულებრივი ტექსტი აქ",
    fontSize = 14.sp,
    fontWeight = FontWeight.Normal,
    color = Gray,
    lineHeight = 20.sp
)

// ტექსტი max ხაზებით
Text(
    text = "გრძელი ტექსტი...",
    maxLines = 3,
    overflow = TextOverflow.Ellipsis  // ... დასასრულს
)
```

### 1.3 სურათი (Image)

```kotlin
// ინტერნეტიდან
AsyncImage(
    model = "https://example.com/image.jpg",
    contentDescription = "აღწერა",
    modifier = Modifier
        .fillMaxWidth()
        .height(240.dp)
        .clip(RoundedCornerShape(16.dp)),
    contentScale = ContentScale.Crop
)

// Local Resource-დან
Image(
    painter = painterResource(R.drawable.my_image),
    contentDescription = "აღწერა",
    modifier = Modifier.size(100.dp)
)
```

### 1.4 Icon

```kotlin
Icon(
    imageVector = Icons.Default.Favorite,
    contentDescription = "Favorite",
    tint = Color.Red,
    modifier = Modifier.size(24.dp)
)

// Icon ღილაკი
IconButton(onClick = { /* action */ }) {
    Icon(
        imageVector = Icons.Default.ArrowBack,
        contentDescription = "Back"
    )
}
```

---

## 2. 📐 Layout-ები

### 2.1 Column (ვერტიკალური)

```kotlin
Column(
    modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
    horizontalAlignment = Alignment.CenterHorizontally,  // ცენტრში
    verticalArrangement = Arrangement.SpaceBetween       // ბოლოებში
) {
    Text("ზედა ელემენტი")
    Text("შუა ელემენტი")
    Text("ქვედა ელემენტი")
}
```

### 2.2 Row (ჰორიზონტალური)

```kotlin
Row(
    modifier = Modifier.fillMaxWidth(),
    horizontalArrangement = Arrangement.SpaceBetween,    // ბოლოებში
    verticalAlignment = Alignment.CenterVertically       // ვერტიკალურად ცენტრში
) {
    Text("მარცხნივ")
    Text("მარჯვნივ")
}
```

### 2.3 Box (Stack)

```kotlin
Box(
    modifier = Modifier.fillMaxSize(),
    contentAlignment = Alignment.Center  // ყველაფერი ცენტრში
) {
    Text("ფონზე")
    Text("წინა პლანზე")
}
```

### 2.4 Card

```kotlin
Card(
    modifier = Modifier
        .fillMaxWidth()
        .padding(16.dp),
    shape = RoundedCornerShape(16.dp),
    colors = CardDefaults.cardColors(
        containerColor = Color.White
    ),
    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Card-ის შიგნით")
    }
}
```

---

## 3. 🎭 State Management

### 3.1 მარტივი State

```kotlin
@Composable
fun MyScreen() {
    // State variable
    var count by remember { mutableStateOf(0) }
    
    Column {
        Text("Count: $count")
        Button(onClick = { count++ }) {
            Text("Increment")
        }
    }
}
```

### 3.2 Boolean Toggle

```kotlin
@Composable
fun FavoriteButton() {
    var isFavorite by remember { mutableStateOf(false) }
    
    IconButton(onClick = { isFavorite = !isFavorite }) {
        Icon(
            imageVector = if (isFavorite) 
                Icons.Default.Favorite 
            else 
                Icons.Default.FavoriteBorder,
            tint = if (isFavorite) Color.Red else Color.Gray
        )
    }
}
```

### 3.3 Selection State

```kotlin
@Composable
fun SizeSelector() {
    var selectedSize by remember { mutableStateOf("M") }
    
    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        listOf("S", "M", "L").forEach { size ->
            Button(
                onClick = { selectedSize = size },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (selectedSize == size) 
                        CoffeeBrown 
                    else 
                        Color.Gray
                )
            ) {
                Text(size)
            }
        }
    }
}
```

---

## 4. 🧭 Navigation

### 4.1 Screen დამატება

**ფაილი:** `navigation/NavGraph.kt`

```kotlin
// 1. დაამატე Route
object Routes {
    const val WELCOME = "welcome"
    const val DETAIL = "detail"
    const val NEW_SCREEN = "new_screen"  // ახალი
}

// 2. დაამატე NavGraph-ში
@Composable
fun CoffeeNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.WELCOME) {
        composable(Routes.WELCOME) { WelcomeScreen(...) }
        composable(Routes.DETAIL) { DetailScreen(...) }
        
        // ახალი Screen
        composable(Routes.NEW_SCREEN) {
            NewScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
```

### 4.2 Navigation Actions

```kotlin
// გადასვლა სხვა გვერდზე
navController.navigate(Routes.DETAIL)

// უკან დაბრუნება
navController.popBackStack()

// უკან დაბრუნება კონკრეტულ გვერდამდე
navController.popBackStack(Routes.WELCOME, inclusive = false)

// ყველაფრის გასუფთავება და ახალი გვერდი
navController.navigate(Routes.DETAIL) {
    popUpTo(navController.graph.startDestinationId) { inclusive = true }
}
```

### 4.3 Parameters-ის გადაცემა

```kotlin
// Route გადაცემით
object Routes {
    const val PRODUCT_DETAIL = "product/{productId}"
    
    fun productDetailRoute(productId: String) = "product/$productId"
}

// NavGraph-ში
composable(
    route = Routes.PRODUCT_DETAIL,
    arguments = listOf(navArgument("productId") { type = NavType.StringType })
) { backStackEntry ->
    val productId = backStackEntry.arguments?.getString("productId")
    ProductDetailScreen(productId = productId)
}

// Navigation
navController.navigate(Routes.productDetailRoute("123"))
```

---

## 5. 📱 List-ები

### 5.1 LazyColumn (Vertical Scroll)

```kotlin
@Composable
fun ProductList() {
    val products = listOf("Espresso", "Cappuccino", "Latte", "Mocha")
    
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(products) { product ->
            ProductCard(name = product)
        }
    }
}
```

### 5.2 LazyRow (Horizontal Scroll)

```kotlin
@Composable
fun CategoryRow() {
    val categories = listOf("Hot", "Cold", "Dessert")
    
    LazyRow(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 16.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(categories) { category ->
            CategoryChip(text = category)
        }
    }
}
```

### 5.3 LazyVerticalGrid (Grid)

```kotlin
@Composable
fun ProductGrid() {
    val products = (1..20).map { "Product $it" }
    
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),  // 2 სვეტი
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(products) { product ->
            ProductCard(name = product)
        }
    }
}
```

---

## 6. 🎨 Styling & Modifiers

### 6.1 Padding & Spacing

```kotlin
// ყველა მხრიდან
Modifier.padding(16.dp)

// კონკრეტული მხარეები
Modifier.padding(
    top = 16.dp,
    bottom = 8.dp,
    start = 24.dp,
    end = 24.dp
)

// ჰორიზონტალური / ვერტიკალური
Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
```

### 6.2 Size

```kotlin
// კონკრეტული ზომა
Modifier.size(100.dp)
Modifier.width(200.dp)
Modifier.height(56.dp)

// სრული ზომა
Modifier.fillMaxWidth()
Modifier.fillMaxHeight()
Modifier.fillMaxSize()

// პროცენტული
Modifier.fillMaxWidth(0.8f)  // 80%
```

### 6.3 Background & Border

```kotlin
// ფერის ფონი
Modifier.background(Color.Red)

// Gradient
Modifier.background(
    Brush.verticalGradient(
        colors = listOf(Color.Blue, Color.Red)
    )
)

// Border
Modifier.border(
    width = 2.dp,
    color = Color.Black,
    shape = RoundedCornerShape(8.dp)
)
```

### 6.4 Shape & Clip

```kotlin
// მომრგვალება
Modifier.clip(RoundedCornerShape(16.dp))

// წრე
Modifier.clip(CircleShape)

// კონკრეტული კუთხეები
Modifier.clip(
    RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomStart = 0.dp,
        bottomEnd = 0.dp
    )
)
```

### 6.5 Clickable

```kotlin
// მარტივი Click
Modifier.clickable { 
    // action
}

// Click with Ripple Effect
Modifier.clickable(
    onClick = { /* action */ },
    indication = rememberRipple(),
    interactionSource = remember { MutableInteractionSource() }
)
```

---

## 7. 🎭 Animations

### 7.1 Animate State

```kotlin
@Composable
fun AnimatedBox() {
    var expanded by remember { mutableStateOf(false) }
    
    val size by animateDpAsState(
        targetValue = if (expanded) 200.dp else 100.dp
    )
    
    Box(
        modifier = Modifier
            .size(size)
            .background(Color.Blue)
            .clickable { expanded = !expanded }
    )
}
```

### 7.2 Fade In/Out

```kotlin
@Composable
fun FadeAnimation() {
    var visible by remember { mutableStateOf(true) }
    
    AnimatedVisibility(visible = visible) {
        Text("ეს ტექსტი fade-ს")
    }
    
    Button(onClick = { visible = !visible }) {
        Text("Toggle")
    }
}
```

### 7.3 Slide

```kotlin
@Composable
fun SlideAnimation() {
    var visible by remember { mutableStateOf(true) }
    
    AnimatedVisibility(
        visible = visible,
        enter = slideInHorizontally(),
        exit = slideOutHorizontally()
    ) {
        Text("მოსრიალე ტექსტი")
    }
}
```

---

## 8. 📊 Data Classes

### 8.1 Product Model

```kotlin
data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val imageUrl: String,
    val rating: Double,
    val description: String
)

// გამოყენება
@Composable
fun ProductCard(product: Product) {
    Card {
        Column {
            AsyncImage(model = product.imageUrl, contentDescription = null)
            Text(product.name)
            Text("$ ${product.price}")
            Text("⭐ ${product.rating}")
        }
    }
}
```

### 8.2 Category Model

```kotlin
data class Category(
    val id: String,
    val name: String,
    val icon: ImageVector
)

// მაგალითი
val categories = listOf(
    Category("1", "Hot Coffee", Icons.Default.LocalCafe),
    Category("2", "Cold Drinks", Icons.Default.AcUnit),
    Category("3", "Desserts", Icons.Default.Cake)
)
```

---

## 9. 🎨 ფერების სისტემა

### 9.1 Custom ფერები

**ფაილი:** `ui/theme/Color.kt`

```kotlin
// Brand Colors
val CoffeeBrown = Color(0xFFC67C4E)
val CoffeeLight = Color(0xFFEDD6C8)
val CoffeeDark = Color(0xFF8B4513)

// UI Colors
val BackgroundLight = Color(0xFFFAFAFA)
val BackgroundDark = Color(0xFF121212)
val SurfaceLight = Color(0xFFFFFFFF)
val SurfaceDark = Color(0xFF1E1E1E)

// Semantic Colors
val Success = Color(0xFF4CAF50)
val Error = Color(0xFFF44336)
val Warning = Color(0xFFFF9800)
val Info = Color(0xFF2196F3)
```

### 9.2 გამოყენება

```kotlin
Text(
    text = "ტექსტი",
    color = MaterialTheme.colorScheme.primary  // Theme-დან
)

Box(
    modifier = Modifier.background(CoffeeBrown)  // Custom
)
```

---

## 10. 🔧 გამოსადეგი ფუნქციები

### 10.1 Spacer (ცარიელი სივრცე)

```kotlin
Column {
    Text("პირველი")
    Spacer(modifier = Modifier.height(16.dp))
    Text("მეორე")
}
```

### 10.2 Divider (გამყოფი ხაზი)

```kotlin
Column {
    Text("ზემოთ")
    Divider(
        color = Color.Gray,
        thickness = 1.dp,
        modifier = Modifier.padding(vertical = 8.dp)
    )
    Text("ქვემოთ")
}
```

### 10.3 Scaffold (Template)

```kotlin
@Composable
fun MyScreen() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("სათაური") })
        },
        bottomBar = {
            BottomNavigation { /* navigation items */ }
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {}) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { paddingValues ->
        // მთავარი content
        Column(modifier = Modifier.padding(paddingValues)) {
            Text("შიგთავსი")
        }
    }
}
```

---

## 11. 🐛 Debug & Testing

### 11.1 Preview

```kotlin
@Preview(showBackground = true)
@Composable
fun MyScreenPreview() {
    CoffeeShopTheme {
        MyScreen()
    }
}

// რამდენიმე ვარიანტი
@Preview(name = "Light Mode", showBackground = true)
@Preview(name = "Dark Mode", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun PreviewBoth() {
    CoffeeShopTheme {
        MyScreen()
    }
}
```

### 11.2 Log Messages

```kotlin
import android.util.Log

// Debug log
Log.d("TAG", "Debug message")

// Error log
Log.e("TAG", "Error message")

// Info log
Log.i("TAG", "Info message")
```

---

## 12. 💡 Best Practices

### 12.1 Composable Structure

```kotlin
@Composable
fun WellStructuredScreen(
    // Parameters ზემოთ
    title: String,
    onBackClick: () -> Unit,
    // State
    viewModel: MyViewModel = viewModel()
) {
    // State variables
    val uiState by viewModel.uiState.collectAsState()
    
    // UI
    Column {
        TopBar(title = title, onBackClick = onBackClick)
        Content(data = uiState.data)
    }
}

// პატარა, reusable კომპონენტები
@Composable
private fun TopBar(title: String, onBackClick: () -> Unit) {
    // ...
}

@Composable
private fun Content(data: List<String>) {
    // ...
}
```

### 12.2 Performance Optimization

```kotlin
// გამოიყენე remember for calculations
@Composable
fun ExpensiveScreen() {
    val expensiveValue = remember {
        // complex calculation
        calculateSomething()
    }
    
    // გამოიყენე derivedStateOf
    val derivedValue = remember {
        derivedStateOf {
            expensiveValue * 2
        }
    }
}
```

---

## ✅ სწრაფი შპარგალკა

| მოქმედება | კოდი |
|-----------|------|
| ვერტიკალური განლაგება | `Column { }` |
| ჰორიზონტალური განლაგება | `Row { }` |
| Stack (ზედ-ზედ) | `Box { }` |
| ღილაკი | `Button(onClick = {}) { Text("") }` |
| ტექსტი | `Text("text")` |
| სურათი URL-დან | `AsyncImage(model = "url", ...)` |
| Icon | `Icon(Icons.Default.Name, ...)` |
| Padding | `Modifier.padding(16.dp)` |
| Background | `Modifier.background(Color.Red)` |
| Click | `Modifier.clickable { }` |
| State | `var x by remember { mutableStateOf(0) }` |
| Navigate | `navController.navigate(route)` |
| Back | `navController.popBackStack()` |
| List | `LazyColumn { items(list) { } }` |

---

**კოპირება, ჩასმა და მორგება! 🚀**

