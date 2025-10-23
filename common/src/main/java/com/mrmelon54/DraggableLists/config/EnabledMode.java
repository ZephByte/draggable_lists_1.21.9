package com.mrmelon54.DraggableLists.config;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;

public enum EnabledMode {
    DISABLED,
    REQUIRES_MODIFIER,
    ENABLED;

    public boolean isEnabled(MouseButtonEvent mbe) {
        return switch (this) {
            case DISABLED -> false;
            case REQUIRES_MODIFIER -> mbe.hasShiftDown();
            case ENABLED -> true;
        };
    }
}
