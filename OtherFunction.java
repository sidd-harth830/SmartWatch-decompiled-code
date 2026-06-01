package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.m6a;

/* JADX INFO: loaded from: classes7.dex */
public final class OtherFunction {
    private final boolean allReminders;
    private final boolean antiLostReminder;
    private final boolean calling;
    private final boolean displayFlip;
    private final boolean displayMode;
    private final boolean findBand;
    private final boolean findPhone;
    private final boolean heartRateMode;
    private final boolean notDisplayHeartRateZone;
    private final boolean notDisturbMode;
    private final boolean oneClickRestore;
    private final boolean sedentaryAlert;
    private final boolean staticHeartRate;
    private final boolean twoWayAntiLost;
    private final boolean weatherForecast;
    private final boolean wristSense;

    public OtherFunction(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12, boolean r13, boolean r14, boolean r15, boolean r16) {
        this.sedentaryAlert = r1;
        this.antiLostReminder = r2;
        this.calling = r3;
        this.findPhone = r4;
        this.findBand = r5;
        this.oneClickRestore = r6;
        this.wristSense = r7;
        this.weatherForecast = r8;
        this.staticHeartRate = r9;
        this.notDisturbMode = r10;
        this.displayMode = r11;
        this.heartRateMode = r12;
        this.twoWayAntiLost = r13;
        this.allReminders = r14;
        this.displayFlip = r15;
        this.notDisplayHeartRateZone = r16;
    }

    public static /* synthetic */ OtherFunction copy$default(OtherFunction r17, boolean r18, boolean r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33, int r34, Object r35) {
        if ((r34 & 1) == 0) goto L5;
        boolean r2 = r17.sedentaryAlert;
    L7:
        if ((r34 & 2) == 0) goto L9;
        boolean r3 = r17.antiLostReminder;
    L11:
        if ((r34 & 4) == 0) goto L13;
        boolean r4 = r17.calling;
    L15:
        if ((r34 & 8) == 0) goto L17;
        boolean r5 = r17.findPhone;
    L19:
        if ((r34 & 16) == 0) goto L21;
        boolean r6 = r17.findBand;
    L23:
        if ((r34 & 32) == 0) goto L25;
        boolean r7 = r17.oneClickRestore;
    L27:
        if ((r34 & 64) == 0) goto L29;
        boolean r8 = r17.wristSense;
    L31:
        if ((r34 & 128) == 0) goto L33;
        boolean r9 = r17.weatherForecast;
    L35:
        if ((r34 & 256) == 0) goto L37;
        boolean r10 = r17.staticHeartRate;
    L39:
        if ((r34 & 512) == 0) goto L41;
        boolean r11 = r17.notDisturbMode;
    L43:
        if ((r34 & 1024) == 0) goto L45;
        boolean r12 = r17.displayMode;
    L47:
        if ((r34 & 2048) == 0) goto L49;
        boolean r13 = r17.heartRateMode;
    L51:
        if ((r34 & 4096) == 0) goto L53;
        boolean r14 = r17.twoWayAntiLost;
    L55:
        if ((r34 & 8192) == 0) goto L57;
        boolean r15 = r17.allReminders;
    L58:
        boolean r182 = r2;
        if ((r34 & 16384) == 0) goto L61;
        boolean r210 = r17.displayFlip;
    L63:
        if ((r34 & 32768) == 0) goto L66;
        boolean r342 = r17.notDisplayHeartRateZone;
    L68:
        return r17.copy(r182, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r210, r342);
    L66:
        r342 = r33;
        goto L68
    L61:
        r210 = r32;
        goto L63
    L57:
        r15 = r31;
        goto L58
    L53:
        r14 = r30;
        goto L55
    L49:
        r13 = r29;
        goto L51
    L45:
        r12 = r28;
        goto L47
    L41:
        r11 = r27;
        goto L43
    L37:
        r10 = r26;
        goto L39
    L33:
        r9 = r25;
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

    public final boolean component1() {
        return this.sedentaryAlert;
    }

    public final boolean component10() {
        return this.notDisturbMode;
    }

    public final boolean component11() {
        return this.displayMode;
    }

    public final boolean component12() {
        return this.heartRateMode;
    }

    public final boolean component13() {
        return this.twoWayAntiLost;
    }

    public final boolean component14() {
        return this.allReminders;
    }

    public final boolean component15() {
        return this.displayFlip;
    }

    public final boolean component16() {
        return this.notDisplayHeartRateZone;
    }

    public final boolean component2() {
        return this.antiLostReminder;
    }

    public final boolean component3() {
        return this.calling;
    }

    public final boolean component4() {
        return this.findPhone;
    }

    public final boolean component5() {
        return this.findBand;
    }

    public final boolean component6() {
        return this.oneClickRestore;
    }

    public final boolean component7() {
        return this.wristSense;
    }

    public final boolean component8() {
        return this.weatherForecast;
    }

    public final boolean component9() {
        return this.staticHeartRate;
    }

    @fkj
    public final OtherFunction copy(boolean r18, boolean r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33) {
        return new OtherFunction(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof OtherFunction) == true) goto L8;
        return false;
    L8:
        OtherFunction r52 = (OtherFunction) r5;
        if (this.sedentaryAlert == r52.sedentaryAlert) goto L12;
        return false;
    L12:
        if (this.antiLostReminder == r52.antiLostReminder) goto L15;
        return false;
    L15:
        if (this.calling == r52.calling) goto L18;
        return false;
    L18:
        if (this.findPhone == r52.findPhone) goto L21;
        return false;
    L21:
        if (this.findBand == r52.findBand) goto L24;
        return false;
    L24:
        if (this.oneClickRestore == r52.oneClickRestore) goto L27;
        return false;
    L27:
        if (this.wristSense == r52.wristSense) goto L30;
        return false;
    L30:
        if (this.weatherForecast == r52.weatherForecast) goto L33;
        return false;
    L33:
        if (this.staticHeartRate == r52.staticHeartRate) goto L36;
        return false;
    L36:
        if (this.notDisturbMode == r52.notDisturbMode) goto L39;
        return false;
    L39:
        if (this.displayMode == r52.displayMode) goto L42;
        return false;
    L42:
        if (this.heartRateMode == r52.heartRateMode) goto L45;
        return false;
    L45:
        if (this.twoWayAntiLost == r52.twoWayAntiLost) goto L48;
        return false;
    L48:
        if (this.allReminders == r52.allReminders) goto L51;
        return false;
    L51:
        if (this.displayFlip == r52.displayFlip) goto L54;
        return false;
    L54:
        if (this.notDisplayHeartRateZone == r52.notDisplayHeartRateZone) goto L56;
        return false;
    L56:
        return true;
    }

    public final boolean getAllReminders() {
        return this.allReminders;
    }

    public final boolean getAntiLostReminder() {
        return this.antiLostReminder;
    }

    public final boolean getCalling() {
        return this.calling;
    }

    public final boolean getDisplayFlip() {
        return this.displayFlip;
    }

    public final boolean getDisplayMode() {
        return this.displayMode;
    }

    public final boolean getFindBand() {
        return this.findBand;
    }

    public final boolean getFindPhone() {
        return this.findPhone;
    }

    public final boolean getHeartRateMode() {
        return this.heartRateMode;
    }

    public final boolean getNotDisplayHeartRateZone() {
        return this.notDisplayHeartRateZone;
    }

    public final boolean getNotDisturbMode() {
        return this.notDisturbMode;
    }

    public final boolean getOneClickRestore() {
        return this.oneClickRestore;
    }

    public final boolean getSedentaryAlert() {
        return this.sedentaryAlert;
    }

    public final boolean getStaticHeartRate() {
        return this.staticHeartRate;
    }

    public final boolean getTwoWayAntiLost() {
        return this.twoWayAntiLost;
    }

    public final boolean getWeatherForecast() {
        return this.weatherForecast;
    }

    public final boolean getWristSense() {
        return this.wristSense;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((m6a.a(this.sedentaryAlert) * 31) + m6a.a(this.antiLostReminder)) * 31) + m6a.a(this.calling)) * 31) + m6a.a(this.findPhone)) * 31) + m6a.a(this.findBand)) * 31) + m6a.a(this.oneClickRestore)) * 31) + m6a.a(this.wristSense)) * 31) + m6a.a(this.weatherForecast)) * 31) + m6a.a(this.staticHeartRate)) * 31) + m6a.a(this.notDisturbMode)) * 31) + m6a.a(this.displayMode)) * 31) + m6a.a(this.heartRateMode)) * 31) + m6a.a(this.twoWayAntiLost)) * 31) + m6a.a(this.allReminders)) * 31) + m6a.a(this.displayFlip)) * 31) + m6a.a(this.notDisplayHeartRateZone);
    }

    @fkj
    public String toString() {
        return "OtherFunction(sedentaryAlert=" + this.sedentaryAlert + ", antiLostReminder=" + this.antiLostReminder + ", calling=" + this.calling + ", findPhone=" + this.findPhone + ", findBand=" + this.findBand + ", oneClickRestore=" + this.oneClickRestore + ", wristSense=" + this.wristSense + ", weatherForecast=" + this.weatherForecast + ", staticHeartRate=" + this.staticHeartRate + ", notDisturbMode=" + this.notDisturbMode + ", displayMode=" + this.displayMode + ", heartRateMode=" + this.heartRateMode + ", twoWayAntiLost=" + this.twoWayAntiLost + ", allReminders=" + this.allReminders + ", displayFlip=" + this.displayFlip + ", notDisplayHeartRateZone=" + this.notDisplayHeartRateZone + ")";
    }
}