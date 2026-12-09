package dev.night.minemenu_controlify;

import com.girafi.minemenu.handler.RadialMenuInput;
import com.girafi.minemenu.helper.AngleHelper;
import com.girafi.minemenu.util.MineMenuKeybinds;
import dev.isxander.controlify.api.ControlifyApi;
import dev.isxander.controlify.api.bind.ControlifyBindApi;
import dev.isxander.controlify.api.bind.InputBinding;
import dev.isxander.controlify.api.bind.InputBindingSupplier;
import dev.isxander.controlify.api.entrypoint.ControlifyEntrypoint;
import dev.isxander.controlify.api.entrypoint.InitContext;
import dev.isxander.controlify.api.entrypoint.PreInitContext;
import dev.isxander.controlify.bindings.BindContext;
import dev.isxander.controlify.bindings.ControlifyBindings;
import dev.isxander.controlify.controller.ControllerEntity;
import dev.isxander.controlify.controller.input.GamepadInputs;
import dev.isxander.controlify.controller.input.InputComponent;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class ControlifyCompat implements RadialMenuInput.Source {
    private static final float STICK_THRESHOLD = 0.3F;
    private double angle = Double.NaN;
    private boolean engaged;

    private static final ControlifyCompat INSTANCE = new ControlifyCompat();

    public static void init() {
        RadialMenuInput.register(INSTANCE);
    }

    @Override
    public boolean isActive() {
        updateAngle();
        return engaged && ControlifyApi.get().getCurrentController().isPresent();
    }

    @Override
    public double getAngle() {
        updateAngle();
        return angle;
    }

    @Override
    public boolean isOpenHeld() {
        if (ControlifyApi.get().getCurrentController().isPresent()) {
            ControllerEntity controllerInput = ControlifyApi.get().getCurrentController().get();
            // return openBinding.on(controllerInput).digitalNow();
            boolean isOpen = MineMenuControlifyBinds.openBinding.on(controllerInput).digitalNow() || MineMenuControlifyBinds.openBinding.on(controllerInput).digitalPrev();
            return isOpen;
        }
        return false;
    }

    @Override
    public void onMenuClosed() {
        engaged = false;
        angle = Double.NaN;
    }

    private void updateAngle() {
        if (ControlifyApi.get().getCurrentController().isPresent() && ControlifyApi.get().getCurrentController().get().input().isPresent()) {
            ControllerEntity controllerInput = ControlifyApi.get().getCurrentController().get();
            float x = MineMenuControlifyBinds.right.on(controllerInput).analogueNow() - MineMenuControlifyBinds.left.on(controllerInput).analogueNow();
            float y = MineMenuControlifyBinds.down.on(controllerInput).analogueNow() - MineMenuControlifyBinds.up.on(controllerInput).analogueNow();
            if (x * x + y * y > STICK_THRESHOLD * STICK_THRESHOLD) {
                this.angle = AngleHelper.correctAngle(-Math.toDegrees(Math.atan2(x, y)));
                this.engaged = true;
            }
        }
    }
}
