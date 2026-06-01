package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import titan.commons.CoreSleepMode;

/* JADX INFO: loaded from: classes2.dex */
public final class R3SleepItem {
    private final int duration;

    @fkj
    private final CoreSleepMode sleepMode;

    public R3SleepItem(int r1, @fkj CoreSleepMode r2) {
        r2.getClass();
        this.duration = r1;
        this.sleepMode = r2;
    }

    public static /* synthetic */ R3SleepItem copy$default(R3SleepItem r0, int r1, CoreSleepMode r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.duration;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.sleepMode;
    L9:
        return r0.copy(r1, r2);
    }

    public final int component1() {
        return this.duration;
    }

    @fkj
    public final CoreSleepMode component2() {
        return this.sleepMode;
    }

    @fkj
    public final R3SleepItem copy(int r1, @fkj CoreSleepMode r2) {
        r2.getClass();
        return new R3SleepItem(r1, r2);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof R3SleepItem) == true) goto L8;
        return false;
    L8:
        R3SleepItem r52 = (R3SleepItem) r5;
        if (this.duration == r52.duration) goto L12;
        return false;
    L12:
        if (this.sleepMode == r52.sleepMode) goto L14;
        return false;
    L14:
        return true;
    }

    public final int getDuration() {
        return this.duration;
    }

    @fkj
    public final CoreSleepMode getSleepMode() {
        return this.sleepMode;
    }

    public int hashCode() {
        return (this.duration * 31) + this.sleepMode.hashCode();
    }

    @fkj
    public String toString() {
        return "R3SleepItem(duration=" + this.duration + ", sleepMode=" + this.sleepMode + ")";
    }
}