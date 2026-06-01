package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.m6a;

/* JADX INFO: loaded from: classes7.dex */
public final class CallNotify {
    private final boolean callAlert;
    private final boolean callContact;
    private final boolean callNumber;

    public CallNotify(boolean r1, boolean r2, boolean r3) {
        this.callAlert = r1;
        this.callContact = r2;
        this.callNumber = r3;
    }

    public static /* synthetic */ CallNotify copy$default(CallNotify r0, boolean r1, boolean r2, boolean r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L6;
        r1 = r0.callAlert;
    L6:
        if ((r4 & 2) == 0) goto L9;
        r2 = r0.callContact;
    L9:
        if ((r4 & 4) == 0) goto L12;
        r3 = r0.callNumber;
    L12:
        return r0.copy(r1, r2, r3);
    }

    public final boolean component1() {
        return this.callAlert;
    }

    public final boolean component2() {
        return this.callContact;
    }

    public final boolean component3() {
        return this.callNumber;
    }

    @fkj
    public final CallNotify copy(boolean r1, boolean r2, boolean r3) {
        return new CallNotify(r1, r2, r3);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof CallNotify) == true) goto L8;
        return false;
    L8:
        CallNotify r52 = (CallNotify) r5;
        if (this.callAlert == r52.callAlert) goto L12;
        return false;
    L12:
        if (this.callContact == r52.callContact) goto L15;
        return false;
    L15:
        if (this.callNumber == r52.callNumber) goto L17;
        return false;
    L17:
        return true;
    }

    public final boolean getCallAlert() {
        return this.callAlert;
    }

    public final boolean getCallContact() {
        return this.callContact;
    }

    public final boolean getCallNumber() {
        return this.callNumber;
    }

    public int hashCode() {
        return (((m6a.a(this.callAlert) * 31) + m6a.a(this.callContact)) * 31) + m6a.a(this.callNumber);
    }

    @fkj
    public String toString() {
        return "CallNotify(callAlert=" + this.callAlert + ", callContact=" + this.callContact + ", callNumber=" + this.callNumber + ")";
    }
}