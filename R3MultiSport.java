package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.i82;
import java.util.Date;
import java.util.TreeMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import titan.commons.CoreMultiSport;
import titan.commons.controller.MultiSportInfo;

/* JADX INFO: loaded from: classes7.dex */
public final class R3MultiSport implements CoreMultiSport {
    private final int aerobicExerciseTime;
    private final int avgHR;
    private final long calories;
    private final int dataIntervalInMins;

    @fkj
    private final Date date;

    @fkj
    private final TreeMap<Integer, Integer> details;
    private final long distance;
    private final long duration;
    private final int extremeExerciseTime;
    private final int fatBurningTime;
    private final int hrCount;
    private final int hrIntervalInSec;
    private final int maxHR;
    private final int packets;

    @fkj
    private final MultiSportInfo sportInfo;
    private final long steps;

    public R3MultiSport(@fkj Date r1, int r2, int r3, int r4, int r5, @fkj MultiSportInfo r6, long r7, long r9, long r11, long r13, int r15, int r16, int r17, int r18, int r19, @fkj TreeMap<Integer, Integer> r20) {
        r1.getClass();
        r6.getClass();
        r20.getClass();
        this.date = r1;
        this.dataIntervalInMins = r2;
        this.hrIntervalInSec = r3;
        this.hrCount = r4;
        this.packets = r5;
        this.sportInfo = r6;
        this.steps = r7;
        this.duration = r9;
        this.calories = r11;
        this.distance = r13;
        this.avgHR = r15;
        this.maxHR = r16;
        this.fatBurningTime = r17;
        this.aerobicExerciseTime = r18;
        this.extremeExerciseTime = r19;
        this.details = r20;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ R3MultiSport copy$default(R3MultiSport r17, Date r18, int r19, int r20, int r21, int r22, MultiSportInfo r23, long r24, long r26, long r28, long r30, int r32, int r33, int r34, int r35, int r36, TreeMap r37, int r38, Object r39) {
        if ((r38 & 1) == 0) goto L5;
        Date r2 = r17.date;
    L7:
        if ((r38 & 2) == 0) goto L9;
        int r3 = r17.dataIntervalInMins;
    L11:
        if ((r38 & 4) == 0) goto L13;
        int r4 = r17.hrIntervalInSec;
    L15:
        if ((r38 & 8) == 0) goto L17;
        int r5 = r17.hrCount;
    L19:
        if ((r38 & 16) == 0) goto L21;
        int r6 = r17.packets;
    L23:
        if ((r38 & 32) == 0) goto L25;
        MultiSportInfo r7 = r17.sportInfo;
    L27:
        if ((r38 & 64) == 0) goto L29;
        long r8 = r17.steps;
    L31:
        if ((r38 & 128) == 0) goto L33;
        long r10 = r17.duration;
    L35:
        if ((r38 & 256) == 0) goto L37;
        long r12 = r17.calories;
    L39:
        if ((r38 & 512) == 0) goto L41;
        long r14 = r17.distance;
    L42:
        Date r182 = r2;
        if ((r38 & 1024) == 0) goto L45;
        int r25 = r17.avgHR;
    L46:
        int r192 = r25;
        if ((r38 & 2048) == 0) goto L49;
        int r27 = r17.maxHR;
    L50:
        int r202 = r27;
        if ((r38 & 4096) == 0) goto L53;
        int r29 = r17.fatBurningTime;
    L54:
        int r212 = r29;
        if ((r38 & 8192) == 0) goto L57;
        int r210 = r17.aerobicExerciseTime;
    L58:
        int r222 = r210;
        if ((r38 & 16384) == 0) goto L61;
        int r211 = r17.extremeExerciseTime;
    L63:
        if ((r38 & 32768) == 0) goto L66;
        TreeMap r382 = r17.details;
    L68:
        return r17.copy(r182, r3, r4, r5, r6, r7, r8, r10, r12, r14, r192, r202, r212, r222, r211, r382);
    L66:
        r382 = r37;
        goto L68
    L61:
        r211 = r36;
        goto L63
    L57:
        r210 = r35;
        goto L58
    L53:
        r29 = r34;
        goto L54
    L49:
        r27 = r33;
        goto L50
    L45:
        r25 = r32;
        goto L46
    L41:
        r14 = r30;
        goto L42
    L37:
        r12 = r28;
        goto L39
    L33:
        r10 = r26;
        goto L35
    L29:
        r8 = r24;
        goto L31
    L25:
        r7 = r23;
        goto L27
    L21:
        r6 = r22;
        goto L23
    L17:
        r5 = r21;
        goto L19
    L13:
        r4 = r20;
        goto L15
    L9:
        r3 = r19;
        goto L11
    L5:
        r2 = r18;
        goto L7
    }

    @fkj
    public final Date component1() {
        return this.date;
    }

    public final long component10() {
        return this.distance;
    }

    public final int component11() {
        return this.avgHR;
    }

    public final int component12() {
        return this.maxHR;
    }

    public final int component13() {
        return this.fatBurningTime;
    }

    public final int component14() {
        return this.aerobicExerciseTime;
    }

    public final int component15() {
        return this.extremeExerciseTime;
    }

    @fkj
    public final TreeMap<Integer, Integer> component16() {
        return this.details;
    }

    public final int component2() {
        return this.dataIntervalInMins;
    }

    public final int component3() {
        return this.hrIntervalInSec;
    }

    public final int component4() {
        return this.hrCount;
    }

    public final int component5() {
        return this.packets;
    }

    @fkj
    public final MultiSportInfo component6() {
        return this.sportInfo;
    }

    public final long component7() {
        return this.steps;
    }

    public final long component8() {
        return this.duration;
    }

    public final long component9() {
        return this.calories;
    }

    @fkj
    public final R3MultiSport copy(@fkj Date r22, int r23, int r24, int r25, int r26, @fkj MultiSportInfo r27, long r28, long r30, long r32, long r34, int r36, int r37, int r38, int r39, int r40, @fkj TreeMap<Integer, Integer> r41) {
        r22.getClass();
        r27.getClass();
        r41.getClass();
        return new R3MultiSport(r22, r23, r24, r25, r26, r27, r28, r30, r32, r34, r36, r37, r38, r39, r40, r41);
    }

    public boolean equals(@gpj Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof R3MultiSport) == true) goto L8;
        return false;
    L8:
        R3MultiSport r82 = (R3MultiSport) r8;
        if (Intrinsics.areEqual(this.date, r82.date) == true) goto L12;
        return false;
    L12:
        if (this.dataIntervalInMins == r82.dataIntervalInMins) goto L15;
        return false;
    L15:
        if (this.hrIntervalInSec == r82.hrIntervalInSec) goto L18;
        return false;
    L18:
        if (this.hrCount == r82.hrCount) goto L21;
        return false;
    L21:
        if (this.packets == r82.packets) goto L24;
        return false;
    L24:
        if (Intrinsics.areEqual(this.sportInfo, r82.sportInfo) == true) goto L27;
        return false;
    L27:
        if (this.steps == r82.steps) goto L30;
        return false;
    L30:
        if (this.duration == r82.duration) goto L33;
        return false;
    L33:
        if (this.calories == r82.calories) goto L36;
        return false;
    L36:
        if (this.distance == r82.distance) goto L39;
        return false;
    L39:
        if (this.avgHR == r82.avgHR) goto L42;
        return false;
    L42:
        if (this.maxHR == r82.maxHR) goto L45;
        return false;
    L45:
        if (this.fatBurningTime == r82.fatBurningTime) goto L48;
        return false;
    L48:
        if (this.aerobicExerciseTime == r82.aerobicExerciseTime) goto L51;
        return false;
    L51:
        if (this.extremeExerciseTime == r82.extremeExerciseTime) goto L54;
        return false;
    L54:
        if (Intrinsics.areEqual(this.details, r82.details) == true) goto L56;
        return false;
    L56:
        return true;
    }

    public final int getAerobicExerciseTime() {
        return this.aerobicExerciseTime;
    }

    public final int getAvgHR() {
        return this.avgHR;
    }

    public final long getCalories() {
        return this.calories;
    }

    public final int getDataIntervalInMins() {
        return this.dataIntervalInMins;
    }

    @fkj
    public final Date getDate() {
        return this.date;
    }

    @fkj
    public final TreeMap<Integer, Integer> getDetails() {
        return this.details;
    }

    public final long getDistance() {
        return this.distance;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getExtremeExerciseTime() {
        return this.extremeExerciseTime;
    }

    public final int getFatBurningTime() {
        return this.fatBurningTime;
    }

    public final int getHrCount() {
        return this.hrCount;
    }

    public final int getHrIntervalInSec() {
        return this.hrIntervalInSec;
    }

    public final int getMaxHR() {
        return this.maxHR;
    }

    public final int getPackets() {
        return this.packets;
    }

    @fkj
    public final MultiSportInfo getSportInfo() {
        return this.sportInfo;
    }

    public final long getSteps() {
        return this.steps;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.date.hashCode() * 31) + this.dataIntervalInMins) * 31) + this.hrIntervalInSec) * 31) + this.hrCount) * 31) + this.packets) * 31) + this.sportInfo.hashCode()) * 31) + i82.a(this.steps)) * 31) + i82.a(this.duration)) * 31) + i82.a(this.calories)) * 31) + i82.a(this.distance)) * 31) + this.avgHR) * 31) + this.maxHR) * 31) + this.fatBurningTime) * 31) + this.aerobicExerciseTime) * 31) + this.extremeExerciseTime) * 31) + this.details.hashCode();
    }

    @fkj
    public String toString() {
        return "R3MultiSport(date=" + this.date + ", dataIntervalInMins=" + this.dataIntervalInMins + ", hrIntervalInSec=" + this.hrIntervalInSec + ", hrCount=" + this.hrCount + ", packets=" + this.packets + ", sportInfo=" + this.sportInfo + ", steps=" + this.steps + ", duration=" + this.duration + ", calories=" + this.calories + ", distance=" + this.distance + ", avgHR=" + this.avgHR + ", maxHR=" + this.maxHR + ", fatBurningTime=" + this.fatBurningTime + ", aerobicExerciseTime=" + this.aerobicExerciseTime + ", extremeExerciseTime=" + this.extremeExerciseTime + ", details=" + this.details + ")";
    }

    public /* synthetic */ R3MultiSport(Date r23, int r24, int r25, int r26, int r27, MultiSportInfo r28, long r29, long r31, long r33, long r35, int r37, int r38, int r39, int r40, int r41, TreeMap r42, int r43, DefaultConstructorMarker r44) {
        if ((r43 & 32768) == 0) goto L6;
        TreeMap r21 = new TreeMap();
    L7:
        this(r23, r24, r25, r26, r27, r28, r29, r31, r33, r35, r37, r38, r39, r40, r41, r21);
        return;
    L6:
        r21 = r42;
        goto L7
    }
}