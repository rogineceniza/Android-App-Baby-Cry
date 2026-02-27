# Mobile Application for Cry Signal Acquisition and Annotation

## 1. Project Overview
This mobile application is a specialized tool developed for infant cry research, designed to facilitate the large-scale acquisition, annotation, and centralized storage of infant vocalizations in naturalistic environments. The primary objective is to bridge the gap between laboratory-collected data and real-world acoustic environments by providing caregivers with a high-fidelity, automated recording platform.

The system serves as an end-to-end pipeline: it monitors audio in real-time, detects cry events through spectral analysis, allows for immediate ground-truth annotation by the user, and automatically synchronizes the data to a secure cloud repository for subsequent machine learning model development.

## 2. System Architecture
The application is engineered using the **Model-View-ViewModel (MVVM)** architectural pattern, ensuring a modular and testable codebase.

*   **Presentation Layer:** Developed using Kotlin and Android Jetpack Components (`Activities`, `Fragments`, `LiveData`).
*   **Business Logic Layer:** The `ViewModel` manages UI state and orchestrates the recording lifecycle.
*   **Data Layer:** Uses the **Repository Pattern** to abstract data sources. Local persistence is handled by **Room Database**, while remote synchronization is managed via the **Google Drive API**.
*   **Dependency Injection:** Implemented through **Hilt (Dagger)** for robust dependency management and easier testing.

## 3. Data Acquisition and Signal Processing
To ensure the collected audio is suitable for high-resolution acoustic analysis, the system implements a sophisticated signal acquisition pipeline.

### 3.1. Audio Specifications
The recording module is tuned to the specific acoustic characteristics of infant cries:
*   **Sampling Rate:** 16,000 Hz (Standard for speech and neonatal vocalization analysis).
*   **Bit Depth:** 16-bit Linear PCM (ensuring high dynamic range).
*   **Channel:** Mono (optimized for single-mic smartphone input).
*   **Format:** Uncompressed WAV, managed by a custom `WavWriter` that ensures file integrity even in the event of app interruption.

### 3.2. Real-time Event Detection Engine
To conserve battery and storage, the app does not record continuously. Instead, it runs a low-latency detection algorithm in the background:

1.  **Adaptive Noise Floor Calibration:** Upon startup, the system establishes a 3-second baseline of ambient noise. It uses an **Exponential Moving Average (EMA)** to adaptively track fluctuations in the noise floor, ensuring detection remains sensitive in both quiet and moderately noisy rooms.
2.  **Energy Thresholding:** The system calculates the **Root Mean Square (RMS)** energy of 30ms audio frames. A cry "candidate" is triggered when the energy exceeds the adaptive noise floor by a factor of 8.0.
3.  **Frequency Sensitivity (Spectral Ratio):** To distinguish infant cries from other impulsive noises (like a dropping object), the system performs a simplified **Discrete Fourier Transform (DFT)**. It calculates the energy ratio within the **300 Hz – 2000 Hz** band, which corresponds to the fundamental frequency and first formants of most infant cries. A detection is only confirmed if at least 35% of the signal energy resides within this target frequency range.
4.  **Circular Pre-buffering:** The app maintains a **2-second circular audio buffer** in RAM. When a cry is confirmed, this pre-buffer is prepended to the recording. This ensures the "onset" or first second of the cry—which contains critical diagnostic features—is never missed.

## 4. Cloud Integration (Google Drive)
A cornerstone of the research utility is the automated, secure data synchronization module.

### 4.1. Secure Authentication
The app integrates with **Google Sign-In** and **OAuth 2.0**, granting the app restricted access to the user's Google Drive. This eliminates the need for manual file transfers and ensures data privacy.

### 4.2. Automated Folder Management
Upon the first successful login, the `GoogleDriveHelper` automatically initializes a centralized research directory named **"BabyCry_Research"**. The system handles folder hierarchy creation, ensuring that recordings from different devices or time periods are organized systematically without user intervention.

### 4.3. Background Synchronization via WorkManager
Data uploading is handled as an asynchronous background task using the **Android WorkManager API**:
*   **Reliability:** In cases of poor network connectivity, the system uses an **Exponential Backoff** strategy to retry uploads until they succeed.
*   **Efficiency:** Uploads are configured with **Network Constraints**, meaning they typically only execute when the device is connected to an unmetered network (Wi-Fi) to save the user's mobile data.
*   **Metadata Pairing:** Along with the WAV audio, the system uploads a paired **JSON metadata** file containing the device ID, timestamp, and user annotations, ensuring the dataset is fully structured upon arrival in the cloud.

## 5. User-Guided Annotation
Immediately following a detected event, the application prompts the caregiver via a non-intrusive notification to label the cry. The **Annotation Module** allows users to categorize the cry (e.g., *Hunger, Pain, Sleepiness, Discomfort*). This label is stored in the local Room database and later appended to the cloud-synced metadata, providing the "ground truth" labels necessary for training supervised classification models.
