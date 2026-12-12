# Meteor STB Patch

一个为 meteor-client 编写的 Fabric 补丁模组，用于修复在 iOS / LWJGL 3.3.3 环境下
因 `STBImageResize.stbir_resize_uint8` 方法缺失导致的 `GuiRenderer.init` 崩溃。

## 崩溃现象
```
java.lang.NoSuchMethodError:
    'boolean org.lwjgl.stb.STBImageResize.stbir_resize_uint8(...)'
    at meteordevelopment.meteorclient.gui.renderer.packer.TexturePacker.addResized(TexturePacker.java:83)
    at meteordevelopment.meteorclient.gui.renderer.GuiRenderer.init(GuiRenderer.java:71)
```

## 原因
meteor-client 的 `TexturePacker.addResized` 调用 LWJGL STB 的原生图像缩放方法，
而本实例加载的 LWJGL 3.3.3 中不存在 `stbir_resize_uint8`，导致 `@PostInit`
任务 `GuiRenderer.init` 失败，游戏退出（exit(-1)）。

## 补丁思路
通过 Mixin 注入到 `TexturePacker.addResized` 方法入口，直接取消原调用，
避免触及不存在的原生方法，使 meteor-client 能够正常初始化进入游戏。

## 结构
本模组按 `fabric-example-mod-1.21.11` 模板创建，未修改原模板文件夹。

## 编译
与 fabric-example-mod 一样，使用 Gradle + Loom 构建：
```
./gradlew build
```
