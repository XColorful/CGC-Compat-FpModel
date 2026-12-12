package dev.xcolorful.cgccompat.fpmodel.neoforge;

import dev.xcolorful.cgccompat.fpmodel.CgccFpModel;
import dev.xcolorful.cgccompat.fpmodel.neoforgeclient.CgccFpModelNeoforgeClient;
import dev.xcolorful.customgun.core.api.common.McSide;
import dev.xcolorful.customgun.neoforge.CustomGunNeoforge;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;

@Mod(CgccFpModel.MOD_ID)
public class CgccFpModelNeoforge {

    public CgccFpModelNeoforge() {
        Dist dist = CustomGunNeoforge.getDist();
        McSide mcSide = dist.isClient() ? McSide.CLIENT : McSide.DEDICATED_SERVER;

        CgccFpModel.init(FMLPaths.GAMEDIR.get(),
                FMLPaths.CONFIGDIR.get());

        if (mcSide == McSide.CLIENT) {
            _CgccFpModelNeoforgeClient.init();
        }
    }

    private static class _CgccFpModelNeoforgeClient {
        public static void init() {
            CgccFpModelNeoforgeClient.init();
        }
    }
}
