# Sjym's Little Additions

一个简单的 MC 小功能附加模组，作者为 Sjym。

## 基本信息

| 项目 | 值 |
| --- | --- |
| Minecraft 版本 | 1.20.1 |
| Forge 版本 | 47.2.0 |
| Mod ID | `sjyms_additions` |
| 包名 | `com.sjym.additions` |
| 许可证 | CC-BY-3.0 |

## 开发环境要求

- JDK 17（[Temurin](https://adoptium.net/) 或其他发行版均可）

## 常用命令

```bash
# 构建模组（产物在 build/libs/）
./gradlew build

# 启动开发环境的游戏客户端
./gradlew runClient

# 生成 IDE 工程文件（IntelliJ / Eclipse）
./gradlew genIntellijRuns
./gradlew genEclipseRuns
```

> Windows 下若全局 Java 版本不是 17，可临时指定：
> `JAVA_HOME="F:\Java\jdk-17.0.12" ./gradlew build`
