package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import titan.commons.CommonKt;
import titan.core.products.BaseParser;

/* JADX INFO: loaded from: classes7.dex */
public final class R3MacAddress {

    @fkj
    private final String macAddress;

    public static final class Parser implements BaseParser {
        private R3MacAddress model;

        public Parser() {
        }

        @Override // titan.core.products.BaseParser
        public void parse(@fkj HashMap<Integer, byte[]> r8) {
            r8.getClass();
            byte[] r82 = r8.get(0);
            if (r82 == null) goto L6;
            R3MacAddress r0 = new R3MacAddress(CommonKt.asHex(r82[2]) + ":" + CommonKt.asHex(r82[3]) + ":" + CommonKt.asHex(r82[4]) + ":" + CommonKt.asHex(r82[5]) + ":" + CommonKt.asHex(r82[6]) + ":" + CommonKt.asHex(r82[7]));
            this.model = r0;
            System.out.println(r0.getMacAddress());
            return;
        }
    }

    public R3MacAddress(@fkj String r1) {
        r1.getClass();
        this.macAddress = r1;
    }

    public static /* synthetic */ R3MacAddress copy$default(R3MacAddress r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.macAddress;
    L6:
        return r0.copy(r1);
    }

    @fkj
    public final String component1() {
        return this.macAddress;
    }

    @fkj
    public final R3MacAddress copy(@fkj String r1) {
        r1.getClass();
        return new R3MacAddress(r1);
    }

    public boolean equals(@gpj Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof R3MacAddress) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.areEqual(this.macAddress, ((R3MacAddress) r4).macAddress) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @fkj
    public final String getMacAddress() {
        return this.macAddress;
    }

    public int hashCode() {
        return this.macAddress.hashCode();
    }

    @fkj
    public String toString() {
        return "R3MacAddress(macAddress=" + this.macAddress + ")";
    }
}