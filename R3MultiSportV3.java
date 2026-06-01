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
public final class R3MultiSportV3 implements CoreMultiSport {
    private final int activityInterval;
    private final int aerobicExerciseTime;
    private final int avgHR;

    @fkj
    private final TreeMap<Integer, Integer> calorieDetails;
    private final long calories;

    @fkj
    private final Date date;
    private final long distance;

    @fkj
    private final TreeMap<Integer, Integer> distanceDetails;
    private final long duration;
    private final int extremeExerciseTime;
    private final int fatBurningTime;
    private final int hrCount;

    @fkj
    private final TreeMap<Integer, Integer> hrDetails;
    private final int hrIntervalInSec;
    private final int maxHR;
    private final int packets;

    @fkj
    private final MultiSportInfo sportInfo;
    private final long steps;

    @fkj
    private final TreeMap<Integer, Integer> stepsDetails;

    public /* synthetic */ R3MultiSportV3(Date r26, int r27, int r28, int r29, int r30, MultiSportInfo r31, long r32, long r34, long r36, long r38, int r40, int r41, int r42, int r43, int r44, TreeMap r45, TreeMap r46, TreeMap r47, TreeMap r48, int r49, DefaultConstructorMarker r50) {
        if ((r49 & 32768) == 0) goto L5;
        TreeMap r21 = new TreeMap();
    L7:
        if ((r49 & 65536) == 0) goto L9;
        TreeMap r22 = new TreeMap();
    L11:
        if ((r49 & 131072) == 0) goto L13;
        TreeMap r23 = new TreeMap();
    L15:
        if ((r49 & 262144) == 0) goto L18;
        TreeMap r24 = new TreeMap();
    L19:
        this(r26, r27, r28, r29, r30, r31, r32, r34, r36, r38, r40, r41, r42, r43, r44, r21, r22, r23, r24);
        return;
    L18:
        r24 = r48;
        goto L19
    L13:
        r23 = r47;
        goto L15
    L9:
        r22 = r46;
        goto L11
    L5:
        r21 = r45;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ R3MultiSportV3 copy$default(R3MultiSportV3 r17, Date r18, int r19, int r20, int r21, int r22, MultiSportInfo r23, long r24, long r26, long r28, long r30, int r32, int r33, int r34, int r35, int r36, TreeMap r37, TreeMap r38, TreeMap r39, TreeMap r40, int r41, Object r42) {
        if ((r41 & 1) == 0) goto L5;
        Date r2 = r17.date;
    L7:
        if ((r41 & 2) == 0) goto L9;
        int r3 = r17.hrIntervalInSec;
    L11:
        if ((r41 & 4) == 0) goto L13;
        int r4 = r17.activityInterval;
    L15:
        if ((r41 & 8) == 0) goto L17;
        int r5 = r17.hrCount;
    L19:
        if ((r41 & 16) == 0) goto L21;
        int r6 = r17.packets;
    L23:
        if ((r41 & 32) == 0) goto L25;
        MultiSportInfo r7 = r17.sportInfo;
    L27:
        if ((r41 & 64) == 0) goto L29;
        long r8 = r17.steps;
    L31:
        if ((r41 & 128) == 0) goto L33;
        long r10 = r17.duration;
    L35:
        if ((r41 & 256) == 0) goto L37;
        long r12 = r17.calories;
    L39:
        if ((r41 & 512) == 0) goto L41;
        long r14 = r17.distance;
    L42:
        Date r182 = r2;
        if ((r41 & 1024) == 0) goto L45;
        int r25 = r17.avgHR;
    L46:
        int r192 = r25;
        if ((r41 & 2048) == 0) goto L49;
        int r27 = r17.maxHR;
    L50:
        int r202 = r27;
        if ((r41 & 4096) == 0) goto L53;
        int r29 = r17.fatBurningTime;
    L54:
        int r212 = r29;
        if ((r41 & 8192) == 0) goto L57;
        int r210 = r17.aerobicExerciseTime;
    L58:
        int r222 = r210;
        if ((r41 & 16384) == 0) goto L61;
        int r211 = r17.extremeExerciseTime;
    L63:
        if ((r41 & 32768) == 0) goto L65;
        TreeMap r1 = r17.hrDetails;
    L66:
        TreeMap r232 = r1;
        if ((r41 & 65536) == 0) goto L69;
        TreeMap r13 = r17.stepsDetails;
    L70:
        TreeMap r242 = r13;
        if ((r41 & 131072) == 0) goto L73;
        TreeMap r15 = r17.calorieDetails;
    L75:
        if ((r41 & 262144) == 0) goto L78;
        TreeMap r252 = r15;
        TreeMap r402 = r252;
        TreeMap r412 = r17.distanceDetails;
    L80:
        return r17.copy(r182, r3, r4, r5, r6, r7, r8, r10, r12, r14, r192, r202, r212, r222, r211, r232, r242, r402, r412);
    L78:
        r412 = r40;
        r402 = r15;
        goto L80
    L73:
        r15 = r39;
        goto L75
    L69:
        r13 = r38;
        goto L70
    L65:
        r1 = r37;
        goto L66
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
        return this.hrDetails;
    }

    @fkj
    public final TreeMap<Integer, Integer> component17() {
        return this.stepsDetails;
    }

    @fkj
    public final TreeMap<Integer, Integer> component18() {
        return this.calorieDetails;
    }

    @fkj
    public final TreeMap<Integer, Integer> component19() {
        return this.distanceDetails;
    }

    public final int component2() {
        return this.hrIntervalInSec;
    }

    public final int component3() {
        return this.activityInterval;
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
    public final R3MultiSportV3 copy(@fkj Date r25, int r26, int r27, int r28, int r29, @fkj MultiSportInfo r30, long r31, long r33, long r35, long r37, int r39, int r40, int r41, int r42, int r43, @fkj TreeMap<Integer, Integer> r44, @fkj TreeMap<Integer, Integer> r45, @fkj TreeMap<Integer, Integer> r46, @fkj TreeMap<Integer, Integer> r47) {
        r25.getClass();
        r30.getClass();
        r44.getClass();
        r45.getClass();
        r46.getClass();
        r47.getClass();
        return new R3MultiSportV3(r25, r26, r27, r28, r29, r30, r31, r33, r35, r37, r39, r40, r41, r42, r43, r44, r45, r46, r47);
    }

    public boolean equals(@gpj Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof R3MultiSportV3) == true) goto L8;
        return false;
    L8:
        R3MultiSportV3 r82 = (R3MultiSportV3) r8;
        if (Intrinsics.areEqual(this.date, r82.date) == true) goto L12;
        return false;
    L12:
        if (this.hrIntervalInSec == r82.hrIntervalInSec) goto L15;
        return false;
    L15:
        if (this.activityInterval == r82.activityInterval) goto L18;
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
        if (Intrinsics.areEqual(this.hrDetails, r82.hrDetails) == true) goto L57;
        return false;
    L57:
        if (Intrinsics.areEqual(this.stepsDetails, r82.stepsDetails) == true) goto L60;
        return false;
    L60:
        if (Intrinsics.areEqual(this.calorieDetails, r82.calorieDetails) == true) goto L63;
        return false;
    L63:
        if (Intrinsics.areEqual(this.distanceDetails, r82.distanceDetails) == true) goto L65;
        return false;
    L65:
        return true;
    }

    public final int getActivityInterval() {
        return this.activityInterval;
    }

    public final int getAerobicExerciseTime() {
        return this.aerobicExerciseTime;
    }

    public final int getAvgHR() {
        return this.avgHR;
    }

    @fkj
    public final TreeMap<Integer, Integer> getCalorieDetails() {
        return this.calorieDetails;
    }

    public final long getCalories() {
        return this.calories;
    }

    @fkj
    public final Date getDate() {
        return this.date;
    }

    public final long getDistance() {
        return this.distance;
    }

    @fkj
    public final TreeMap<Integer, Integer> getDistanceDetails() {
        return this.distanceDetails;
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

    @fkj
    public final TreeMap<Integer, Integer> getHrDetails() {
        return this.hrDetails;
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

    @fkj
    public final TreeMap<Integer, Integer> getStepsDetails() {
        return this.stepsDetails;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.date.hashCode() * 31) + this.hrIntervalInSec) * 31) + this.activityInterval) * 31) + this.hrCount) * 31) + this.packets) * 31) + this.sportInfo.hashCode()) * 31) + i82.a(this.steps)) * 31) + i82.a(this.duration)) * 31) + i82.a(this.calories)) * 31) + i82.a(this.distance)) * 31) + this.avgHR) * 31) + this.maxHR) * 31) + this.fatBurningTime) * 31) + this.aerobicExerciseTime) * 31) + this.extremeExerciseTime) * 31) + this.hrDetails.hashCode()) * 31) + this.stepsDetails.hashCode()) * 31) + this.calorieDetails.hashCode()) * 31) + this.distanceDetails.hashCode();
    }

    @fkj
    public String toString() {
        return "R3MultiSportV3(date=" + this.date + ", hrIntervalInSec=" + this.hrIntervalInSec + ", activityInterval=" + this.activityInterval + ", hrCount=" + this.hrCount + ", packets=" + this.packets + ", sportInfo=" + this.sportInfo + ", steps=" + this.steps + ", duration=" + this.duration + ", calories=" + this.calories + ", distance=" + this.distance + ", avgHR=" + this.avgHR + ", maxHR=" + this.maxHR + ", fatBurningTime=" + this.fatBurningTime + ", aerobicExerciseTime=" + this.aerobicExerciseTime + ", extremeExerciseTime=" + this.extremeExerciseTime + ", hrDetails=" + this.hrDetails + ", stepsDetails=" + this.stepsDetails + ", calorieDetails=" + this.calorieDetails + ", distanceDetails=" + this.distanceDetails + ")";
    }

    public R3MultiSportV3(@fkj Date r1, int r2, int r3, int r4, int r5, @fkj MultiSportInfo r6, long r7, long r9, long r11, long r13, int r15, int r16, int r17, int r18, int r19, @fkj TreeMap<Integer, Integer> r20, @fkj TreeMap<Integer, Integer> r21, @fkj TreeMap<Integer, Integer> r22, @fkj TreeMap<Integer, Integer> r23) {
        r1.getClass();
        r6.getClass();
        r20.getClass();
        r21.getClass();
        r22.getClass();
        r23.getClass();
        this.date = r1;
        this.hrIntervalInSec = r2;
        this.activityInterval = r3;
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
        this.hrDetails = r20;
        this.stepsDetails = r21;
        this.calorieDetails = r22;
        this.distanceDetails = r23;
    }
}