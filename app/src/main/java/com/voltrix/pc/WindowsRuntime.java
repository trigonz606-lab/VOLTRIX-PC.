package com.voltrix.pc;

import android.content.Context;
import android.os.Build;

import java.io.File;

/**
 * Local Windows runtime layout and payload verifier.
 * This class does not emulate Windows; it verifies whether the required
 * runtime payload has actually been installed before a launcher can use it.
 */
public final class WindowsRuntime {
    private WindowsRuntime() {}

    public static final class Status {
        public final File root;
        public final boolean arm64;
        public final boolean wine;
        public final boolean box64;
        public final boolean rootfs;
        public final boolean graphics;

        Status(File root, boolean arm64, boolean wine, boolean box64,
               boolean rootfs, boolean graphics) {
            this.root = root;
            this.arm64 = arm64;
            this.wine = wine;
            this.box64 = box64;
            this.rootfs = rootfs;
            this.graphics = graphics;
        }

        public boolean readyForLaunch() {
            return arm64 && wine && box64 && rootfs && graphics;
        }

        public String summary() {
            return "Arquitetura ARM64: " + yesNo(arm64)
                    + "\nWine: " + yesNo(wine)
                    + "\nBox64: " + yesNo(box64)
                    + "\nRoot filesystem: " + yesNo(rootfs)
                    + "\nCamada gráfica: " + yesNo(graphics)
                    + "\nEstado: " + (readyForLaunch()
                        ? "componentes encontrados; falta validar execução"
                        : "motor Windows ainda não instalado");
        }

        private static String yesNo(boolean value) {
            return value ? "encontrado" : "em falta";
        }
    }

    public static Status inspect(Context context) {
        File root = new File(context.getFilesDir(), "voltrix-runtime");
        File bin = new File(root, "bin");
        File wine = new File(bin, "wine");
        File box64 = new File(bin, "box64");
        File rootfs = new File(root, "rootfs");
        File graphics = new File(root, "graphics");
        boolean arm64 = false;
        for (String abi : Build.SUPPORTED_ABIS) {
            if ("arm64-v8a".equals(abi)) {
                arm64 = true;
                break;
            }
        }
        return new Status(root, arm64,
                wine.isFile() && wine.canExecute(),
                box64.isFile() && box64.canExecute(),
                rootfs.isDirectory() && rootfs.list() != null && rootfs.list().length > 0,
                graphics.isDirectory() && graphics.list() != null && graphics.list().length > 0);
    }
}
