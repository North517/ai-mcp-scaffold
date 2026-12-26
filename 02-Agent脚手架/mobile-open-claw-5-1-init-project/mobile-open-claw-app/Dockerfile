# 基础镜像，镜像库；https://github.com/fuzhengwei/docker-image-pusher
FROM registry.cn-hangzhou.aliyuncs.com/xfg-studio/openjdk:17-jdk-slim

# 作者
MAINTAINER xiaofuge

# 配置
ENV PARAMS=""

# 时区
ENV TZ=PRC
RUN ln -snf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

# 添加应用
ADD target/mobile-open-claw-app.jar /mobile-open-claw-app.jar

ENTRYPOINT ["sh","-c","java -jar $JAVA_OPTS /mobile-open-claw-app.jar $PARAMS"]