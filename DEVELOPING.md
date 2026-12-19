# 第二部分 开发者

面向修改代码与自行构建的开发者 普通使用者请看 README.md

## 环境

- Minecraft 26.1.2
- NeoForge 26.1.2.130
- Java 25
- Gradle 9.2.1 由仓库内包装器提供

## 构建

Windows

```bat
.\gradlew.bat build --console=plain --no-daemon
```

Linux 与 macOS 使用 `./gradlew build --console=plain --no-daemon` 产物位于 `build/libs/`

## 测试

```bat
.\gradlew.bat test --console=plain --no-daemon
```

测试覆盖面额拆分 数字格式化 玩家余额增减 溢出与存档往返

## 结构

- `src/main/java/awa/botbotserver/reimumoney/bank/` 数字账户 币值换算 银行菜单 界面与命令
- `src/main/java/awa/botbotserver/reimumoney/atm/` 自动柜员机方块
- `src/main/resources/assets/rumemoney/` 中英文文本 模型 占位贴图
- `src/main/resources/data/rumemoney/loot_table/` 被挖掘后的方块掉落
- `src/test/java/` 单元测试

## 账户实现

余额以 UUID 为键保存在主世界的 SavedData 对象 `rumemoney:bank` 中 使用数据编解码器持久化 文件位于世界存档的 `data/rumemoney/bank.dat` 打开界面只读 数据通过两个整形槽同步完整长整形

26.1.2 的 SavedData 改为 Codec 持久化 本分支不自动读取 1.21.1 的 `data/rumemoney_bank.dat` 旧余额文件

命令 `/rumemoney add|remove <玩家> <金额>` 由服务端修改余额 金额单位为铝梦币 根命令要求权限等级 2

ATM 与界面贴图均为占位资源 路径 `textures/block/atm_*.png` 和 `textures/gui/bank.png` 替换时要保持文件名与尺寸 界面背景为 256×180

## 许可

MIT 详见 LICENSE 作者 宇佐煎香鱼 贡献者 Lonmo
