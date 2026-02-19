# Mobile Application for Cry Signal Acquisition and Annotation

## 3.1. System Architecture
The mobile application is engineered following the **Model-View-ViewModel (MVVM)** architectural pattern, a robust design paradigm that enforces a clear separation of concerns between the user interface (UI) and the underlying business logic. This modular architecture is critical for ensuring the scalability, testability, and maintainability of the codebase throughout the research lifecycle.

### 3.1.1. Architectural Layers
The system is stratified into three distinct layers:
1.  **Presentation Layer (UI):** Comprising `Activity` and `Fragment` classes (e.g., `MonitorFragment`, `AnnotationActivity`), this layer is responsible solely for rendering the interface and capturing user interactions. It observes data exposed by the ViewModel using `LiveData` or `StateFlow`, ensuring the UI reacts automatically to state changes without direct coupling to data sources.
2.  **Domain/Business Logic Layer (ViewModel):** The `ViewModel` acts as an intermediary, processing user actions and orchestrating data flow. It survives configuration changes (such as screen rotations) and manages the scope of asynchronous operations using Kotlin Coroutines.
3.  **Data Layer (Repository Pattern):** The `RecordingRepository` serves as the single source of truth, abstracting the underlying data sources. It coordinates data transactions between the local persistent storage (Room Database) and the remote cloud service (Google Drive), providing a clean API to the rest of the application.

Dependency injection is managed via **Hilt (Dagger)**, which automatically constructs and injects dependencies, reducing boilerplate code and facilitating unit testing by allowing mock objects to be easily substituted during validation.

## 3.2. Data Acquisition Module
The audio acquisition module is configured to capture high-fidelity signals optimized for speech and cry analysis:
*   **Sampling Rate:** 16,000 Hz, preserving spectral content up to 8 kHz, which covers the fundamental frequency (F0) and essential formants of infant vocalisations.
*   **Bit Depth:** 16-bit Pulse Code Modulation (PCM) for adequate dynamic range.
*   **Format:** Uncompressed WAV (Waveform Audio File Format) to avoid compression artifacts that could degrade feature extraction quality.

A custom `WavWriter` component manages the raw PCM data stream, implementing a crash-recovery mechanism that can retrospectively repair corrupt file headers in the event of unexpected system termination.

## 3.3. Real-time Event Detection Algorithm
To enable continuous, battery-efficient monitoring without localized storage saturation, the application utilizes a custom event-detection algorithm.
*   **Adaptive Noise Calibration:** Upon initialization, the system samples the ambient acoustic environment for 3 seconds to establish a dynamic noise floor baseline.
*   **Circular Buffering:** A 2-second circular buffer continuously retains the most recent audio frames. When a cry event is triggered, this pre-buffer is instantly committed to the recording, ensuring the critical onset of the cry—often containing diagnostic discriminative features—is captured.
*   **Spectral Validation:** The detection logic incorporates a simplified spectral energy check, verifying that significant signal energy exists within the **300 Hz – 2000 Hz** band, thereby distinguishing genuine cries from non-target impulsive noise sources (e.g., object drops, door slams).

## 3.4. Cloud Integration and Synchronization
A critical component of the system is the robust, automated synchronization of collected data to a centralized cloud repository. This is achieved through a custom integration with the **Google Drive API**.

### 3.4.1. Authentication and Security
The application leverages **Google Sign-In** for secure user authentication, obtaining OAuth 2.0 credentials to authorize API requests. This ensures that all data transmission occurs over encrypted HTTPS channels, maintaining the privacy and security of sensitive audio data in compliance with data protection standards.

### 3.4.2. Asynchronous Parsing and Upload
To prevent network operations from blocking the main application thread or draining battery during poor connectivity, file uploads are managed by Android's **WorkManager** API. The `UploadWorker` class encapsulates the upload logic, providing several key reliability features:
*   **Deferred Execution:** Uploads are queued and executed only when unmetered network conditions (Wi-Fi) are met, preventing unintended mobile data usage.
*   **Exponential Backoff:** In the event of a transmission failure (e.g., transient network loss), the system automatically schedules retries with exponentially increasing delays, ensuring eventual consistency without overwhelming the network or device resources.
*   **Drive Helper Interface:** A dedicated `GoogleDriveHelper` class manages the low-level interactions with the Drive REST API, handling MIME type resolution, folder hierarchy creation (automatically organizing files by device ID or date), and metadata tagging.

## 3.5. User Interface and Annotation
The application features a specialized `AnnotationFragment` for in-situ data labeling. Immediately following a cry event, caregivers are notified to label the recording. This ground-truth labeling process attaches metadata (e.g., *Hunger, Pain, Discomfort*) directly to the recording's database entry, creating a richly annotated dataset essential for the subsequent training of supervised machine learning models.
