package dev.xcolorful.cgccompat.fpmodel.forge;

import dev.xcolorful.cgccompat.fpmodel.CgccFpModel;
import dev.xcolorful.cgccompat.fpmodel.forgeclient.CgccFpModelForgeClient;
import dev.xcolorful.customgun.core.api.common.McSide;
import dev.xcolorful.customgun.forge.CustomGunForge;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLPaths;

@Mod(CgccFpModel.MOD_ID)
public class CgccFpModelForge {

    public CgccFpModelForge() {
        Dist dist = CustomGunForge.getDist();
        McSide mcSide = dist.isClient() ? McSide.CLIENT : McSide.DEDICATED_SERVER;

        CgccFpModel.init(FMLPaths.GAMEDIR.get(),
                FMLPaths.CONFIGDIR.get());

        if (mcSide == McSide.CLIENT) {
            _CgccFpModelForgeClient.init();
        }
    }

    private static class _CgccFpModelForgeClient {
        public static void init() {
            CgccFpModelForgeClient.init();
        }
    }
}
