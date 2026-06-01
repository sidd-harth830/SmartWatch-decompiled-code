package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.m6a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import titan.commons.BandMode;
import titan.commons.BatteryStatusMode;
import titan.commons.BindingStatus;
import titan.commons.DeviceInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class R3DeviceInfo implements DeviceInfo {
    private final int batteryLevel;

    @fkj
    private final BatteryStatusMode batteryStatus;

    @fkj
    private final BindingStatus bindingStatus;
    private final int deviceID;

    @fkj
    private final BandMode deviceRunningMode;

    @fkj
    private final String firmwareVersion;
    private final boolean hasDetailedVersion;
    private final boolean isBandRebooted;

    public /* synthetic */ R3DeviceInfo(int r2, String r3, BandMode r4, BatteryStatusMode r5, int r6, BindingStatus r7, boolean r8, boolean r9, int r10, DefaultConstructorMarker r11) {
        if ((r10 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r10 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r10 & 4) == 0) goto L12;
        r4 = BandMode.NONE;
    L12:
        if ((r10 & 8) == 0) goto L15;
        r5 = BatteryStatusMode.NONE;
    L15:
        if ((r10 & 16) == 0) goto L18;
        r6 = 0;
    L18:
        if ((r10 & 32) == 0) goto L21;
        r7 = BindingStatus.NONE;
    L21:
        if ((r10 & 64) == 0) goto L24;
        r8 = false;
    L24:
        if ((r10 & 128) == 0) goto L26;
        r9 = false;
    L26:
        this(r2, r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ R3DeviceInfo copy$default(R3DeviceInfo r0, int r1, String r2, BandMode r3, BatteryStatusMode r4, int r5, BindingStatus r6, boolean r7, boolean r8, int r9, Object r10) {
        if ((r9 & 1) == 0) goto L6;
        r1 = r0.deviceID;
    L6:
        if ((r9 & 2) == 0) goto L9;
        r2 = r0.firmwareVersion;
    L9:
        if ((r9 & 4) == 0) goto L12;
        r3 = r0.deviceRunningMode;
    L12:
        if ((r9 & 8) == 0) goto L15;
        r4 = r0.batteryStatus;
    L15:
        if ((r9 & 16) == 0) goto L18;
        r5 = r0.batteryLevel;
    L18:
        if ((r9 & 32) == 0) goto L21;
        r6 = r0.bindingStatus;
    L21:
        if ((r9 & 64) == 0) goto L24;
        r7 = r0.isBandRebooted;
    L24:
        if ((r9 & 128) == 0) goto L26;
        r8 = r0.hasDetailedVersion;
    L26:
        boolean r92 = r7;
        boolean r102 = r8;
        int r72 = r5;
        BindingStatus r82 = r6;
        BandMode r52 = r3;
        BatteryStatusMode r62 = r4;
        return r0.copy(r1, r2, r52, r62, r72, r82, r92, r102);
    }

    public final int component1() {
        return this.deviceID;
    }

    @fkj
    public final String component2() {
        return this.firmwareVersion;
    }

    @fkj
    public final BandMode component3() {
        return this.deviceRunningMode;
    }

    @fkj
    public final BatteryStatusMode component4() {
        return this.batteryStatus;
    }

    public final int component5() {
        return this.batteryLevel;
    }

    @fkj
    public final BindingStatus component6() {
        return this.bindingStatus;
    }

    public final boolean component7() {
        return this.isBandRebooted;
    }

    public final boolean component8() {
        return this.hasDetailedVersion;
    }

    @fkj
    public final R3DeviceInfo copy(int r1, @fkj String r2, @fkj BandMode r3, @fkj BatteryStatusMode r4, int r5, @fkj BindingStatus r6, boolean r7, boolean r8) {
        r2.getClass();
        r3.getClass();
        r4.getClass();
        r6.getClass();
        return new R3DeviceInfo(r1, r2, r3, r4, r5, r6, r7, r8);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof R3DeviceInfo) == true) goto L8;
        return false;
    L8:
        R3DeviceInfo r52 = (R3DeviceInfo) r5;
        if (this.deviceID == r52.deviceID) goto L12;
        return false;
    L12:
        if (Intrinsics.areEqual(this.firmwareVersion, r52.firmwareVersion) == true) goto L15;
        return false;
    L15:
        if (this.deviceRunningMode == r52.deviceRunningMode) goto L18;
        return false;
    L18:
        if (this.batteryStatus == r52.batteryStatus) goto L21;
        return false;
    L21:
        if (this.batteryLevel == r52.batteryLevel) goto L24;
        return false;
    L24:
        if (this.bindingStatus == r52.bindingStatus) goto L27;
        return false;
    L27:
        if (this.isBandRebooted == r52.isBandRebooted) goto L30;
        return false;
    L30:
        if (this.hasDetailedVersion == r52.hasDetailedVersion) goto L32;
        return false;
    L32:
        return true;
    }

    public final int getBatteryLevel() {
        return this.batteryLevel;
    }

    @fkj
    public final BatteryStatusMode getBatteryStatus() {
        return this.batteryStatus;
    }

    @fkj
    public final BindingStatus getBindingStatus() {
        return this.bindingStatus;
    }

    public final int getDeviceID() {
        return this.deviceID;
    }

    @fkj
    public final BandMode getDeviceRunningMode() {
        return this.deviceRunningMode;
    }

    @fkj
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public final boolean getHasDetailedVersion() {
        return this.hasDetailedVersion;
    }

    public int hashCode() {
        return (((((((((((((this.deviceID * 31) + this.firmwareVersion.hashCode()) * 31) + this.deviceRunningMode.hashCode()) * 31) + this.batteryStatus.hashCode()) * 31) + this.batteryLevel) * 31) + this.bindingStatus.hashCode()) * 31) + m6a.a(this.isBandRebooted)) * 31) + m6a.a(this.hasDetailedVersion);
    }

    public final boolean isBandRebooted() {
        return this.isBandRebooted;
    }

    @fkj
    public String toString() {
        return "R3DeviceInfo(deviceID=" + this.deviceID + ", firmwareVersion=" + this.firmwareVersion + ", deviceRunningMode=" + this.deviceRunningMode + ", batteryStatus=" + this.batteryStatus + ", batteryLevel=" + this.batteryLevel + ", bindingStatus=" + this.bindingStatus + ", isBandRebooted=" + this.isBandRebooted + ", hasDetailedVersion=" + this.hasDetailedVersion + ")";
    }

    public R3DeviceInfo(int r1, @fkj String r2, @fkj BandMode r3, @fkj BatteryStatusMode r4, int r5, @fkj BindingStatus r6, boolean r7, boolean r8) {
        r2.getClass();
        r3.getClass();
        r4.getClass();
        r6.getClass();
        this.deviceID = r1;
        this.firmwareVersion = r2;
        this.deviceRunningMode = r3;
        this.batteryStatus = r4;
        this.batteryLevel = r5;
        this.bindingStatus = r6;
        this.isBandRebooted = r7;
        this.hasDetailedVersion = r8;
    }

    public R3DeviceInfo() {
        int r1 = 0;
        String r2 = null;
        BandMode r3 = null;
        BatteryStatusMode r4 = null;
        int r5 = 0;
        BindingStatus r6 = null;
        boolean r7 = false;
        boolean r8 = false;
        this(r1, r2, r3, r4, r5, r6, r7, r8, 255, null);
    }
}