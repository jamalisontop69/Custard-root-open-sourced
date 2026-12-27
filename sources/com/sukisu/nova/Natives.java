package com.sukisu.nova;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class Natives {
    private static final int NOBODY_UID = 9999;
    private static final String NON_ROOT_DEFAULT_PROFILE_KEY = "$";

    public static native Profile getAppProfile(String str, int i2);

    public static native String getFullVersion();

    public static native String getHookType();

    public static native int getKernelUAPIVersion();

    public static native int getManagerUAPIVersion();

    public static native int getSuperuserCount();

    public static native String getUserName(int i2);

    public static native int getVersion();

    public static native boolean isAvcSpoofEnabled();

    public static native boolean isKernelUmountEnabled();

    public static native boolean isLateLoadMode();

    public static native boolean isLkmBundled();

    public static native boolean isLkmMode();

    public static native boolean isManager();

    public static native boolean isMountHideEnabled();

    public static native boolean isPrBuild();

    public static native boolean isSafeMode();

    public static native boolean isSelinuxHideEnabled();

    public static native boolean isSuEnabled();

    public static native boolean setAppProfile(Profile profile);

    public static native boolean setAvcSpoofEnabled(boolean z2);

    public static native boolean setKernelUmountEnabled(boolean z2);

    public static native boolean setMountHideEnabled(boolean z2);

    public static native boolean setSelinuxHideEnabled(boolean z2);

    public static native boolean setSuEnabled(boolean z2);

    public static native boolean uidShouldUmount(int i2);

    static {
        System.loadLibrary("zylhuypvmet");
    }

    public static boolean setDefaultUmountModules(boolean z2) {
        Profile profile = new Profile(NON_ROOT_DEFAULT_PROFILE_KEY);
        profile.currentUid = NOBODY_UID;
        profile.allowSu = false;
        profile.nonRootUseDefault = false;
        profile.umountModules = z2;
        return setAppProfile(profile);
    }

    public static boolean isDefaultUmountModules() {
        Profile appProfile = getAppProfile(NON_ROOT_DEFAULT_PROFILE_KEY, NOBODY_UID);
        return appProfile == null || appProfile.umountModules;
    }

    public static final class Profile {
        public boolean allowSu;
        public List<Integer> capabilities;
        public String context;
        public int currentUid;
        public long flags;
        public int gid;
        public List<Integer> groups;
        public String name;
        public int namespace;
        public boolean nonRootUseDefault;
        public String rootTemplate;
        public boolean rootUseDefault;
        public String rules;
        public int uid;
        public boolean umountModules;

        public Profile() {
            this("");
        }

        public Profile(String str) {
            this.rootUseDefault = true;
            this.rootTemplate = null;
            this.uid = 0;
            this.gid = 0;
            this.groups = new ArrayList();
            this.capabilities = new ArrayList();
            this.context = "u:r:ksu:s0";
            this.namespace = 0;
            this.nonRootUseDefault = true;
            this.umountModules = true;
            this.rules = "";
            this.flags = 1L;
            this.name = str;
        }
    }
}
