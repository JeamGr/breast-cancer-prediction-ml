# Imagen base
FROM python:3.10-slim

# Crear directorio
WORKDIR /app

# Instalar dependencias del sistema
RUN apt-get update && apt-get install -y \
    git \
    ffmpeg \
    libsm6 \
    libxext6 \
    libgl1 \
    && rm -rf /var/lib/apt/lists/*

# Copiar requirements
COPY requirements.txt .

# Instalar librerías Python
RUN pip install --no-cache-dir -r requirements.txt

# Copiar app
COPY . .

# Puerto para el Space
EXPOSE 7860

# Ejecutar app.py
CMD ["python", "app.py"]
