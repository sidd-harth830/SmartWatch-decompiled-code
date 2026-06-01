package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.i82;
import java.util.Date;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;
import titan.commons.CoreSleep;

/* JADX INFO: loaded from: classes7.dex */
public final class R3Sleep implements CoreSleep {
    private final int awakeCount;

    @fkj
    private final Date date;
    private final int deepCount;
    private final long deepMinutes;

    @fkj
    private TreeMap<Long, R3SleepItem> details;
    private final int endHour;
    private final int endMinute;
    private final int lightCount;
    private final long lightMinutes;
    private final int packets;
    private final long sleepEndingTime;
    private final int sleepSlotSize;
    private final long sleepStartingTime;
    private final int totalMin;

    public R3Sleep(@fkj Date r1, int r2, int r3, long r4, long r6, int r8, int r9, int r10, int r11, int r12, int r13, long r14, long r16, @fkj TreeMap<Long, R3SleepItem> r18) {
        r1.getClass();
        r18.getClass();
        this.date = r1;
        this.endHour = r2;
        this.endMinute = r3;
        this.sleepStartingTime = r4;
        this.sleepEndingTime = r6;
        this.totalMin = r8;
        this.sleepSlotSize = r9;
        this.packets = r10;
        this.lightCount = r11;
        this.deepCount = r12;
        this.awakeCount = r13;
        this.lightMinutes = r14;
        this.deepMinutes = r16;
        this.details = r18;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ R3Sleep copy$default(R3Sleep r16, Date r17, int r18, int r19, long r20, long r22, int r24, int r25, int r26, int r27, int r28, int r29, long r30, long r32, TreeMap r34, int r35, Object r36) {
        if ((r35 & 1) == 0) goto L5;
        Date r2 = r16.date;
    L7:
        if ((r35 & 2) == 0) goto L9;
        int r3 = r16.endHour;
    L11:
        if ((r35 & 4) == 0) goto L13;
        int r4 = r16.endMinute;
    L15:
        if ((r35 & 8) == 0) goto L17;
        long r5 = r16.sleepStartingTime;
    L19:
        if ((r35 & 16) == 0) goto L21;
        long r7 = r16.sleepEndingTime;
    L23:
        if ((r35 & 32) == 0) goto L25;
        int r9 = r16.totalMin;
    L27:
        if ((r35 & 64) == 0) goto L29;
        int r10 = r16.sleepSlotSize;
    L31:
        if ((r35 & 128) == 0) goto L33;
        int r11 = r16.packets;
    L35:
        if ((r35 & 256) == 0) goto L37;
        int r12 = r16.lightCount;
    L39:
        if ((r35 & 512) == 0) goto L41;
        int r13 = r16.deepCount;
    L43:
        if ((r35 & 1024) == 0) goto L45;
        int r14 = r16.awakeCount;
    L46:
        Date r172 = r2;
        int r182 = r3;
        if ((r35 & 2048) == 0) goto L49;
        long r23 = r16.lightMinutes;
    L50:
        long r192 = r23;
        if ((r35 & 4096) == 0) goto L53;
        long r210 = r16.deepMinutes;
    L55:
        if ((r35 & 8192) == 0) goto L58;
        TreeMap r352 = r16.details;
    L60:
        return r16.copy(r172, r182, r4, r5, r7, r9, r10, r11, r12, r13, r14, r192, r210, r352);
    L58:
        r352 = r34;
        goto L60
    L53:
        r210 = r32;
        goto L55
    L49:
        r23 = r30;
        goto L50
    L45:
        r14 = r29;
        goto L46
    L41:
        r13 = r28;
        goto L43
    L37:
        r12 = r27;
        goto L39
    L33:
        r11 = r26;
        goto L35
    L29:
        r10 = r25;
        goto L31
    L25:
        r9 = r24;
        goto L27
    L21:
        r7 = r22;
        goto L23
    L17:
        r5 = r20;
        goto L19
    L13:
        r4 = r19;
        goto L15
    L9:
        r3 = r18;
        goto L11
    L5:
        r2 = r17;
        goto L7
    }

    @fkj
    public final Date component1() {
        return this.date;
    }

    public final int component10() {
        return this.deepCount;
    }

    public final int component11() {
        return this.awakeCount;
    }

    public final long component12() {
        return this.lightMinutes;
    }

    public final long component13() {
        return this.deepMinutes;
    }

    @fkj
    public final TreeMap<Long, R3SleepItem> component14() {
        return this.details;
    }

    public final int component2() {
        return this.endHour;
    }

    public final int component3() {
        return this.endMinute;
    }

    public final long component4() {
        return this.sleepStartingTime;
    }

    public final long component5() {
        return this.sleepEndingTime;
    }

    public final int component6() {
        return this.totalMin;
    }

    public final int component7() {
        return this.sleepSlotSize;
    }

    public final int component8() {
        return this.packets;
    }

    public final int component9() {
        return this.lightCount;
    }

    @fkj
    public final R3Sleep copy(@fkj Date r20, int r21, int r22, long r23, long r25, int r27, int r28, int r29, int r30, int r31, int r32, long r33, long r35, @fkj TreeMap<Long, R3SleepItem> r37) {
        r20.getClass();
        r37.getClass();
        return new R3Sleep(r20, r21, r22, r23, r25, r27, r28, r29, r30, r31, r32, r33, r35, r37);
    }

    public boolean equals(@gpj Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof R3Sleep) == true) goto L8;
        return false;
    L8:
        R3Sleep r82 = (R3Sleep) r8;
        if (Intrinsics.areEqual(this.date, r82.date) == true) goto L12;
        return false;
    L12:
        if (this.endHour == r82.endHour) goto L15;
        return false;
    L15:
        if (this.endMinute == r82.endMinute) goto L18;
        return false;
    L18:
        if (this.sleepStartingTime == r82.sleepStartingTime) goto L21;
        return false;
    L21:
        if (this.sleepEndingTime == r82.sleepEndingTime) goto L24;
        return false;
    L24:
        if (this.totalMin == r82.totalMin) goto L27;
        return false;
    L27:
        if (this.sleepSlotSize == r82.sleepSlotSize) goto L30;
        return false;
    L30:
        if (this.packets == r82.packets) goto L33;
        return false;
    L33:
        if (this.lightCount == r82.lightCount) goto L36;
        return false;
    L36:
        if (this.deepCount == r82.deepCount) goto L39;
        return false;
    L39:
        if (this.awakeCount == r82.awakeCount) goto L42;
        return false;
    L42:
        if (this.lightMinutes == r82.lightMinutes) goto L45;
        return false;
    L45:
        if (this.deepMinutes == r82.deepMinutes) goto L48;
        return false;
    L48:
        if (Intrinsics.areEqual(this.details, r82.details) == true) goto L50;
        return false;
    L50:
        return true;
    }

    public final int getAwakeCount() {
        return this.awakeCount;
    }

    @fkj
    public final Date getDate() {
        return this.date;
    }

    public final int getDeepCount() {
        return this.deepCount;
    }

    public final long getDeepMinutes() {
        return this.deepMinutes;
    }

    @fkj
    public final TreeMap<Long, R3SleepItem> getDetails() {
        return this.details;
    }

    public final int getEndHour() {
        return this.endHour;
    }

    public final int getEndMinute() {
        return this.endMinute;
    }

    public final int getLightCount() {
        return this.lightCount;
    }

    public final long getLightMinutes() {
        return this.lightMinutes;
    }

    public final int getPackets() {
        return this.packets;
    }

    public final long getSleepEndingTime() {
        return this.sleepEndingTime;
    }

    public final int getSleepSlotSize() {
        return this.sleepSlotSize;
    }

    public final long getSleepStartingTime() {
        return this.sleepStartingTime;
    }

    public final int getTotalMin() {
        return this.totalMin;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((this.date.hashCode() * 31) + this.endHour) * 31) + this.endMinute) * 31) + i82.a(this.sleepStartingTime)) * 31) + i82.a(this.sleepEndingTime)) * 31) + this.totalMin) * 31) + this.sleepSlotSize) * 31) + this.packets) * 31) + this.lightCount) * 31) + this.deepCount) * 31) + this.awakeCount) * 31) + i82.a(this.lightMinutes)) * 31) + i82.a(this.deepMinutes)) * 31) + this.details.hashCode();
    }

    public final void setDetails(@fkj TreeMap<Long, R3SleepItem> r1) {
        r1.getClass();
        this.details = r1;
    }

    @fkj
    public String toString() {
        return "R3Sleep(date=" + this.date + ", endHour=" + this.endHour + ", endMinute=" + this.endMinute + ", sleepStartingTime=" + this.sleepStartingTime + ", sleepEndingTime=" + this.sleepEndingTime + ", totalMin=" + this.totalMin + ", sleepSlotSize=" + this.sleepSlotSize + ", packets=" + this.packets + ", lightCount=" + this.lightCount + ", deepCount=" + this.deepCount + ", awakeCount=" + this.awakeCount + ", lightMinutes=" + this.lightMinutes + ", deepMinutes=" + this.deepMinutes + ", details=" + this.details + ")";
    }
}