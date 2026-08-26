贴图随便找的 如果有问题的话来联系我（x

# 获得物品

/give @p reimu_coin

# 灵梦货币

一个基于 NeoForge 的 Minecraft 1.21.1 简单货币模组。

## 当前功能

- 添加物品「灵梦币」(`money:reimu_coin`)
- 最大堆叠数量为 64
- 提供中文物品名称和基础物品模型、纹理资源

## 环境要求

- Minecraft 1.21.1
- NeoForge 21.1+ 
- Java 21

## 构建

在项目根目录执行：

```bat
.\gradlew.bat build
```

构建完成后，模组文件位于：

```text
build\libs\
```

清理构建输出：

```bat
.\gradlew.bat clean
```

## 开发运行

启动客户端开发环境：

```bat
.\gradlew.bat runClient
```

启动服务端开发环境：

```bat
.\gradlew.bat runServer
```

## 项目结构

```text
src/main/java/                    Java 源代码
src/main/resources/               模组元数据和资源
src/main/resources/assets/money/  语言、模型和纹理
build.gradle                      Gradle 构建配置
settings.gradle                   Gradle 项目配置
gradlew.bat                       Windows Gradle Wrapper
```

