FROM bluenviron/mediamtx:latest

# Copy entrypoint and config template
COPY entrypoint.sh /entrypoint.sh
COPY mediamtx.template.yml /mediamtx.template.yml

RUN chmod +x /entrypoint.sh

# Expose only media ports (metadata; actual exposure controlled by runtime)
EXPOSE 8888 8889

ENTRYPOINT ["/entrypoint.sh"]

