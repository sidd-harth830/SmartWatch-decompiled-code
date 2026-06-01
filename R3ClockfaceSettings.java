package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import titan.core.products.BaseParser;

/* JADX INFO: loaded from: classes7.dex */
public final class R3ClockfaceSettings {

    @fkj
    private final byte[] data;

    public static final class Parser implements BaseParser {
        private R3ClockfaceSettings model;

        public Parser() {
        }

        @Override // titan.core.products.BaseParser
        public void parse(@fkj HashMap<Integer, byte[]> r1) {
            r1.getClass();
            String r0 = r1.toString();
            System.out.println(r0);
        }
    }

    public R3ClockfaceSettings(@fkj byte[] r1) {
        r1.getClass();
        this.data = r1;
    }

    public static /* synthetic */ R3ClockfaceSettings copy$default(R3ClockfaceSettings r0, byte[] r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.data;
    L6:
        return r0.copy(r1);
    }

    @fkj
    public final byte[] component1() {
        return this.data;
    }

    @fkj
    public final R3ClockfaceSettings copy(@fkj byte[] r1) {
        r1.getClass();
        return new R3ClockfaceSettings(r1);
    }

    public boolean equals(@gpj Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof R3ClockfaceSettings) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.areEqual(this.data, ((R3ClockfaceSettings) r4).data) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @fkj
    public final byte[] getData() {
        return this.data;
    }

    public int hashCode() {
        return Arrays.hashCode(this.data);
    }

    @fkj
    public String toString() {
        return "R3ClockfaceSettings(data=" + Arrays.toString(this.data) + ")";
    }
}