# Breast Cancer Prediction

![Python](https://img.shields.io/badge/Python-3776AB?style=for-the-badge&logo=python&logoColor=white)
![TensorFlow](https://img.shields.io/badge/TensorFlow-FF6F00?style=for-the-badge&logo=tensorflow&logoColor=white)
![FastAPI](https://img.shields.io/badge/FastAPI-009688?style=for-the-badge&logo=fastapi&logoColor=white)
![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-2496ED?style=for-the-badge&logo=docker&logoColor=white)

## Overview

An academic deep learning project for binary classification
of breast ultrasound images using a Convolutional Neural
Network (CNN), integrated with a REST API and a native
Android application.

The system processes ultrasound images and returns
a predicted class and model confidence score.

## System Architecture

```mermaid
flowchart LR
    A[Android App] --> B[FastAPI REST API]
    B --> C[Image Preprocessing]
    C --> D[CNN Model]
    D --> E[Prediction]
    E --> A
    F[Hugging Face Model] --> D
```

## Features

- Binary ultrasound image classification.
- Image resizing, grayscale conversion and normalization.
- CNN training with data augmentation.
- Model evaluation using classification metrics.
- REST API for model inference.
- Native Android application.
- Docker-based API deployment.

## Technologies

| Component | Technologies |
|---|---|
| Machine Learning | Python, TensorFlow, Keras |
| Data Processing | NumPy, Pillow |
| Model Evaluation | Scikit-learn, Matplotlib |
| Backend | FastAPI, Uvicorn |
| Mobile | Kotlin, Jetpack Compose, Retrofit |
| Deployment | Docker, Hugging Face |
| Training | Google Colab |

## Model Results

| Metric | Result |
|---|---|
| Training images | 8,116 |
| Validation images | 900 |
| Validation accuracy | 93.11% |
| Input resolution | 224 x 224 |
| Classification | Binary |

The accuracy is taken from the saved notebook evaluation
and does not represent independent clinical validation.

## Project Structure

```text
breast-cancer-prediction-ml/
├── android-app/
├── api/
├── notebooks/
├── .gitignore
└── README.md
```

## Getting Started

### REST API

```bash
cd api
pip install -r requirements.txt
python app.py
```

The API uses a model hosted on Hugging Face.
The service requires access to that model repository.

API documentation is available locally at:

http://localhost:7860/docs

### Android Application

1. Open the android-app directory in Android Studio.
2. Synchronize Gradle dependencies.
3. Configure the API endpoint if necessary.
4. Run the application on an emulator or Android device.

### Model Training

Open notebooks/Modelo_ML_V2.ipynb in Google Colab
and configure the dataset paths before training.

## Resources

- [Dataset](https://www.kaggle.com/datasets/vuppalaadithyasairam/ultrasound-breast-images-for-breast-cancer)
- [Trained Model](https://huggingface.co/GianMarco1103/Breast_Cancer_Model)

## Contributors

- Gian Marco Mejia Torres
- Jeampier Sebastian Garcia Ramirez
- Luis Miguel Santiago Caraza
- Jose Daniel Mayhuasca Perez

## Disclaimer

This project is intended for educational and research
purposes only. It is not a clinically validated medical
device and must not be used for medical diagnosis.