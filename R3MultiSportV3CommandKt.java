package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.ofy;

/* JADX INFO: loaded from: classes7.dex */
public final class R3MultiSportV3CommandKt {

    @fkj
    private static final byte[] cmdID = null;
    private static final byte command = 51;
    private static final byte dataType = 4;

    @fkj
    private static final byte[] fixedHeader = null;
    private static final byte isToday = 0;

    @fkj
    private static final byte[] syncOffset = null;
    private static final byte version = 1;

    static {
        fixedHeader = new byte[]{ofy.k2, ofy.A1, ofy.k2, ofy.A1};
        cmdID = new byte[]{4, 0};
        syncOffset = new byte[]{0, 0};
    }

    public static final /* synthetic */ byte[] access$getCmdID$p() {
        return cmdID;
    }

    public static final /* synthetic */ byte[] access$getFixedHeader$p() {
        return fixedHeader;
    }

    public static final /* synthetic */ byte[] access$getSyncOffset$p() {
        return syncOffset;
    }
}