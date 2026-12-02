
package com.windowscraft.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class Windows10Screen extends Screen {
    private int bootTicks = 0;
    private boolean desktop = false;
    private boolean startMenu = false;
    private boolean powerMenu = false;
    private boolean sleeping = false;

    private String activeApp = "";

    public Windows10Screen() {
        super(Text.literal("Windows Craft - Windows 10"));
    }

    private void openApp(String name) {
        activeApp = name;
        startMenu = false;
        powerMenu = false;
        init();
    }

    private void closeApp() {
        activeApp = "";
        init();
    }

    private void reboot() {
        desktop = false;
        sleeping = false;
        startMenu = false;
        powerMenu = false;
        activeApp = "";
        bootTicks = 0;
        init();
    }

    @Override
    protected void init() {
        clearChildren();

        if (!desktop) {
            return;
        }

        if (sleeping) {
            addDrawableChild(ButtonWidget.builder(
                Text.literal("Пробудить компьютер"),
                b -> {
                    sleeping = false;
                    init();
                }
            ).dimensions(width / 2 - 75, height / 2 + 20, 150, 22).build());
            return;
        }

        // Рабочий стол
        addDrawableChild(ButtonWidget.builder(
            Text.literal("Этот компьютер"),
            b -> openApp("Этот компьютер")
        ).dimensions(12, 65, 110, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Корзина"),
            b -> openApp("Корзина")
        ).dimensions(12, 92, 110, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Блокнот"),
            b -> openApp("Блокнот")
        ).dimensions(12, 119, 110, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Калькулятор"),
            b -> openApp("Калькулятор")
        ).dimensions(12, 146, 110, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Проводник"),
            b -> openApp("Проводник")
        ).dimensions(12, 173, 110, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Браузер"),
            b -> openApp("Браузер")
        ).dimensions(12, 200, 110, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Настройки"),
            b -> openApp("Настройки")
        ).dimensions(12, 227, 110, 22).build());

        // Панель задач
        addDrawableChild(ButtonWidget.builder(
            Text.literal("Пуск"),
            b -> {
                startMenu = !startMenu;
                powerMenu = false;
                init();
            }
        ).dimensions(5, height - 28, 55, 22).build());

        addDrawableChild(ButtonWidget.builder(
            Text.literal("Поиск"),
            b -> openApp("Поиск")
        ).dimensions(63, height - 28, 65, 22).build());

        // Меню Пуск
        if (startMenu) {
            addDrawableChild(ButtonWidget.builder(
                Text.literal("Блокнот"),
                b -> openApp("Блокнот")
            ).dimensions(15, height - 175, 130, 22).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Калькулятор"),
                b -> openApp("Калькулятор")
            ).dimensions(15, height - 149, 130, 22).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Проводник"),
                b -> openApp("Проводник")
            ).dimensions(15, height - 123, 130, 22).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Этот компьютер"),
                b -> openApp("Этот компьютер")
            ).dimensions(15, height - 97, 130, 22).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Браузер"),
                b -> openApp("Браузер")
            ).dimensions(15, height - 71, 130, 22).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Питание"),
                b -> {
                    powerMenu = !powerMenu;
                    init();
                }
            ).dimensions(15, height - 45, 130, 22).build());
        }

        // Меню питания
        if (powerMenu) {
            addDrawableChild(ButtonWidget.builder(
                Text.literal("Сон"),
                b -> {
                    sleeping = true;
                    startMenu = false;
                    powerMenu = false;
                    init();
                }
            ).dimensions(155, height - 95, 115, 22).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Перезагрузка"),
                b -> reboot()
            ).dimensions(155, height - 69, 115, 22).build());

            addDrawableChild(ButtonWidget.builder(
                Text.literal("Выключить"),
                b -> {
                    if (client != null) {
                        client.setScreen(null);
                    }
                }
            ).dimensions(155, height - 43, 115, 22).build());
        }

        // Окно приложения
        if (!activeApp.isEmpty()) {
            addDrawableChild(ButtonWidget.builder(
                Text.literal("X"),
                b -> closeApp()
            ).dimensions(width / 2 + 100, height / 2 - 85, 22, 20).build());
        }
    }

    @Override
    public void tick() {
        if (!desktop && !sleeping && ++bootTicks >= 240) {
            desktop = true;
            init();
        }
    }

    @Override
    public void render(
        DrawContext context,
        int mouseX,
        int mouseY,
        float delta
    ) {
        if (!desktop) {
            // BIOS и загрузка без изменений
            context.fill(0, 0, width, height, 0xFF050505);

            context.drawCenteredTextWithShadow(
                textRenderer,
                "Windows Craft BIOS",
                width / 2,
                height / 2 - 48,
                0xFFFFFFFF
            );

            String[] lines = {
                "WC BIOS v1.0",
                "CPU: Virtual Craft Processor",
                "RAM: 4096 MB",
                "DISK: WC-VIRTUAL-32GB",
                "POST: " + (bootTicks < 80
                    ? "Checking devices..." : "OK"),
                "BOOT: " + (bootTicks < 160
                    ? "Searching boot device..."
                    : "Loading Windows 10...")
            };

            for (int i = 0; i < lines.length; i++) {
                context.drawText(
                    textRenderer,
                    lines[i],
                    width / 2 - 110,
                    height / 2 - 24 + i * 13,
                    0xFFB8D8FF,
                    false
                );
            }

            int barWidth = 160;

            context.fill(
                width / 2 - barWidth / 2,
                height / 2 + 72,
                width / 2 + barWidth / 2,
                height / 2 + 78,
                0xFF333333
            );

            context.fill(
                width / 2 - barWidth / 2,
                height / 2 + 72,
                width / 2 - barWidth / 2
                    + Math.min(barWidth, bootTicks * 2 / 3),
                height / 2 + 78,
                0xFF39A7FF
            );

            context.drawCenteredTextWithShadow(
                textRenderer,
                "Starting Windows Craft...",
                width / 2,
                height / 2 + 88,
                0xFFFFFFFF
            );

            return;
        }

        if (sleeping) {
            context.fill(0, 0, width, height, 0xFF000000);
            context.drawCenteredTextWithShadow(
                textRenderer,
                "Компьютер спит",
                width / 2,
                height / 2 - 10,
                0xFFFFFFFF
            );
            super.render(context, mouseX, mouseY, delta);
            return;
        }

        // Рабочий стол
        context.fill(0, 0, width, height, 0xFF0878C9);

        context.drawText(
            textRenderer,
            "Windows 10",
            18, 18,
            0xFFFFFFFF,
            true
        );

        context.drawText(
            textRenderer,
            "Рабочий стол Windows Craft",
            18, 42,
            0xFFFFFFFF,
            false
        );

        // Панель задач
        context.fill(
            0, height - 36,
            width, height,
            0xFF171717
        );

        context.drawText(
            textRenderer,
            "Windows Craft",
            width - 105,
            height - 23,
            0xFFFFFFFF,
            false
        );

        // Меню Пуск
        if (startMenu) {
            context.fill(
                5, height - 205,
                150, height - 5,
                0xFF202020
            );

            context.drawText(
                textRenderer,
                "Пуск",
                15, height - 195,
                0xFFFFFFFF,
                true
            );
        }

        // Меню питания
        if (powerMenu) {
            context.fill(
                150, height - 105,
                275, height - 18,
                0xFF303030
            );
        }

        // Окна приложений
        if (!activeApp.isEmpty()) {
            int left = width / 2 - 115;
            int top = height / 2 - 90;
            int right = width / 2 + 115;
            int bottom = height / 2 + 90;

            context.fill(
                left, top, right, bottom,
                0xFFF0F0F0
            );

            context.fill(
                left, top, right, top + 25,
                0xFF0078D7
            );

            context.drawText(
                textRenderer,
                activeApp,
                left + 8, top + 8,
                0xFFFFFFFF,
                false
            );

            String message;

            switch (activeApp) {
                case "Этот компьютер":
                    message = "Локальный диск (C:)";
                    break;
                case "Корзина":
                    message = "Корзина пуста";
                    break;
                case "Блокнот":
                    message = "Блокнот Windows Craft";
                    break;
                case "Калькулятор":
                    message = "0";
                    break;
                case "Проводник":
                    message = "Быстрый доступ";
                    break;
                case "Браузер":
                    message = "Windows Craft Browser";
                    break;
                case "Настройки":
                    message = "Параметры компьютера";
                    break;
                case "Поиск":
                    message = "Поиск приложений";
                    break;
                default:
                    message = "Приложение Windows Craft";
                    break;
            }

            context.drawText(
                textRenderer,
                message,
                left + 12,
                top + 45,
                0xFF202020,
                false
            );
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
                }
