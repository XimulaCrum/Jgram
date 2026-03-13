package com.exteragram.messenger.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;

import com.exteragram.messenger.ExteraConfig;

import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.BuildVars;
import org.telegram.messenger.FileLog;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;

public class AppLauncherUtils {

    public static final int NAME_ZJGRAM = 0;
    public static final int NAME_JGRAM = 1;
    public static final int NAME_WALLET = 2;
    public static final int NAME_DEBUG = 3;

    public static final int ICON_DEFAULT = 0;
    public static final int ICON_MONET = 1;
    public static final int ICON_GRADIENT = 2;
    public static final int ICON_GOOGLE = 3;
    public static final int ICON_480DSGN = 4;
    public static final int ICON_AURORA = 5;
    public static final int ICON_SPACE = 6;
    public static final int ICON_WINTER = 7;
    public static final int ICON_NEO = 8;
    public static final int ICON_ORBIT = 9;
    public static final int ICON_AMETHYST = 10;
    public static final int ICON_SUS = 11;

    private static final String COMPONENT_PREFIX = "com.exteragram.messenger.";
    private static final String[] NAME_PREFIXES = {
            "Zjgram",
            "Jgram",
            "Wallet",
            ""
    };
    private static final String[] ICON_SUFFIXES = {
            "DefaultIcon",
            "MonetIcon",
            "GradientIcon",
            "GoogleIcon",
            "Dsgn480Icon",
            "AuroraIcon",
            "SpaceIcon",
            "WinterIcon",
            "NeoIcon",
            "OrbitIcon",
            "AmethystIcon",
            "SusIcon"
    };
    private static final int[] ICON_LABELS = {
            R.string.AppIconDefault,
            R.string.AppIconMonet,
            R.string.AppIconGradient,
            R.string.AppIconGoogle,
            R.string.AppIcon480DSGN,
            R.string.AppIconAurora,
            R.string.AppIconSpace,
            R.string.AppIconWinter,
            R.string.AppIconNeo,
            R.string.AppIconOrbit,
            R.string.AppIconAmethyst,
            R.string.AppIconSus
    };
    private static final int[] NAME_LABELS = {
            R.string.LauncherNameZjgram,
            R.string.LauncherNameJgram,
            R.string.LauncherNameWallet,
            R.string.LauncherNameDebug
    };

    private static int clampNameMode(int mode) {
        return mode >= 0 && mode < NAME_PREFIXES.length ? mode : NAME_DEBUG;
    }

    private static int clampIconMode(int mode) {
        return mode >= 0 && mode < ICON_SUFFIXES.length ? mode : ICON_DEFAULT;
    }

    public static CharSequence[] getNameOptions() {
        CharSequence[] options = new CharSequence[NAME_LABELS.length];
        for (int i = 0; i < NAME_LABELS.length; i++) {
            options[i] = LocaleController.getString(NAME_LABELS[i]);
        }
        return options;
    }

    public static CharSequence[] getIconOptions() {
        CharSequence[] options = new CharSequence[ICON_LABELS.length];
        for (int i = 0; i < ICON_LABELS.length; i++) {
            options[i] = LocaleController.getString(ICON_LABELS[i]);
        }
        return options;
    }

    public static String getCurrentAppName() {
        try {
            return LocaleController.getString(NAME_LABELS[clampNameMode(ExteraConfig.launcherNameMode)]);
        } catch (Exception ignore) {
            return BuildVars.DEBUG_PRIVATE_VERSION ? "Debug" : "Jgram";
        }
    }

    public static String getCurrentIconName() {
        try {
            return LocaleController.getString(ICON_LABELS[clampIconMode(ExteraConfig.launcherIconMode)]);
        } catch (Exception ignore) {
            return "Rocket";
        }
    }

    public static void applySavedSelection() {
        if (ApplicationLoader.applicationContext != null) {
            applySelection(ApplicationLoader.applicationContext, ExteraConfig.launcherNameMode, ExteraConfig.launcherIconMode);
        }
    }

    public static void applySelection(Context context, int nameMode, int iconMode) {
        nameMode = clampNameMode(nameMode);
        iconMode = clampIconMode(iconMode);
        PackageManager packageManager = context.getPackageManager();
        String selected = getComponentName(nameMode, iconMode);
        for (int launcherName = 0; launcherName < NAME_PREFIXES.length; launcherName++) {
            for (int launcherIcon = 0; launcherIcon < ICON_SUFFIXES.length; launcherIcon++) {
                String componentName = getComponentName(launcherName, launcherIcon);
                int state = componentName.equals(selected) ? PackageManager.COMPONENT_ENABLED_STATE_ENABLED : PackageManager.COMPONENT_ENABLED_STATE_DISABLED;
                try {
                    packageManager.setComponentEnabledSetting(
                            new ComponentName(context, componentName),
                            state,
                            PackageManager.DONT_KILL_APP
                    );
                } catch (Throwable e) {
                    FileLog.e(e);
                }
            }
        }
    }

    private static String getComponentName(int nameMode, int iconMode) {
        return COMPONENT_PREFIX + NAME_PREFIXES[nameMode] + ICON_SUFFIXES[iconMode];
    }
}
