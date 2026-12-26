# Android Versions App

A native Android application built as part of **Mobile App Development 1 (Assignment 2)** to showcase a list of historical Android version releases using a custom `RecyclerView`.

## Features Implemented

1. **RecyclerView & Layout Management:**
   - Displays a vertical list of Android versions managed by a `LinearLayoutManager`.

2. **Custom Item Layout (CardView & ConstraintLayout):**
   - Each item is enclosed in a `CardView` with rounded corners and elevation.
   - Uses `ConstraintLayout` inside the card for a responsive and flexible item layout.
   - Displays logo, code name, and version number for each Android release.

3. **Data Model & Custom Adapter:**
   - `AndroidVersion` class representing each version (`imageResId`, `codeName`, `version`).
   - `AndroidVersionAdapter` to bind data efficiently to the custom item views.

4. **Item Click Handling:**
   - Displays a `Toast` message showing the selected Android version and code name (e.g., *"You selected: Lollipop (5.0 – 5.1.1)"*).

5. **Alternate Row Background Colors:**
   - Alternates background colors for even and odd rows to enhance readability.

6. **Dynamic Sorting:**
   - Includes a **Sort** button in the top action bar to toggle between sorting the list alphabetically by Code Name and restoring the original release order.

## Project Structure

```text
com.example.androidversionsapp
├── AndroidVersion.java        # Data model class
├── AndroidVersionAdapter.java # Custom RecyclerView adapter & ViewHolder
└── MainActivity.java          # Main Activity initializing RecyclerView & logic
```

## Android Versions Included

- Donut (1.6)
- Éclair (2.0 – 2.1)
- Froyo (2.2 – 2.2.3)
- Gingerbread (2.3 – 2.3.7)
- Honeycomb (3.0 – 3.2.6)
- Ice Cream Sandwich (4.0 – 4.0.4)
- Jelly Bean (4.1 – 4.3.1)
- KitKat (4.4 – 4.4.4)
- Lollipop (5.0 – 5.1.1)
- Marshmallow (6.0 – 6.0.1)
- Nougat (7.0 – 7.1.2)
- Oreo (8.0 – 8.1)

## How to Run

1. Open the project in **Android Studio**.
2. Sync the project with Gradle files.
3. Run on an Android Emulator or connected device running Android 7.0 (API 24) or higher.
