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

测试覆盖四种钱币独立增减 互不换算 单币种溢出 账号清理 数字格式化

## 结构

 - `src/main/java/awa/botbotserver/reimumoney/bank/` 四币独立账户 银行菜单 界面与命令
- `src/main/java/awa/botbotserver/reimumoney/atm/` 自动柜员机方块
 - `src/main/resources/assets/rumemoney/` 中英文文本 模型 贴图资源
- `src/main/resources/data/rumemoney/loot_table/` 被挖掘后的方块掉落
- `src/test/java/` 单元测试

## 账户实现

余额以 UUID 为键保存在主世界的 SavedData 对象 `rumemoney:bank` 中 每个玩家有 gold copper iron aluminum 四个独立长整型余额 金 铜 铁 铝之间不做任何换算 文件位于世界存档的 `data/rumemoney/bank.dat` 打开界面只读 四个长整型通过八个整型数据槽同步

26.1.2 的 SavedData 改为 Codec 持久化 本分支不自动读取 1.21.1 的 `data/rumemoney_bank.dat` 也不把上一版单一余额数据折算成四色余额

命令 `/rumemoney add|remove <玩家> <gold|copper|iron|aluminum> <数量>` 由服务端按币种修改对应独立余额 数量为该币种枚数 根命令要求权限等级 2

银行界面背景保持 `textures/gui/bank.png` 不动 尺寸 256×180

四色钱币图标位于 `textures/gui/coins/` 为 128×128 透明底 界面按 32×32 绘制为 2×2 卡片 对应金 铜 铁 铝四种面额 绘制时传完整源尺寸避免只取左上角

ATM 使用 `textures/block/atm_front.png` `atm_side.png` `atm_top.png` `atm_back.png` 四张 256×256 贴图 世界模型 `models/block/atm_lower.json` 与 `atm_upper.json` 各占一整格 宽 16 高 16 深 16 上下拼成宽 1 高 2 的柜体 正面 背面 侧面按上下半区使用 UV 拼合 顶部用 `atm_top.png` 最底用 `atm_base.png` 封底 模型铺满完整方块轮廓 不再有伸出底座或底部空隙 `models/block/atm.json` 只给物品栏图标使用

26.1.2 的物品显示需要 `assets/rumemoney/items/` 下的物品模型定义 `reimu_coin.json` 和 `atm.json` 分别指向 `models/item/` 模型 只有旧版模型文件会显示紫黑缺失贴图

ATM 方块带 `half=lower` 与 `half=upper` 状态 放置时生成上半 任一半被破坏时只掉一个物品 上半掉落由 `AtmBlock.playerWillDestroy` 补发 战利品表只在下半状态产出

## 许可

MIT 详见 LICENSE 作者 宇佐煎香鱼 贡献者 Lonmo
