package titan.core.products.reflex_3;

import android.os.Message;
import defpackage.fkj;
import defpackage.qim;
import java.util.HashMap;
import java.util.UUID;
import kotlin.Pair;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.ResponsePackage;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3MacAddressCommand {

    @fkj
    public static final R3MacAddressCommand INSTANCE = null;

    @fkj
    private static HashMap<Integer, byte[]> parseData;

    static {
        INSTANCE = new R3MacAddressCommand();
        parseData = new HashMap();
    }

    private R3MacAddressCommand() {
    }

    public static TaskPackage a() {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{2, 4}, r5, r6, r7, 96, null);
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r4) {
        r4.getClass();
        if (r4.length != 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == true) goto L12;
        if (r4[0] == 2) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length <= 1) goto L18;
        if (r4[1] == 4) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r4.length < 8) goto L20;
        parseData.put(0, r4);
        return ResponseStatus.COMPLETED;
    L20:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L5:
        r3 = false;
        goto L6
    }

    public final void getData(@fkj String r1) {
        r1.getClass();
        CommManagerKt.getSmartWearableManager(r1).getWearable().executeCommand(new qim());
    }

    @fkj
    public final Message getMessage() {
        Message r3 = new Message();
        r3.what = 1;
        r3.obj = new ResponsePackage(R3MacAddressCommandKt.R3_MAC_ADDRESS, new HashMap(parseData));
        parseData.clear();
        return r3;
    }
}