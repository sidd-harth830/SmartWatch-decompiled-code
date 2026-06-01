package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.m6a;

/* JADX INFO: loaded from: classes7.dex */
public final class ControlFunction {
    private final boolean bindingTimeoutConfirmation;
    private final boolean extendedFunctions;
    private final boolean fastSync;
    private final boolean heartRateIntervals;
    private final boolean hideShootingControl;
    private final boolean music;
    private final boolean photoShooting;

    public ControlFunction(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        this.photoShooting = r1;
        this.music = r2;
        this.hideShootingControl = r3;
        this.heartRateIntervals = r4;
        this.bindingTimeoutConfirmation = r5;
        this.fastSync = r6;
        this.extendedFunctions = r7;
    }

    public static /* synthetic */ ControlFunction copy$default(ControlFunction r0, boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7, int r8, Object r9) {
        if ((r8 & 1) == 0) goto L6;
        r1 = r0.photoShooting;
    L6:
        if ((r8 & 2) == 0) goto L9;
        r2 = r0.music;
    L9:
        if ((r8 & 4) == 0) goto L12;
        r3 = r0.hideShootingControl;
    L12:
        if ((r8 & 8) == 0) goto L15;
        r4 = r0.heartRateIntervals;
    L15:
        if ((r8 & 16) == 0) goto L18;
        r5 = r0.bindingTimeoutConfirmation;
    L18:
        if ((r8 & 32) == 0) goto L21;
        r6 = r0.fastSync;
    L21:
        if ((r8 & 64) == 0) goto L23;
        r7 = r0.extendedFunctions;
    L23:
        boolean r82 = r6;
        boolean r92 = r7;
        boolean r62 = r4;
        boolean r72 = r5;
        boolean r52 = r3;
        boolean r32 = r1;
        return r0.copy(r32, r2, r52, r62, r72, r82, r92);
    }

    public final boolean component1() {
        return this.photoShooting;
    }

    public final boolean component2() {
        return this.music;
    }

    public final boolean component3() {
        return this.hideShootingControl;
    }

    public final boolean component4() {
        return this.heartRateIntervals;
    }

    public final boolean component5() {
        return this.bindingTimeoutConfirmation;
    }

    public final boolean component6() {
        return this.fastSync;
    }

    public final boolean component7() {
        return this.extendedFunctions;
    }

    @fkj
    public final ControlFunction copy(boolean r1, boolean r2, boolean r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        return new ControlFunction(r1, r2, r3, r4, r5, r6, r7);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ControlFunction) == true) goto L8;
        return false;
    L8:
        ControlFunction r52 = (ControlFunction) r5;
        if (this.photoShooting == r52.photoShooting) goto L12;
        return false;
    L12:
        if (this.music == r52.music) goto L15;
        return false;
    L15:
        if (this.hideShootingControl == r52.hideShootingControl) goto L18;
        return false;
    L18:
        if (this.heartRateIntervals == r52.heartRateIntervals) goto L21;
        return false;
    L21:
        if (this.bindingTimeoutConfirmation == r52.bindingTimeoutConfirmation) goto L24;
        return false;
    L24:
        if (this.fastSync == r52.fastSync) goto L27;
        return false;
    L27:
        if (this.extendedFunctions == r52.extendedFunctions) goto L29;
        return false;
    L29:
        return true;
    }

    public final boolean getBindingTimeoutConfirmation() {
        return this.bindingTimeoutConfirmation;
    }

    public final boolean getExtendedFunctions() {
        return this.extendedFunctions;
    }

    public final boolean getFastSync() {
        return this.fastSync;
    }

    public final boolean getHeartRateIntervals() {
        return this.heartRateIntervals;
    }

    public final boolean getHideShootingControl() {
        return this.hideShootingControl;
    }

    public final boolean getMusic() {
        return this.music;
    }

    public final boolean getPhotoShooting() {
        return this.photoShooting;
    }

    public int hashCode() {
        return (((((((((((m6a.a(this.photoShooting) * 31) + m6a.a(this.music)) * 31) + m6a.a(this.hideShootingControl)) * 31) + m6a.a(this.heartRateIntervals)) * 31) + m6a.a(this.bindingTimeoutConfirmation)) * 31) + m6a.a(this.fastSync)) * 31) + m6a.a(this.extendedFunctions);
    }

    @fkj
    public String toString() {
        return "ControlFunction(photoShooting=" + this.photoShooting + ", music=" + this.music + ", hideShootingControl=" + this.hideShootingControl + ", heartRateIntervals=" + this.heartRateIntervals + ", bindingTimeoutConfirmation=" + this.bindingTimeoutConfirmation + ", fastSync=" + this.fastSync + ", extendedFunctions=" + this.extendedFunctions + ")";
    }
}