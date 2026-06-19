# Osmos Ad SDK Demo

A demo Android application integrating Osmos Ad SDK with banner ad rendering,
impression tracking, click tracking, retry handling and error handling.

---

## Features

- Banner Ad Loading
- Banner Rendering using Jetpack Compose
- Impression Tracking
- Click Tracking
- 50% Visibility Detection
- Retry Mechanism for Failed Ad Fetching
- Loading State Handling
- Error Handling with Fallback UI
- Duplicate Request Prevention
- Lifecycle & Screen Rotation Handling
- SDK Event Logging

---

# Tech Stack

- Kotlin
- Jetpack Compose
- MVVM Architecture
- Clean Architecture
- Hilt Dependency Injection
- Kotlin Coroutines
- StateFlow
- Osmos SDK

---

# Setup Steps

## Clone Repository

```bash
git clone <repository-url>
```

Open the project in Android Studio.

Recommended:

- Android Studio Ladybug or above
- Gradle 8+

---

## Configure SDK

Update SDK configuration:

```
SdkConfig.kt
```

Add required values:

```kotlin
CLIENT_ID
DISPLAY_HOST
PRODUCT_HOST
```

---

## Build Project

Sync Gradle dependencies.

Run:

```
Build > Make Project
```

---

## Run Demo

Connect Android device/emulator.

Run:

```
Run > Run App
```

---

# How Ad Fetching Works

Ad fetching flow:

```
UI
 |
ViewModel
 |
GetAdsUseCase
 |
AdRepository
 |
RemoteDataSource
 |
Osmos SDK / API
```

When user clicks "Load Ad":

1. Loading state is displayed.
2. Ad request is triggered.
3. Response is validated.
4. Banner data is updated in UI state.
5. Banner is rendered.

If no valid ad is available:

```
Ad not available
```

fallback UI is displayed.

---

# Impression Tracking Logic

Impression is fired when banner visibility reaches 50%.

Logic:

```
Visible Height / Total Height >= 50%
```

Implementation:

```
Banner Render
      |
VisibilityTracker
      |
50% Visible?
      |
Yes
      |
Register Impression Event
```

A reusable visibility helper is used to calculate visibility.

Impression is fired only once per banner view.

---

# Click Tracking

On banner click:

1. Click event is sent to Osmos SDK.
2. Destination URL is opened.

Flow:

```
User Clicks Banner
        |
        |
Register Click Event
        |
        |
Open Destination URL
```

Click handling includes:

- SDK click tracking
- URL validation
- Crash prevention

---

# Architecture Explanation

Project follows Clean Architecture + MVVM.

Folder structure:

```
Presentation
      |
      ViewModel
      |
Domain
      |
      UseCases
      |
Data
      |
      Repository
      |
Remote DataSource
```

## Presentation Layer

Contains:

- Compose UI
- ViewModel
- UI State management


## Domain Layer

Contains:

- Repository interfaces
- UseCases

Contains business logic independent of Android framework.


## Data Layer

Contains:

- SDK/API integration
- Repository implementation


## Core Layer

Contains:

- SDK Manager
- Logger
- Utility classes

---

# Error Handling

Handled cases:

## SDK Initialization Failure

SDK initialization is wrapped with exception handling.

Application avoids crashing if SDK initialization fails.

---

## No Ads Response

If response contains no ads:

```
Ad not available
```

is displayed.

---

## Network Error

Network exceptions are handled using try/catch.

Fallback UI is shown instead of crashing.

---

## Invalid Data

Ad validation checks:

- Image URL
- UCLID
- Required fields

Invalid ads are ignored.

---

# Retry Mechanism

If ad fetching fails, retry is performed.

Flow:

```
Request Failed

Retry 1

Retry 2

Retry 3

Show Fallback UI
```

Maximum retry count is limited to prevent infinite requests.

---

# Logging Layer

A reusable logging layer is implemented:

```
AdLogger
```

Tracks:

- SDK Initialized
- Ad Loaded
- Ad Failed
- Impression Fired
- Click Fired


Example Logcat:

```
AdSDK: SDK Initialized
AdSDK: Ad Loaded
AdSDK: Impression Fired
AdSDK: Click Fired
```

---

# UX Optimizations

Implemented:

- Loading indicator while fetching ads
- Duplicate request prevention
- ViewModel lifecycle handling
- Screen rotation support
- State preservation

---

# Assumptions

- Ad response contains required banner information.
- Destination URL can be missing and is validated before opening.
- Impression is counted after 50% visibility.
- One impression is counted per banner view.
- SDK events are asynchronous.

---

# Challenges Faced

## SDK Integration

Understanding SDK event APIs and integrating them with repository layer.

## Visibility Tracking

Implementing accurate 50% visibility calculation.

## Lifecycle Handling

Maintaining state during:

- Activity recreation
- Screen rotation

## Error Handling

Handling:

- Empty response
- Missing fields
- Network failure
- SDK failures

---

# Demo Flow

```
Launch App

      |

Click Load Ad

      |

Fetch Advertisement

      |

Render Banner

      |

+----------------+

|                |

v                v

50% Visible     User Click

|                |

Impression       Click Event

|                |

Logcat          Open URL
```

---

# License

Demo project created for assignment purpose.
