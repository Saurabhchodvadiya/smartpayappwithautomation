FROM jenkins/jenkins:lts-jdk21

USER root

# 1. Install prerequisites safely
RUN apt-get update && \
    apt-get install -y ca-certificates curl gnupg && \
    rm -rf /var/lib/apt/lists/*

# 2. Set up the Docker GPG keyring directory and add the key
RUN mkdir -p /etc/apt/keyrings && \
    curl -fsSL https://download.docker.com/linux/debian/gpg | gpg --dearmor -o /etc/apt/keyrings/docker.gpg

# 3. Add the stable repository explicitly (Hardcoding 'bookworm' to bypass lsb_release)
RUN echo "deb [arch=$(dpkg --print-architecture) signed-by=/etc/apt/keyrings/docker.gpg] https://download.docker.com/linux/debian bookworm stable" > /etc/apt/sources.list.d/docker.list

# 4. Update index and install ONLY the required Docker CLI client
RUN apt-get update && \
    apt-get install -y docker-ce-cli && \
    apt-get clean && \
    rm -rf /var/lib/apt/lists/*