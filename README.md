# Home Town Geates (Android)

Android Jetpack Compose application for **HOME TOWN GEATES**, featuring a smartphone and accessories marketplace, interactive product filtering and sorting, shopping cart management, phone repair service booking, and customer account screens.

## Features

- **Product Storefront**: Clean white and emerald-teal marketplace layout with live product search, category/price/color/rating filters (adaptive sidebar on wide screens and bottom sheet on phones), sorting (Ratings, Price Low-to-High, Price High-to-Low), wishlist toggles, and Add to Cart actions.
- **Shopping Cart**: Live cart item counter badge, itemized cart list with UGX pricing, item removal, and order summary with checkout placeholder notice.
- **Phone Repair Services & Booking**: Six repair service categories (Screen, Battery, Camera, Speaker, Charging Port, Water Damage) linked to a full repair booking form with brand/repair-type dropdowns and validation.
- **Customer Account Flows**: Login, Registration, Forgot Password, and Reset Password screens with local validation and password visibility toggles.

## Architecture & Tech Stack

- **Language & UI**: Kotlin, Jetpack Compose, Material Design 3
- **Navigation**: Navigation Compose with `@Serializable` type-safe routes and adaptive `NavigationBar` / `NavigationRail`
- **State Management**: `StoreViewModel` with `StateFlow` and `collectAsStateWithLifecycle`
- **Build System**: Gradle (Kotlin DSL), Android SDK 36
