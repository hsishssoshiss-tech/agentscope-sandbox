FROM python:3.11-slim

RUN pip install --no-cache-dir \
    numpy pandas matplotlib requests

RUN mkdir -p /workspace

RUN useradd -m sandbox
USER sandbox

WORKDIR /workspace

CMD ["python3"]
