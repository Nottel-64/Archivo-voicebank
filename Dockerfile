FROM mysql:8.4

ENV MYSQL_ROOT_PASSWORD=VeemoLives13
ENV MYSQL_DATABASE=voicebank
ENV MYSQL_USER=voicebank_user
ENV MYSQL_PASSWORD=VeemoLives13

COPY docker/init.sql /docker-entrypoint-initdb.d/init.sql

EXPOSE 3306