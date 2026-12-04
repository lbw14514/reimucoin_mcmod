# 第二部分 开发者

面向修改代码与自行构建的开发者 普通使用者请看 README.md

## 构建

在项目根目录执行

```bat
.\gradlew.bat build
```

Linux 与 macOS 使用

```bash
./gradlew build
```

构建完成后 模组文件位于

```text
build/libs/
```

清理构建输出

```bat
.\gradlew.bat clean
```

## 开发运行

启动客户端开发环境

```bat
.\gradlew.bat runClient
```

启动服务端开发环境

```bat
.\gradlew.bat runServer
```

## 测试

```bat
.\gradlew.bat test
```

分档逻辑位于 `CoinSwordTier` 纯函数类 单元测试见 `src/test` 下的 `CoinSwordTierTest`

## 项目结构

```text
src/main/java/                        Java 源代码
src/main/resources/                   模组元数据和资源
src/main/resources/assets/rumemoney/  语言 模型和纹理
src/test/java/                        单元测试
build.gradle                          Gradle 构建配置
settings.gradle                       Gradle 项目配置
gradlew                               通用 Gradle Wrapper 脚本
gradlew.bat                           Windows Gradle Wrapper 脚本
```

## 许可

MIT 详见 LICENSE 作者 雾雨卢本伟 贡献者 Lonmo
