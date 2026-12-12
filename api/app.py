from fastapi import FastAPI, File, UploadFile
from fastapi.responses import JSONResponse
from huggingface_hub import hf_hub_download
from keras.models import load_model
import numpy as np
from PIL import Image
import io
import uvicorn
import base64

app = FastAPI()

# =========================
# Descargar modelo desde HF
# =========================
print("Loading model from HuggingFace...")

model_path = hf_hub_download(
    repo_id="GianMarco1103/Breast_Cancer_Model",
    filename="breast_ultrasound_model.keras"
)

model = load_model(model_path)
print("Model loaded successfully.")


# =========================
# Preprocesamiento
# =========================
def preprocess(image_bytes):
    img = Image.open(io.BytesIO(image_bytes)).convert("L")
    img = img.resize((224, 224))

    img = np.array(img) / 255.0
    img = np.expand_dims(img, -1)
    img = np.expand_dims(img, 0)

    return img


@app.get("/")
def home():
    return {"status": "OK", "message": "Breast Cancer Detection API is running!"}


@app.post("/predict")
async def predict(file: UploadFile = File(...)):

    image_bytes = await file.read()
    
    # 1. Procesamiento de Imagen (PIL)
    # Convertir a escala de grises (L) y redimensionar
    pil_img = Image.open(io.BytesIO(image_bytes)).convert("L")
    pil_img = pil_img.resize((224, 224))
    
    # 2. Generar Base64 de la imagen procesada
    buffered = io.BytesIO()
    pil_img.save(buffered, format="PNG")
    img_base64 = base64.b64encode(buffered.getvalue()).decode("utf-8")
    
    # 3. Preparar array para el modelo (Normalización)
    img_arr = np.array(pil_img) / 255.0
    img_arr = np.expand_dims(img_arr, -1)
    img_arr = np.expand_dims(img_arr, 0)
    
    # 4. Predicción
    pred_raw = float(model.predict(img_arr)[0][0])
    
    # Lógica para determinar etiqueta y porcentaje de confianza
    if pred_raw > 0.5:
        result = "Maligno"
        confidence_value = pred_raw
    else:
        result = "Benigno"
        confidence_value = 1 - pred_raw
        
    confidence_str = f"{confidence_value * 100:.2f}%"

    return JSONResponse({
        "prediction": result,
        "confidence": confidence_str,
        "processed_image_base64": f"data:image/png;base64,{img_base64}"
    })

if __name__ == "__main__":
    uvicorn.run("app:app", host="0.0.0.0", port=7860)
