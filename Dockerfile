FROM ubuntu:latest
LABEL authors="kilbas"

ENTRYPOINT ["top", "-b"]