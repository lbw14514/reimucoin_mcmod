灵梦货币 基于 NeoForge 的 Minecraft 1.21.1 简单货币模组 作者 雾雨卢本伟 非东方 Project 官方作品 与版权方无关 模组内贴图为项目自制或已获作者授权

# 获得物品

```mcfunction
/give @p rumemoney:reimu_coin
/give @p rumemoney:mu_coin_sword
/give @p rumemoney:enchanted_reimu
```

# 灵梦货币

一个基于 NeoForge 的 Minecraft 1.21.1 简单货币模组。

## 当前功能

- 添加物品「灵梦币」(`rumemoney:reimu_coin`)，最大堆叠数量为 64
- 添加彩蛋武器「梦币之剑」(`rumemoney:mu_coin_sword`)
  - 成长型神剑，随击杀数进化：初始伤害 8.9，击杀 100 只生物升至 18.9，击杀 1000 只升至 89
  - 自带掠夺 III、火焰附加 II、耐久 X、横扫之刃 VIII
  - 耐久高达 8989，红色名字 + 淡红 lore 记录当前阶段与击杀数
- 添加彩蛋食物「可食用附魔灵梦」(`rumemoney:enchanted_reimu`)
  - 吃下后获得再生、抗性、火焰抗性、吸收效果，持续 89 分钟
  - 饱食度与牛排相同，饱和度与金胡萝卜相同，带附魔光效
- 所有物品都已放入对应的创造模式分类，方便查找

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
src/main/resources/assets/rumemoney/  语言、模型和纹理
build.gradle                      Gradle 构建配置
settings.gradle                   Gradle 项目配置
gradlew.bat                       Windows Gradle Wrapper
```

