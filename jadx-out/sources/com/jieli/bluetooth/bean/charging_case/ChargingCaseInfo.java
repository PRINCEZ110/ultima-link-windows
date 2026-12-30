package com.jieli.bluetooth.bean.charging_case;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.settings.v0.ResourceInfo;
import com.jieli.bluetooth.bean.settings.v0.SDKMessage;
import com.jieli.bluetooth.bean.settings.v0.ScreenInfo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ChargingCaseInfo implements Parcelable {
    public static final Parcelable.Creator<ChargingCaseInfo> CREATOR = new Parcelable.Creator<ChargingCaseInfo>() { // from class: com.jieli.bluetooth.bean.charging_case.ChargingCaseInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChargingCaseInfo createFromParcel(Parcel parcel) {
            return new ChargingCaseInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ChargingCaseInfo[] newArray(int i3) {
            return new ChargingCaseInfo[i3];
        }
    };
    public static final int FUNC_BRIGHTNESS = 1;
    public static final int FUNC_CURRENT_BOOT_ANIM = 4;
    public static final int FUNC_CURRENT_SCREEN_SAVER = 3;
    public static final int FUNC_CURRENT_WALLPAPER = 6;
    public static final int FUNC_FLASHLIGHT = 2;
    public static final int FUNC_SCREEN_SAVERS = 7;
    public static final int FUNC_WALLPAPERS = 5;
    public static final int SCREEN_HEIGHT = 172;
    public static final int SCREEN_WIDTH = 320;
    public static final int TYPE_BOOT_ANIM = 2;
    public static final int TYPE_SCREEN_SAVER = 1;
    public static final int TYPE_WALLPAPER = 3;
    private final String address;
    private int brightness;
    private ResourceInfo currentBootAnim;
    private ResourceInfo currentScreenSaver;
    private ResourceInfo currentWallpaper;
    private boolean isFlashlightOn;
    private ScreenInfo screenInfo;
    private final List<ResourceInfo> screenSavers;
    private SDKMessage sdkMessage;
    private final List<ResourceInfo> wallpapers;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Function {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ResourceType {
    }

    public ChargingCaseInfo(String str) {
        this.address = str;
        this.wallpapers = new ArrayList();
        this.screenSavers = new ArrayList();
    }

    public static String printFunction(int i3) {
        switch (i3) {
            case 1:
                return "FUNC_BRIGHTNESS(1)";
            case 2:
                return "FUNC_FLASHLIGHT(2)";
            case 3:
                return "FUNC_CURRENT_SCREEN_SAVER(3)";
            case 4:
                return "FUNC_CURRENT_BOOT_ANIM(4)";
            case 5:
                return "FUNC_WALLPAPERS(5)";
            case 6:
                return "FUNC_CURRENT_WALLPAPER(6)";
            case 7:
                return "FUNC_SCREEN_SAVERS(7)";
            default:
                Locale locale = Locale.ENGLISH;
                return n.f(i3, "UNKNOWN_FUNCTION(", ")");
        }
    }

    public static String printResourceType(int i3) {
        if (i3 == 1) {
            return "TYPE_SCREEN_SAVER(1)";
        }
        if (i3 == 2) {
            return "TYPE_BOOT_ANIM(2)";
        }
        if (i3 == 3) {
            return "TYPE_WALLPAPER(3)";
        }
        Locale locale = Locale.ENGLISH;
        return n.f(i3, "UNKNOWN_RESOURCE(", ")");
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAddress() {
        return this.address;
    }

    public int getBrightness() {
        return this.brightness;
    }

    public int getChip() {
        SDKMessage sDKMessage = this.sdkMessage;
        if (sDKMessage == null) {
            return 1;
        }
        return sDKMessage.getChip();
    }

    public ResourceInfo getCurrentBootAnim() {
        return this.currentBootAnim;
    }

    public String getCurrentBootAnimPath() {
        ResourceInfo resourceInfo = this.currentBootAnim;
        if (resourceInfo == null) {
            return null;
        }
        return resourceInfo.getFilePath();
    }

    public String getCurrentResourcePath(int i3) {
        if (i3 == 1) {
            return getCurrentScreenSaverPath();
        }
        if (i3 == 2) {
            return getCurrentBootAnimPath();
        }
        if (i3 != 3) {
            return null;
        }
        return getCurrentWallpaperPath();
    }

    public ResourceInfo getCurrentScreenSaver() {
        return this.currentScreenSaver;
    }

    public String getCurrentScreenSaverPath() {
        ResourceInfo resourceInfo = this.currentScreenSaver;
        if (resourceInfo == null) {
            return null;
        }
        return resourceInfo.getFilePath();
    }

    public ResourceInfo getCurrentWallpaper() {
        return this.currentWallpaper;
    }

    public String getCurrentWallpaperPath() {
        ResourceInfo resourceInfo = this.currentWallpaper;
        if (resourceInfo == null) {
            return null;
        }
        return resourceInfo.getFilePath();
    }

    public int getScreenHeight() {
        ScreenInfo screenInfo = this.screenInfo;
        return (screenInfo == null || screenInfo.getHeight() == 0) ? SCREEN_HEIGHT : this.screenInfo.getHeight();
    }

    public ScreenInfo getScreenInfo() {
        return this.screenInfo;
    }

    public List<ResourceInfo> getScreenSavers() {
        return this.screenSavers;
    }

    public int getScreenWidth() {
        ScreenInfo screenInfo = this.screenInfo;
        return (screenInfo == null || screenInfo.getWidth() == 0) ? SCREEN_WIDTH : this.screenInfo.getWidth();
    }

    public SDKMessage getSdkMessage() {
        return this.sdkMessage;
    }

    public List<ResourceInfo> getWallpapers() {
        return this.wallpapers;
    }

    public boolean isFlashlightOn() {
        return this.isFlashlightOn;
    }

    public boolean isJL701N() {
        return getChip() == 1;
    }

    public boolean isSupportGif() {
        SDKMessage sdkMessage = getSdkMessage();
        if (sdkMessage != null) {
            return sdkMessage.isSupportGif();
        }
        return true;
    }

    public ChargingCaseInfo setBrightness(int i3) {
        this.brightness = i3;
        return this;
    }

    public ChargingCaseInfo setCurrentBootAnim(ResourceInfo resourceInfo) {
        this.currentBootAnim = resourceInfo;
        return this;
    }

    public ChargingCaseInfo setCurrentResourceInfo(int i3, ResourceInfo resourceInfo) {
        if (i3 == 1) {
            setCurrentScreenSaver(resourceInfo);
            return this;
        }
        if (i3 == 2) {
            setCurrentBootAnim(resourceInfo);
            return this;
        }
        if (i3 != 3) {
            return this;
        }
        setCurrentWallpaper(resourceInfo);
        return this;
    }

    public ChargingCaseInfo setCurrentScreenSaver(ResourceInfo resourceInfo) {
        this.currentScreenSaver = resourceInfo;
        return this;
    }

    public ChargingCaseInfo setCurrentWallpaper(ResourceInfo resourceInfo) {
        this.currentWallpaper = resourceInfo;
        return this;
    }

    public ChargingCaseInfo setFlashlightOn(boolean z4) {
        this.isFlashlightOn = z4;
        return this;
    }

    public ChargingCaseInfo setScreenInfo(ScreenInfo screenInfo) {
        this.screenInfo = screenInfo;
        return this;
    }

    public void setScreenSavers(List<ResourceInfo> list, boolean z4) {
        if (!z4) {
            this.screenSavers.clear();
            this.screenSavers.addAll(list);
            return;
        }
        for (ResourceInfo resourceInfo : list) {
            if (!this.screenSavers.contains(resourceInfo)) {
                list.add(resourceInfo);
            }
        }
    }

    public ChargingCaseInfo setSdkMessage(SDKMessage sDKMessage) {
        this.sdkMessage = sDKMessage;
        return this;
    }

    public void setWallpapers(List<ResourceInfo> list, boolean z4) {
        if (!z4) {
            this.wallpapers.clear();
            this.wallpapers.addAll(list);
            return;
        }
        for (ResourceInfo resourceInfo : list) {
            if (!this.wallpapers.contains(resourceInfo)) {
                this.wallpapers.add(resourceInfo);
            }
        }
    }

    public String toString() {
        return "ChargingCaseInfo{address='" + this.address + "', brightness=" + this.brightness + ", isFlashlightOn=" + this.isFlashlightOn + ", screenInfo=" + this.screenInfo + ", sdkMessage=" + this.sdkMessage + ", currentScreenSaver=" + this.currentScreenSaver + ", currentBootAnim=" + this.currentBootAnim + ", currentWallpaper=" + this.currentWallpaper + ", wallpapers=" + this.wallpapers + ", screenSavers=" + this.screenSavers + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.address);
        parcel.writeInt(this.brightness);
        parcel.writeByte(this.isFlashlightOn ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.screenInfo, i3);
        parcel.writeParcelable(this.sdkMessage, i3);
        parcel.writeParcelable(this.currentScreenSaver, i3);
        parcel.writeParcelable(this.currentBootAnim, i3);
        parcel.writeParcelable(this.currentWallpaper, i3);
        parcel.writeTypedList(this.wallpapers);
        parcel.writeTypedList(this.screenSavers);
    }

    public ChargingCaseInfo(Parcel parcel) {
        this.address = parcel.readString();
        this.brightness = parcel.readInt();
        this.isFlashlightOn = parcel.readByte() != 0;
        this.screenInfo = (ScreenInfo) parcel.readParcelable(ScreenInfo.class.getClassLoader());
        this.sdkMessage = (SDKMessage) parcel.readParcelable(SDKMessage.class.getClassLoader());
        this.currentScreenSaver = (ResourceInfo) parcel.readParcelable(ResourceInfo.class.getClassLoader());
        this.currentBootAnim = (ResourceInfo) parcel.readParcelable(ResourceInfo.class.getClassLoader());
        this.currentWallpaper = (ResourceInfo) parcel.readParcelable(ResourceInfo.class.getClassLoader());
        Parcelable.Creator<ResourceInfo> creator = ResourceInfo.CREATOR;
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        Objects.requireNonNull(arrayListCreateTypedArrayList);
        this.wallpapers = arrayListCreateTypedArrayList;
        ArrayList arrayListCreateTypedArrayList2 = parcel.createTypedArrayList(creator);
        Objects.requireNonNull(arrayListCreateTypedArrayList2);
        this.screenSavers = arrayListCreateTypedArrayList2;
    }

    public void setScreenSavers(List<ResourceInfo> list) {
        setScreenSavers(list, false);
    }

    public void setWallpapers(List<ResourceInfo> list) {
        setWallpapers(list, false);
    }
}
