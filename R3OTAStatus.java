package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.m6a;
import titan.commons.OTAStatus;
import titan.core.bluetooth.OTAState;

/* JADX INFO: loaded from: classes7.dex */
public final class R3OTAStatus implements OTAStatus {

    @fkj
    private final OTAState state;
    private final boolean status;

    public R3OTAStatus(@fkj OTAState r1, boolean r2) {
        r1.getClass();
        this.state = r1;
        this.status = r2;
    }

    public static /* synthetic */ R3OTAStatus copy$default(R3OTAStatus r0, OTAState r1, boolean r2, int r3, Object r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = r0.state;
    L6:
        if ((r3 & 2) == 0) goto L9;
        r2 = r0.status;
    L9:
        return r0.copy(r1, r2);
    }

    @fkj
    public final OTAState component1() {
        return this.state;
    }

    public final boolean component2() {
        return this.status;
    }

    @fkj
    public final R3OTAStatus copy(@fkj OTAState r1, boolean r2) {
        r1.getClass();
        return new R3OTAStatus(r1, r2);
    }

    public boolean equals(@gpj Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof R3OTAStatus) == true) goto L8;
        return false;
    L8:
        R3OTAStatus r52 = (R3OTAStatus) r5;
        if (this.state == r52.state) goto L12;
        return false;
    L12:
        if (this.status == r52.status) goto L14;
        return false;
    L14:
        return true;
    }

    @fkj
    public final OTAState getState() {
        return this.state;
    }

    public final boolean getStatus() {
        return this.status;
    }

    public int hashCode() {
        return (this.state.hashCode() * 31) + m6a.a(this.status);
    }

    @fkj
    public String toString() {
        return "R3OTAStatus(state=" + this.state + ", status=" + this.status + ")";
    }
}