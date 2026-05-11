from TTS.api import TTS

# Pick a small, fast model (Tacotron2 DDC is a good balance)
model_name = "tts_models/en/ljspeech/tacotron2-DDC"

# Load the model
tts = TTS(model_name=model_name, progress_bar=False, gpu=False)

# Generate speech and save to a file
text = "In a world where technology evolves every day, the way we communicate is changing faster than ever. From handwritten letters to instant voice messages, each innovation brings us closer together. Today, with just a few lines of code, we can teach a computer to speak in a human-like voice, making conversations between people and machines more natural than ever before"
tts.tts_to_file(text=text, file_path="./example/ttsoutput/output2.wav")

print("over")