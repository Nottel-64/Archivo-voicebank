FROM ubuntu:latest
LABEL authors="natto"

ENTRYPOINT ["top", "-b"]