from fastapi import FastAPI
from pydantic import BaseModel
import random

app = FastAPI(title="Arogya AI Service")

class PredictionRequest(BaseModel):
    hospital_id: str
    department: str = None
    current_load: int

class PredictionResponse(BaseModel):
    prediction: str
    confidence: int
    factors: list
    recommendation: str

@app.post("/predict/queue-wait", response_model=PredictionResponse)
async def predict_queue_wait(req: PredictionRequest):
    wait_time = req.current_load * 5 + random.randint(5, 15)
    return {
        "prediction": f"{wait_time} minutes",
        "confidence": 92,
        "factors": ["High patient influx", "2 doctors on break"],
        "recommendation": "Redistribute non-emergency cases to GTB Hospital"
    }

@app.post("/predict/bed-demand", response_model=PredictionResponse)
async def predict_bed_demand(req: PredictionRequest):
    return {
        "prediction": "High Demand Expected",
        "confidence": 88,
        "factors": ["Seasonal fever spike", "Low discharge rate today"],
        "recommendation": "Prepare emergency reserve beds in Ward 4"
    }

if __name__ == "__main__":
    import uvicorn
    uvicorn.run(app, host="0.0.0.0", port=8000)
