FROM jenkins/jenkins:lts-jdk21

USER root

# Install Docker CLI only
RUN apt-get update && \
    apt-get install -y --no-install-recommends docker-cli && \
    rm -rf /var/lib/apt/lists/*

USER jenkins