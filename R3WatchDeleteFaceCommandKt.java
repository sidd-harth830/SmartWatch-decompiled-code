package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.ofy;

/* JADX INFO: loaded from: classes7.dex */
public final class R3WatchDeleteFaceCommandKt {
    private static final byte commandId = 51;

    @fkj
    private static final byte[] fixedHeader = null;

    @fkj
    private static final byte[] keyId = null;
    private static final byte operationType = 2;

    @fkj
    private static final byte[] seq = null;
    private static final byte version = 1;

    static {
        keyId = new byte[]{8, 0};
        fixedHeader = new byte[]{ofy.k2, ofy.A1, ofy.k2, ofy.A1};
        seq = new byte[]{0, 0};
    }

    public static final /* synthetic */ byte[] access$getFixedHeader$p() {
        return fixedHeader;
    }

    public static final /* synthetic */ byte[] access$getKeyId$p() {
        return keyId;
    }

    public static final /* synthetic */ byte[] access$getSeq$p() {
        return seq;
    }
}