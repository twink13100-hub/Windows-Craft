package com.windowscraft.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class Windows10Screen extends Screen {
    private int bootTicks = 0;
    private boolean desktop = false;
    private String appMessage = "";

    public Windows10Screen() {
        super(Text.literal("Windows Craft - Windows 10"));
    }

    @Override
    protected void init() {
        clearChildren();
        if (desktop) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Пуск"), button -> {
                appMessage = "Меню Пуск открыто";
            }).dimensions(8, this.height - 28, 65, 20).build());

            addDrawableChild(ButtonWidget.builder(Text.literal("Блокнот"), button -> {
                appMessage = "Блокнот: привет из Windows Craft!";
            }).dimensions(82, this.height - 28, 90, 20).build());

            addDrawableChild(ButtonWidget.builder(Text.literal("Выключить"), button -> {
                desktop = false;
                bootTicks = 0;
                appMessage = "";
                init();
            }).dimensions(this.width - 100, this.height - 28, 92, 20).build());
        }
    }

    @Override
    public void tick() {
        if (!desktop && ++bootTicks >= 240) {
            desktop = true;
            init();
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        if (!desktop) {
            context.fill(0, 0, width, height, 0xFF050505);
            context.drawCenteredTextWithShadow(textRenderer, "Windows Craft BIOS", width / 2, height / 2 - 48, 0xFFFFFFFF);

            String[] lines = {
                "WC BIOS v1.0",
                "CPU: Virtual Craft Processor",
                "RAM: 4096 MB",
                "DISK: WC-VIRTUAL-32GB",
                "POST: " + (bootTicks < 80 ? "Checking devices..." : "OK"),
                "BOOT: " + (bootTicks < 160 ? "Searching boot device..." : "Loading Windows 10...")
            };
            for (int i = 0; i < lines.length; i++) {
                context.drawText(textRenderer, lines[i], width / 2 - 110, height / 2 - 24 + i * 13, 0xFFB8D8FF, false);
            }
            int barWidth = 160;
            context.fill(width / 2 - barWidth / 2, height / 2 + 72,
                         width / 2 + barWidth / 2, height / 2 + 78, 0xFF333333);
            context.fill(width / 2 - barWidth / 2, height / 2 + 72,
                         width / 2 - barWidth / 2 + Math.min(barWidth, bootTicks * 2 / 3),
                         height / 2 + 78, 0xFF39A7FF);
            context.drawCenteredTextWithShadow(textRenderer, "Starting Windows Craft...", width / 2, height / 2 + 88, 0xFFFFFFFF);
        } else {
            context.fill(0, 0, width, height, 0xFF0878C9);
            context.fill(0, height - 36, width, height, 0xFF171717);
            context.drawText(textRenderer, "Windows 10", 18, 18, 0xFFFFFFFF, true);
            context.drawText(textRenderer, "Рабочий стол Windows Craft", 18, 42, 0xFFFFFFFF, false);
            context.drawText(textRenderer, "Этот компьютер", 28, 88, 0xFFFFFFFF, false);
            context.drawText(textRenderer, "Корзина", 28, 112, 0xFFFFFFFF, false);
            if (!appMessage.isEmpty()) {
                context.fill(width / 2 - 130, height / 2 - 35, width / 2 + 130, height / 2 + 35, 0xFFEEEEEE);
                context.drawCenteredTextWithShadow(textRenderer, appMessage, width / 2, height / 2 - 4, 0xFF202020);
            }
            super.render(context, mouseX, mouseY, delta);
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
