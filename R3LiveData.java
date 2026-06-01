package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.i82;
import java.util.HashMap;
import titan.commons.CommonKt;
import titan.core.products.BaseParser;

/* JADX INFO: loaded from: classes7.dex */
public final class R3LiveData {
    private final long activeTime;
    private final long calories;
    private final long distance;
    private final int hr;
    private final long steps;

    public static final class Parser implements BaseParser {
        private R3LiveData model;

        public Parser() {
        }

        @Override // titan.core.products.BaseParser
        public void parse(@fkj HashMap<Integer, byte[]> r20) {
            r20.getClass();
            byte[] r1 = r20.get(0);
            if (r1 == null) goto L6;
            R3LiveData r2 = new R3LiveData(CommonKt.toLong$default(new byte[]{r1[2], r1[3], r1[4], r1[5]}, false, 1, null), CommonKt.toLong$default(new byte[]{r1[6], r1[7], r1[8], r1[9]}, false, 1, null), CommonKt.toLong$default(new byte[]{r1[10], r1[11], r1[12], r1[13]}, false, 1, null), CommonKt.toLong$default(new byte[]{r1[14], r1[15], r1[16], r1[17]}, false, 1, null), CommonKt.asInt(r1[18]));
            this.model = r2;
            System.out.println(r2.toString());
            return;
        }
    }

    public R3LiveData(long r1, long r3, long r5, long r7, int r9) {
        this.steps = r1;
        this.calories = r3;
        this.distance = r5;
        this.activeTime = r7;
        this.hr = r9;
    }

    public static /* synthetic */ R3LiveData copy$default(R3LiveData r10, long r11, long r13, long r15, long r17, int r19, int r20, Object r21) {
        if ((r20 & 1) == 0) goto L5;
        r11 = r10.steps;
    L5:
        long r1 = r11;
        if ((r20 & 2) == 0) goto L8;
        r13 = r10.calories;
    L8:
        long r3 = r13;
        if ((r20 & 4) == 0) goto L11;
        long r5 = r10.distance;
    L13:
        if ((r20 & 8) == 0) goto L15;
        long r7 = r10.activeTime;
    L17:
        if ((r20 & 16) == 0) goto L20;
        int r9 = r10.hr;
    L22:
        return r10.copy(r1, r3, r5, r7, r9);
    L20:
        r9 = r19;
        goto L22
    L15:
        r7 = r17;
        goto L17
    L11:
        r5 = r15;
        goto L13
    }

    public final long component1() {
        return this.steps;
    }

    public final long component2() {
        return this.calories;
    }

    public final long component3() {
        return this.distance;
    }

    public final long component4() {
        return this.activeTime;
    }

    public final int component5() {
        return this.hr;
    }

    @fkj
    public final R3LiveData copy(long r1, long r3, long r5, long r7, int r9) {
        return new R3LiveData(r1, r3, r5, r7, r9);
    }

    public boolean equals(@gpj Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof R3LiveData) == true) goto L8;
        return false;
    L8:
        R3LiveData r82 = (R3LiveData) r8;
        if (this.steps == r82.steps) goto L12;
        return false;
    L12:
        if (this.calories == r82.calories) goto L15;
        return false;
    L15:
        if (this.distance == r82.distance) goto L18;
        return false;
    L18:
        if (this.activeTime == r82.activeTime) goto L21;
        return false;
    L21:
        if (this.hr == r82.hr) goto L23;
        return false;
    L23:
        return true;
    }

    public final long getActiveTime() {
        return this.activeTime;
    }

    public final long getCalories() {
        return this.calories;
    }

    public final long getDistance() {
        return this.distance;
    }

    public final int getHr() {
        return this.hr;
    }

    public final long getSteps() {
        return this.steps;
    }

    public int hashCode() {
        return (((((((i82.a(this.steps) * 31) + i82.a(this.calories)) * 31) + i82.a(this.distance)) * 31) + i82.a(this.activeTime)) * 31) + this.hr;
    }

    @fkj
    public String toString() {
        return "R3LiveData(steps=" + this.steps + ", calories=" + this.calories + ", distance=" + this.distance + ", activeTime=" + this.activeTime + ", hr=" + this.hr + ")";
    }
}