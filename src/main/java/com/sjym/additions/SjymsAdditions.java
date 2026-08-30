package com.sjym.additions;

import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(SjymsAdditions.MOD_ID)
public class SjymsAdditions
{
    public static final String MOD_ID = "sjyms_additions";

    public SjymsAdditions()
    {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // TODO: 在此注册 DeferredRegister（物品、方块等），例如：
        // DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID).register(modEventBus);
    }
}
