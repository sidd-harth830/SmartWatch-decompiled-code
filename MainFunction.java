package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.m6a;

/* JADX INFO: loaded from: classes7.dex */
public final class MainFunction {
    private final boolean bloodPressure;
    private final boolean deviceUpgrade;
    private final boolean dialSetting;
    private final boolean fineControl;
    private final boolean heartRateMonitoring;
    private final boolean hideServices;
    private final boolean logIn;
    private final boolean messageCenter;
    private final boolean realTimeData;
    private final boolean shortcutSetting;
    private final boolean singleMotion;
    private final boolean sleepMonitoring;
    private final boolean stepCounting;
    private final boolean timeline;
    private final boolean unitSetting;
    private final boolean weChatMovement;

    public MainFunction(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, boolean r8, boolean r9, boolean r10, boolean r11, boolean r12, boolean r13, boolean r14, boolean r15, boolean r16) {
        this.stepCounting = r1;
        this.sleepMonitoring = r2;
        this.singleMotion = r3;
        this.realTimeData = r4;
        this.deviceUpgrade = r5;
        this.heartRateMonitoring = r6;
        this.messageCenter = r7;
        this.timeline = r8;
        this.logIn = r9;
        this.hideServices = r10;
        this.dialSetting = r11;
        this.shortcutSetting = r12;
        this.unitSetting = r13;
        this.bloodPressure = r14;
        this.weChatMovement = r15;
        this.fineControl = r16;
    }

    public static /* synthetic */ MainFunction copy$default(MainFunction r17, boolean r18, boolean r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33, int r34, Object r35) {
        if ((r34 & 1) == 0) goto L5;
        boolean r2 = r17.stepCounting;
    L7:
        if ((r34 & 2) == 0) goto L9;
        boolean r3 = r17.sleepMonitoring;
    L11:
        if ((r34 & 4) == 0) goto L13;
        boolean r4 = r17.singleMotion;
    L15:
        if ((r34 & 8) == 0) goto L17;
        boolean r5 = r17.realTimeData;
    L19:
        if ((r34 & 16) == 0) goto L21;
        boolean r6 = r17.deviceUpgrade;
    L23:
        if ((r34 & 32) == 0) goto L25;
        boolean r7 = r17.heartRateMonitoring;
    L27:
        if ((r34 & 64) == 0) goto L29;
        boolean r8 = r17.messageCenter;
    L31:
        if ((r34 & 128) == 0) goto L33;
        boolean r9 = r17.timeline;
    L35:
        if ((r34 & 256) == 0) goto L37;
        boolean r10 = r17.logIn;
    L39:
        if ((r34 & 512) == 0) goto L41;
        boolean r11 = r17.hideServices;
    L43:
        if ((r34 & 1024) == 0) goto L45;
        boolean r12 = r17.dialSetting;
    L47:
        if ((r34 & 2048) == 0) goto L49;
        boolean r13 = r17.shortcutSetting;
    L51:
        if ((r34 & 4096) == 0) goto L53;
        boolean r14 = r17.unitSetting;
    L55:
        if ((r34 & 8192) == 0) goto L57;
        boolean r15 = r17.bloodPressure;
    L58:
        boolean r182 = r2;
        if ((r34 & 16384) == 0) goto L61;
        boolean r210 = r17.weChatMovement;
    L63:
        if ((r34 & 32768) == 0) goto L66;
        boolean r342 = r17.fineControl;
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
        return this.stepCounting;
    }

    public final boolean component10() {
        return this.hideServices;
    }

    public final boolean component11() {
        return this.dialSetting;
    }

    public final boolean component12() {
        return this.shortcutSetting;
    }

    public final boolean component13() {
        return this.unitSetting;
    }

    public final boolean component14() {
        return this.bloodPressure;
    }

    public final boolean component15() {
        return this.weChatMovement;
    }

    public final boolean component16() {
        return this.fineControl;
    }

    public final boolean component2() {
        return this.sleepMonitoring;
    }

    public final boolean component3() {
        return this.singleMotion;
    }

    public final boolean component4() {
        return this.realTimeData;
    }

    public final boolean component5() {
        return this.deviceUpgrade;
    }

    public final boolean component6() {
        return this.heartRateMonitoring;
    }

    public final boolean component7() {
        return this.messageCenter;
    }

    public final boolean component8() {
        return this.timeline;
    }

    public final boolean component9() {
        return this.logIn;
    }

    @fkj
    public final MainFunction copy(boolean r18, boolean r19, boolean r20, boolean r21, boolean r22, boolean r23, boolean r24, boolean r25, boolean r26, boolean r27, boolean r28, boolean r29, boolean r30, boolean r31, boolean r32, boolean r33) {
        return new MainFunction(r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof MainFunction) == true) goto L8;
        return false;
    L8:
        MainFunction r52 = (MainFunction) r5;
        if (this.stepCounting == r52.stepCounting) goto L12;
        return false;
    L12:
        if (this.sleepMonitoring == r52.sleepMonitoring) goto L15;
        return false;
    L15:
        if (this.singleMotion == r52.singleMotion) goto L18;
        return false;
    L18:
        if (this.realTimeData == r52.realTimeData) goto L21;
        return false;
    L21:
        if (this.deviceUpgrade == r52.deviceUpgrade) goto L24;
        return false;
    L24:
        if (this.heartRateMonitoring == r52.heartRateMonitoring) goto L27;
        return false;
    L27:
        if (this.messageCenter == r52.messageCenter) goto L30;
        return false;
    L30:
        if (this.timeline == r52.timeline) goto L33;
        return false;
    L33:
        if (this.logIn == r52.logIn) goto L36;
        return false;
    L36:
        if (this.hideServices == r52.hideServices) goto L39;
        return false;
    L39:
        if (this.dialSetting == r52.dialSetting) goto L42;
        return false;
    L42:
        if (this.shortcutSetting == r52.shortcutSetting) goto L45;
        return false;
    L45:
        if (this.unitSetting == r52.unitSetting) goto L48;
        return false;
    L48:
        if (this.bloodPressure == r52.bloodPressure) goto L51;
        return false;
    L51:
        if (this.weChatMovement == r52.weChatMovement) goto L54;
        return false;
    L54:
        if (this.fineControl == r52.fineControl) goto L56;
        return false;
    L56:
        return true;
    }

    public final boolean getBloodPressure() {
        return this.bloodPressure;
    }

    public final boolean getDeviceUpgrade() {
        return this.deviceUpgrade;
    }

    public final boolean getDialSetting() {
        return this.dialSetting;
    }

    public final boolean getFineControl() {
        return this.fineControl;
    }

    public final boolean getHeartRateMonitoring() {
        return this.heartRateMonitoring;
    }

    public final boolean getHideServices() {
        return this.hideServices;
    }

    public final boolean getLogIn() {
        return this.logIn;
    }

    public final boolean getMessageCenter() {
        return this.messageCenter;
    }

    public final boolean getRealTimeData() {
        return this.realTimeData;
    }

    public final boolean getShortcutSetting() {
        return this.shortcutSetting;
    }

    public final boolean getSingleMotion() {
        return this.singleMotion;
    }

    public final boolean getSleepMonitoring() {
        return this.sleepMonitoring;
    }

    public final boolean getStepCounting() {
        return this.stepCounting;
    }

    public final boolean getTimeline() {
        return this.timeline;
    }

    public final boolean getUnitSetting() {
        return this.unitSetting;
    }

    public final boolean getWeChatMovement() {
        return this.weChatMovement;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((m6a.a(this.stepCounting) * 31) + m6a.a(this.sleepMonitoring)) * 31) + m6a.a(this.singleMotion)) * 31) + m6a.a(this.realTimeData)) * 31) + m6a.a(this.deviceUpgrade)) * 31) + m6a.a(this.heartRateMonitoring)) * 31) + m6a.a(this.messageCenter)) * 31) + m6a.a(this.timeline)) * 31) + m6a.a(this.logIn)) * 31) + m6a.a(this.hideServices)) * 31) + m6a.a(this.dialSetting)) * 31) + m6a.a(this.shortcutSetting)) * 31) + m6a.a(this.unitSetting)) * 31) + m6a.a(this.bloodPressure)) * 31) + m6a.a(this.weChatMovement)) * 31) + m6a.a(this.fineControl);
    }

    @fkj
    public String toString() {
        return "MainFunction(stepCounting=" + this.stepCounting + ", sleepMonitoring=" + this.sleepMonitoring + ", singleMotion=" + this.singleMotion + ", realTimeData=" + this.realTimeData + ", deviceUpgrade=" + this.deviceUpgrade + ", heartRateMonitoring=" + this.heartRateMonitoring + ", messageCenter=" + this.messageCenter + ", timeline=" + this.timeline + ", logIn=" + this.logIn + ", hideServices=" + this.hideServices + ", dialSetting=" + this.dialSetting + ", shortcutSetting=" + this.shortcutSetting + ", unitSetting=" + this.unitSetting + ", bloodPressure=" + this.bloodPressure + ", weChatMovement=" + this.weChatMovement + ", fineControl=" + this.fineControl + ")";
    }
}