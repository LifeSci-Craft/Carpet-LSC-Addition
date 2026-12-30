# Carpet LSC Addition

> Fabric Carpet 拓展模组：不死图腾扳手、精准放置协议、树叶快速腐烂等 27 条规则。

[![Minecraft](https://img.shields.io/badge/minecraft-26.4--26.4.1-blue)](https://www.minecraft.net/)
[![Fabric](https://img.shields.io/badge/fabric-%3E%3D0.19.5-blue)](https://fabricmc.net/)
[![Carpet](https://img.shields.io/badge/carpet-%3E%3D26.1-blue)](https://github.com/gnembon/fabric-carpet)
[![License](https://img.shields.io/badge/license-MIT-green)](LICENSE)

**简体中文**（本页） | [English](README_en.md)

服务端模组，玩家无需安装。27 条规则默认全部关闭，用 `/carpet <规则> <true|false>` 逐个开启，
在 `/carpet` 里归入 `LSC` 分类。客户端可选安装本模组，用于在聊天中显示物品图标（使用 `FletchingTable` 时客户端也需安装）。

## 基本信息

| 项目 | 值 |
| --- | --- |
| Minecraft | 26.4 – 26.4.1（`>=26.4 <26.5`；26.1 – 26.3 见 `mc/26.1-26.3` 分支） |
| Fabric Loader | >= 0.19.5 |
| fabric-carpet | >= 26.1 |
| Java | >= 25 |
| 运行环境 | 服务端（客户端可选） |
| 语言 | 简体中文 / English，跟随 `/carpet language` 切换 |

## 规则

| 选项 | 默认值 | 说明 |
| --- | --- | --- |
| `AccurateBlockPlacement` | `false` | 精准放置协议，移植自 Carpet Extra。 |
| `AfkMarker` | `false` | 挂机 5 分钟自动加 `[AFK]` 前缀。 |
| `AlwaysUnlockedRecipes` | `false` | 玩家进入服务器时解锁全部配方，已解锁的数据原样保留。 |
| `BundleAutoEat` | `off` | 收纳袋自动进食：`off` 关闭，`saturation` / `slot` 为挑选顺序。 |
| `ChatHeldItem` | `false` | 聊天中的 `#` 替换成手持物品；客户端也安装时显示物品图标。 |
| `CommandPing` | `false` | 启用 `/ping` 指令。 |
| `DaytimeSleep` | `false` | 玩家可以在白天睡觉，时间跳到夜晚。 |
| `DeathCoordinates` | `off` | 死亡坐标播报，可选 `self` / `broadcast`。 |
| `EmeraldTemptsVillagers` | `false` | 手持绿宝石的玩家会吸引村民。 |
| `FastEating` | `false` | 进食与饮用时间上限：`true` 为 8 tick，或直接选 `4` / `8` / `16`。 |
| `FastLeafDecay` | `false` | 砍倒树木后，该树的树叶在数秒内逐层腐烂。 |
| `FastZombieCure` | `false` | 僵尸村民获得虚弱与金苹果后 3 秒完成转化；开启后可直接用虚弱药水右键施加虚弱并留下空瓶。 |
| `FletchingTable` | `false` | 右键制箭台打开制箭界面，两格只收箭与制箭材料，产物按原版配方计算。 |
| `HappyGhastBoost` | `false` | 乘坐快乐恶魂时用烟花火箭冲刺，可通过 `/lsc ghast ...` 调整参数。 |
| `InventoryTotem` | `false` | 放在背包里的不死图腾也能防止死亡。 |
| `McdrCommandBridge` | `false` | 启用 `/!!` 把 MCDR 指令交给 MCDR 处理。 |
| `NoFarmlandTrample` | `false` | 耕地防踩踏：`true` 永不破坏，填数字则连续踩踏超过该次数后才变回泥土。 |
| `NoFarmlandTrampleScope` | `players` | 防踩踏生效对象：`players` 只保护玩家踩踏，`all` 连生物一起保护。 |
| `QuickPaintingSwap` | `false` | 潜行右键已放置的画，切换成同尺寸的其他画作。 |
| `RightClickHarvest` | `false` | 空手或手持作物/种子右键成熟作物即收获并补种。 |
| `SkipCommandConfirm` | `false` | 需要更高权限的指令不再弹确认窗。 |
| `TotemWrench` | `false` | 把不死图腾当作扳手使用。 |
| `TradePreview` | `false` | 交易预知：村民背包显示该村民各等级会卖的全部物品，交易列标题改为「所有交易项」。 |
| `VehicleFireworkBoost` | `false` | 乘坐矿车或船时用烟花火箭加速，可通过 `/lsc boat|minecart ...` 调整参数。 |
| `VehicleInstantStop` | `off` | 离开载具时立刻停下，可选 `all` / `minecart` / `boat`。 |
| `VillagerBackpack` | `false` | 蹲下右键被命名牌改过名或被困在 1 格空间内的村民，打开它的背包界面。 |
| `VillagerTradeOptimization` | `false` | 有职业且等级高于新手的村民被困在 1 格空间时冻结其寻路，降低大型交易所开销。 |

> 各规则的详细行为说明见 [规则详解（docs/RULES.md）](docs/RULES.md)。

## 安装

1. 安装 Fabric Loader 0.19.5 或更高版本，以及与 Minecraft 版本对应的 Fabric API。
2. 服务端：把 `fabric-carpet` 与本模组放入服务端的 `mods` 目录。
3. 客户端（可选）：把本模组放入客户端的 `mods` 目录即可显示物品图标，需要 Fabric API（模组资源由它加载），不需要 `fabric-carpet`。

## 命令

| 命令 | 说明 |
| --- | --- |
| `/ping` | 查看自己到服务器的延迟。需要 `commandPing` 与管理员权限。 |
| `/!! <指令>` | 把 MCDR 指令转发给 MCDR。需要 `mcdrCommandBridge` 与管理员权限。 |
| `/lsc [载具 参数 数值]` | 查看或调整 `boat` / `minecart` / `ghast` 的烟花加速参数（`acceleration`、`duration`、`decay`）。需要管理员权限。 |
| `/lscwaypoint` | 重新发送自己上次死亡坐标的 Xaero 分享文本。需要管理员权限。 |

## 配置

规则通过 `/carpet` 与 `config/carpet-lsc-addition.conf` 设置，选项见上方「规则」表。

## 注意

- 规则本身只在服务端生效，原版客户端可正常进入服务器；客户端安装本模组后额外获得 `chatHeldItem` 的物品图标，不需要 `fabric-carpet`。
- `accurateBlockPlacement` 需要客户端安装 Litematica 或 Tweakeroo 并开启对应功能；其他规则无客户端要求。
- `totemWrench` 的方块转动不触发方块更新，与 `flippinCactus` 一致。
- `mcdrCommandBridge` 依赖 MCDR 的默认 `vanilla` 处理器与 `!!` 前缀；未装 MCDR 时该规则无实际作用。
- `chatHeldItem` 的物品名由服务端写入消息并带原版 `show_item` 悬停；客户端装有本模组时把这段文本换成 16×16 图标（图标由客户端绘制，服务端只发文本），未安装时仍是亮紫色物品名。图标依赖本模组自带的字体资源，客户端缺少 Fabric API 时会自动退回到文字显示。
- 单机游戏中同样生效：把本模组与 fabric-carpet 放进客户端 `mods` 目录即可，集成服务端会执行相同的逻辑。`mcdrCommandBridge` 例外，单机没有 MCDR，该规则无作用。
- 单机未开启作弊时指令不会下发给客户端，`skipCommandConfirm` 无法消除「无法识别指令」提示。

## 构建

```bash
./gradlew build
```

Carpet 为编译期依赖，从 `libs/` 解析。把 Carpet 的 jar 放为 `libs/fabric-carpet.jar`，或显式指定：

```bash
./gradlew build -Pcarpet_jar=/path/to/fabric-carpet-26.4.1.jar
```

## License

MIT
