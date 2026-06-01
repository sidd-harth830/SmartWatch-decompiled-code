package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import titan.commons.AlarmType;
import titan.commons.LangSupport;
import titan.commons.NotificationType;
import titan.commons.SupportedFeatures;

/* JADX INFO: loaded from: classes7.dex */
public final class R3SupportedFeatures implements SupportedFeatures {
    private final int alarmCount;

    @fkj
    private final ArrayList<AlarmType> alarmType;

    @fkj
    private final CallNotify callNotify;

    @fkj
    private final ControlFunction controlFunction;

    @fkj
    private final ArrayList<LangSupport> langSupport;

    @fkj
    private final MainFunction mainFunction;

    @fkj
    private final ArrayList<NotificationType> msgNotify;

    @fkj
    private final OtherFunction otherFunction;
    private final int sportNumber;

    @fkj
    private final ArrayList<Integer> sportType;

    public /* synthetic */ R3SupportedFeatures(MainFunction r14, int r15, ArrayList r16, ControlFunction r17, CallNotify r18, OtherFunction r19, ArrayList r20, ArrayList r21, int r22, ArrayList r23, int r24, DefaultConstructorMarker r25) {
        if ((r24 & 4) == 0) goto L5;
        ArrayList r5 = new ArrayList();
    L7:
        if ((r24 & 64) == 0) goto L9;
        ArrayList r9 = new ArrayList();
    L11:
        if ((r24 & 128) == 0) goto L13;
        ArrayList r10 = new ArrayList();
    L15:
        if ((r24 & 512) == 0) goto L18;
        ArrayList r12 = new ArrayList();
    L19:
        this(r14, r15, r5, r17, r18, r19, r9, r10, r22, r12);
        return;
    L18:
        r12 = r23;
        goto L19
    L13:
        r10 = r21;
        goto L15
    L9:
        r9 = r20;
        goto L11
    L5:
        r5 = r16;
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ R3SupportedFeatures copy$default(R3SupportedFeatures r0, MainFunction r1, int r2, ArrayList r3, ControlFunction r4, CallNotify r5, OtherFunction r6, ArrayList r7, ArrayList r8, int r9, ArrayList r10, int r11, Object r12) {
        if ((r11 & 1) == 0) goto L6;
        r1 = r0.mainFunction;
    L6:
        if ((r11 & 2) == 0) goto L9;
        r2 = r0.alarmCount;
    L9:
        if ((r11 & 4) == 0) goto L12;
        r3 = r0.alarmType;
    L12:
        if ((r11 & 8) == 0) goto L15;
        r4 = r0.controlFunction;
    L15:
        if ((r11 & 16) == 0) goto L18;
        r5 = r0.callNotify;
    L18:
        if ((r11 & 32) == 0) goto L21;
        r6 = r0.otherFunction;
    L21:
        if ((r11 & 64) == 0) goto L24;
        r7 = r0.msgNotify;
    L24:
        if ((r11 & 128) == 0) goto L27;
        r8 = r0.sportType;
    L27:
        if ((r11 & 256) == 0) goto L30;
        r9 = r0.sportNumber;
    L30:
        if ((r11 & 512) == 0) goto L32;
        r10 = r0.langSupport;
    L32:
        int r112 = r9;
        ArrayList r122 = r10;
        ArrayList r92 = r7;
        ArrayList r102 = r8;
        CallNotify r72 = r5;
        OtherFunction r82 = r6;
        ArrayList r52 = r3;
        ControlFunction r62 = r4;
        return r0.copy(r1, r2, r52, r62, r72, r82, r92, r102, r112, r122);
    }

    @fkj
    public final MainFunction component1() {
        return this.mainFunction;
    }

    @fkj
    public final ArrayList<LangSupport> component10() {
        return this.langSupport;
    }

    public final int component2() {
        return this.alarmCount;
    }

    @fkj
    public final ArrayList<AlarmType> component3() {
        return this.alarmType;
    }

    @fkj
    public final ControlFunction component4() {
        return this.controlFunction;
    }

    @fkj
    public final CallNotify component5() {
        return this.callNotify;
    }

    @fkj
    public final OtherFunction component6() {
        return this.otherFunction;
    }

    @fkj
    public final ArrayList<NotificationType> component7() {
        return this.msgNotify;
    }

    @fkj
    public final ArrayList<Integer> component8() {
        return this.sportType;
    }

    public final int component9() {
        return this.sportNumber;
    }

    @fkj
    public final R3SupportedFeatures copy(@fkj MainFunction r1, int r2, @fkj ArrayList<AlarmType> r3, @fkj ControlFunction r4, @fkj CallNotify r5, @fkj OtherFunction r6, @fkj ArrayList<NotificationType> r7, @fkj ArrayList<Integer> r8, int r9, @fkj ArrayList<LangSupport> r10) {
        r1.getClass();
        r3.getClass();
        r4.getClass();
        r5.getClass();
        r6.getClass();
        r7.getClass();
        r8.getClass();
        r10.getClass();
        return new R3SupportedFeatures(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof R3SupportedFeatures) == true) goto L8;
        return false;
    L8:
        R3SupportedFeatures r52 = (R3SupportedFeatures) r5;
        if (Intrinsics.areEqual(this.mainFunction, r52.mainFunction) == true) goto L12;
        return false;
    L12:
        if (this.alarmCount == r52.alarmCount) goto L15;
        return false;
    L15:
        if (Intrinsics.areEqual(this.alarmType, r52.alarmType) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.areEqual(this.controlFunction, r52.controlFunction) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.areEqual(this.callNotify, r52.callNotify) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.areEqual(this.otherFunction, r52.otherFunction) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.areEqual(this.msgNotify, r52.msgNotify) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.areEqual(this.sportType, r52.sportType) == true) goto L33;
        return false;
    L33:
        if (this.sportNumber == r52.sportNumber) goto L36;
        return false;
    L36:
        if (Intrinsics.areEqual(this.langSupport, r52.langSupport) == true) goto L38;
        return false;
    L38:
        return true;
    }

    public final int getAlarmCount() {
        return this.alarmCount;
    }

    @fkj
    public final ArrayList<AlarmType> getAlarmType() {
        return this.alarmType;
    }

    @fkj
    public final CallNotify getCallNotify() {
        return this.callNotify;
    }

    @fkj
    public final ControlFunction getControlFunction() {
        return this.controlFunction;
    }

    @fkj
    public final ArrayList<LangSupport> getLangSupport() {
        return this.langSupport;
    }

    @fkj
    public final MainFunction getMainFunction() {
        return this.mainFunction;
    }

    @fkj
    public final ArrayList<NotificationType> getMsgNotify() {
        return this.msgNotify;
    }

    @fkj
    public final OtherFunction getOtherFunction() {
        return this.otherFunction;
    }

    public final int getSportNumber() {
        return this.sportNumber;
    }

    @fkj
    public final ArrayList<Integer> getSportType() {
        return this.sportType;
    }

    public int hashCode() {
        return (((((((((((((((((this.mainFunction.hashCode() * 31) + this.alarmCount) * 31) + this.alarmType.hashCode()) * 31) + this.controlFunction.hashCode()) * 31) + this.callNotify.hashCode()) * 31) + this.otherFunction.hashCode()) * 31) + this.msgNotify.hashCode()) * 31) + this.sportType.hashCode()) * 31) + this.sportNumber) * 31) + this.langSupport.hashCode();
    }

    @fkj
    public String toString() {
        return "R3SupportedFeatures(mainFunction=" + this.mainFunction + ", alarmCount=" + this.alarmCount + ", alarmType=" + this.alarmType + ", controlFunction=" + this.controlFunction + ", callNotify=" + this.callNotify + ", otherFunction=" + this.otherFunction + ", msgNotify=" + this.msgNotify + ", sportType=" + this.sportType + ", sportNumber=" + this.sportNumber + ", langSupport=" + this.langSupport + ")";
    }

    public R3SupportedFeatures(@fkj MainFunction r1, int r2, @fkj ArrayList<AlarmType> r3, @fkj ControlFunction r4, @fkj CallNotify r5, @fkj OtherFunction r6, @fkj ArrayList<NotificationType> r7, @fkj ArrayList<Integer> r8, int r9, @fkj ArrayList<LangSupport> r10) {
        r1.getClass();
        r3.getClass();
        r4.getClass();
        r5.getClass();
        r6.getClass();
        r7.getClass();
        r8.getClass();
        r10.getClass();
        this.mainFunction = r1;
        this.alarmCount = r2;
        this.alarmType = r3;
        this.controlFunction = r4;
        this.callNotify = r5;
        this.otherFunction = r6;
        this.msgNotify = r7;
        this.sportType = r8;
        this.sportNumber = r9;
        this.langSupport = r10;
    }
}