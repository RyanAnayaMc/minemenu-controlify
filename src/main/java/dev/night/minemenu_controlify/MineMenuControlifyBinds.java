package dev.night.minemenu_controlify;

import dev.isxander.controlify.api.ControlifyApi;
import dev.isxander.controlify.api.bind.InputBindingSupplier;
import dev.isxander.controlify.api.entrypoint.ControlifyEntrypoint;
import dev.isxander.controlify.api.entrypoint.InitContext;
import dev.isxander.controlify.api.entrypoint.PreInitContext;
import dev.isxander.controlify.bindings.BindContext;
import dev.isxander.controlify.controller.input.GamepadInputs;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

public class MineMenuControlifyBinds implements ControlifyEntrypoint {
    // ControlifyEntrypoint

    public static InputBindingSupplier openBinding;

    public static InputBindingSupplier up;
    public static InputBindingSupplier down;
    public static InputBindingSupplier left;
    public static InputBindingSupplier right;

    @Override
    public void onControllersDiscovered(ControlifyApi controlifyApi) {

    }

    @Override
    public void onControlifyInit(InitContext initContext) {

    }

    @Override
    public void onControlifyPreInit(PreInitContext preInitContext) {
        openBinding = makeControllerBind(preInitContext, "openbinding", GamepadInputs.DPAD_RIGHT_BUTTON);
        up = makeControllerBind(preInitContext, "up", GamepadInputs.RIGHT_STICK_AXIS_UP);
        down = makeControllerBind(preInitContext, "down", GamepadInputs.RIGHT_STICK_AXIS_DOWN);
        left = makeControllerBind(preInitContext, "left", GamepadInputs.RIGHT_STICK_AXIS_LEFT);
        right = makeControllerBind(preInitContext, "right", GamepadInputs.RIGHT_STICK_AXIS_RIGHT);
    }

    private static InputBindingSupplier makeControllerBind(PreInitContext preInitContext, String path, ResourceLocation defaultBind) {
        InputBindingSupplier supplier = preInitContext.bindings().registerBinding(
                inputBindingBuilder -> {
                    inputBindingBuilder
                            .id(ResourceLocation.fromNamespaceAndPath(MineMenuControlify.MODID, path))
                            .allowedContexts(BindContext.IN_GAME, BindContext.ANY_SCREEN)
                            .category(Component.translatable("minemenu_controlify.category"))
                            .defaultInput(GamepadInputs.getBind(defaultBind));
                    return inputBindingBuilder;
                }
        );

        return supplier;
    }
}
