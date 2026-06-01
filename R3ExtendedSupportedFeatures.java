package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.m6a;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import titan.commons.LangSupport;
import titan.commons.SupportedFeatures;

/* JADX INFO: loaded from: classes7.dex */
public final class R3ExtendedSupportedFeatures implements SupportedFeatures {
    private final boolean brightnessLevelAdjustment;
    private final boolean gpsFunction;

    @fkj
    private final ArrayList<LangSupport> langSupport;
    private final boolean sleepTimePeriodSettings;

    public R3ExtendedSupportedFeatures(boolean r1, boolean r2, boolean r3, @fkj ArrayList<LangSupport> r4) {
        r4.getClass();
        this.gpsFunction = r1;
        this.sleepTimePeriodSettings = r2;
        this.brightnessLevelAdjustment = r3;
        this.langSupport = r4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ R3ExtendedSupportedFeatures copy$default(R3ExtendedSupportedFeatures r0, boolean r1, boolean r2, boolean r3, ArrayList r4, int r5, Object r6) {
        if ((r5 & 1) == 0) goto L6;
        r1 = r0.gpsFunction;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r2 = r0.sleepTimePeriodSettings;
    L9:
        if ((r5 & 4) == 0) goto L12;
        r3 = r0.brightnessLevelAdjustment;
    L12:
        if ((r5 & 8) == 0) goto L15;
        r4 = r0.langSupport;
    L15:
        return r0.copy(r1, r2, r3, r4);
    }

    public final boolean component1() {
        return this.gpsFunction;
    }

    public final boolean component2() {
        return this.sleepTimePeriodSettings;
    }

    public final boolean component3() {
        return this.brightnessLevelAdjustment;
    }

    @fkj
    public final ArrayList<LangSupport> component4() {
        return this.langSupport;
    }

    @fkj
    public final R3ExtendedSupportedFeatures copy(boolean r1, boolean r2, boolean r3, @fkj ArrayList<LangSupport> r4) {
        r4.getClass();
        return new R3ExtendedSupportedFeatures(r1, r2, r3, r4);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof R3ExtendedSupportedFeatures) == true) goto L8;
        return false;
    L8:
        R3ExtendedSupportedFeatures r52 = (R3ExtendedSupportedFeatures) r5;
        if (this.gpsFunction == r52.gpsFunction) goto L12;
        return false;
    L12:
        if (this.sleepTimePeriodSettings == r52.sleepTimePeriodSettings) goto L15;
        return false;
    L15:
        if (this.brightnessLevelAdjustment == r52.brightnessLevelAdjustment) goto L18;
        return false;
    L18:
        if (Intrinsics.areEqual(this.langSupport, r52.langSupport) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final boolean getBrightnessLevelAdjustment() {
        return this.brightnessLevelAdjustment;
    }

    public final boolean getGpsFunction() {
        return this.gpsFunction;
    }

    @fkj
    public final ArrayList<LangSupport> getLangSupport() {
        return this.langSupport;
    }

    public final boolean getSleepTimePeriodSettings() {
        return this.sleepTimePeriodSettings;
    }

    public int hashCode() {
        return (((((m6a.a(this.gpsFunction) * 31) + m6a.a(this.sleepTimePeriodSettings)) * 31) + m6a.a(this.brightnessLevelAdjustment)) * 31) + this.langSupport.hashCode();
    }

    @fkj
    public String toString() {
        return "R3ExtendedSupportedFeatures(gpsFunction=" + this.gpsFunction + ", sleepTimePeriodSettings=" + this.sleepTimePeriodSettings + ", brightnessLevelAdjustment=" + this.brightnessLevelAdjustment + ", langSupport=" + this.langSupport + ")";
    }

    public /* synthetic */ R3ExtendedSupportedFeatures(boolean r1, boolean r2, boolean r3, ArrayList r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = new ArrayList();
    L5:
        this(r1, r2, r3, r4);
    }
}