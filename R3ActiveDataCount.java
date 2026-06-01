package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class R3ActiveDataCount {
    private final int heartRate;
    private final int sleep;
    private final int steps;

    public /* synthetic */ R3ActiveDataCount(int r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = 0;
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = 0;
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = 0;
    L11:
        this(r2, r3, r4);
    }

    public static /* synthetic */ R3ActiveDataCount copy$default(R3ActiveDataCount r0, int r1, int r2, int r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.steps;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.sleep;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.heartRate;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final int component1() {
        return this.steps;
    }

    public final int component2() {
        return this.sleep;
    }

    public final int component3() {
        return this.heartRate;
    }

    @fkj
    public final R3ActiveDataCount copy(int r1, int r2, int r3) {
        return new R3ActiveDataCount(r1, r2, r3);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof R3ActiveDataCount) == true) goto L8;
        return false;
    L8:
        R3ActiveDataCount r52 = (R3ActiveDataCount) r5;
        if (this.steps == r52.steps) goto L12;
        return false;
    L12:
        if (this.sleep == r52.sleep) goto L15;
        return false;
    L15:
        if (this.heartRate == r52.heartRate) goto L17;
        return false;
    L17:
        return true;
    }

    public final int getHeartRate() {
        return this.heartRate;
    }

    public final int getSleep() {
        return this.sleep;
    }

    public final int getSteps() {
        return this.steps;
    }

    public int hashCode() {
        return (((this.steps * 31) + this.sleep) * 31) + this.heartRate;
    }

    @fkj
    public String toString() {
        return "R3ActiveDataCount(steps=" + this.steps + ", sleep=" + this.sleep + ", heartRate=" + this.heartRate + ")";
    }

    public R3ActiveDataCount(int r1, int r2, int r3) {
        this.steps = r1;
        this.sleep = r2;
        this.heartRate = r3;
    }

    public R3ActiveDataCount() {
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
        this(r1, r2, r3, 7, null);
    }
}