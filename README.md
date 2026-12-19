# 第一部分 普通使用者

灵梦农村商业银行 基于 NeoForge 的 Minecraft 26.1.2 数字钱币模组

> 免责声明 本模组为非官方同人作品 非东方 Project 官方作品 与版权方无关联 模组内贴图版权归原作者所有 如有侵权请联系作者删除

作者 宇佐煎香鱼
贡献者 Lonmo
许可 MIT 详见 LICENSE

## 环境要求

- Minecraft 26.1.2
- NeoForge 26.1.2.130 或同版本的更高构建号
- Java 25

## 安装

1 安装对应版本的 NeoForge
2 将构建好的模组 jar 放入游戏目录的 mods 文件夹
3 启动游戏

## 银行

- 掌上银行 `rumemoney:reimu_coin` 右键打开账户界面 沿用原灵梦币贴图 显示名为 灵梦农村商业银行掌上银行
 - 自动柜员机 `rumemoney:atm` 是两格高结构 放置会占据上下两格 点击任一半都能打开同一个账户界面
 - 自动柜员机使用正面 侧面 顶部与背面贴图 机身直接铺满方块轮廓 不再伸出或留下底部缝隙
- 余额按玩家保存在世界存档 掌上银行与任意自动柜员机互通 重进游戏仍保留
- 钱币只是账户里的数字 没有对应物品 也不能合成
 - 金梦币 铜梦币 铁梦币 铝梦币是四个独立余额 给 1 金只增加 1 枚金梦币 不会折算成铜 给 10 铜只增加铜梦币
 - 界面用 2×2 大图标卡片分别显示四种钱币自己的余额 不再按总额换算 普通玩家只读
 - 原梦币之剑与可食用附魔灵梦已移除
 - 旧的单一余额数据不会折算成四色余额 新版账户保存在世界存档的 data/rumemoney/bank.dat

## 获取与管理员命令

```mcfunction
/give @p rumemoney:reimu_coin
/give @p rumemoney:atm
/rumemoney add <玩家> <gold|copper|iron|aluminum> <数量>
/rumemoney remove <玩家> <gold|copper|iron|aluminum> <数量>
```

币种参数 gold 是金梦币 copper 是铜梦币 iron 是铁梦币 aluminum 是铝梦币 数量是该币种的正整数枚数 例如 `/rumemoney add @p gold 1` 只增加 1 枚金梦币 根命令需要管理员权限等级 2 可供命令方块和 FTB 调用

## 素材与版权

原有灵梦贴图版权归原作者所有 本版本四色钱币图标与 ATM 贴图由用户提供 银行界面背景沿用现有资源

开发者构建与测试说明见 DEVELOPING.md
