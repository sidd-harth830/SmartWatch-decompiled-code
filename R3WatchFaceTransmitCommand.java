package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.lkm;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.WatchFaceInfo;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3WatchFaceTransmitCommand implements DataCommand {

    @gpj
    private DataCallback<WatchFaceInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3WatchFaceTransmitCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(WatchFaceInfo.R3TransferWatch r11) {
        Pair r2 = null;
        boolean r3 = false;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, CommonKt.byteMerge(new byte[]{-47, 2, 0}, r11.getFileStream()), r5, r6, r7, 96, null);
    }

    @fkj
    public final R3WatchFaceTransmitCommand callback(@fkj DataCallback<WatchFaceInfo> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fkj
    public final ResponseStatus check(@fkj byte[] r5) {
        r5.getClass();
        boolean r1 = false;
        if (r5.length != 0) goto L5;
        byte r0 = true;
    L6:
        if (r0 == false) goto L8;
    L11:
        int r3 = 2;
        if (r5.length <= 1) goto L18;
        if (r5[1] == 2) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r5.length >= 3) goto L25;
        DataCallback<WatchFaceInfo> r4 = this.listener;
        if (r4 == null) goto L23;
        r4.onResult(new Response.Status(r1, null, r3, 0 == true ? 1 : 0));
    L23:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L25:
        return ResponseStatus.COMPLETED;
    L8:
        if (r5[0] == (-47)) goto L11;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @fkj
    public final ResponseStatus checkPNRCommand(@fkj byte[] r3) {
        r3.getClass();
        if (r3.length != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L12;
        if (r3[0] == (-47)) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r3.length <= 1) goto L18;
        if (r3[1] == 2) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r3.length >= 3) goto L22;
        return ResponseStatus.INVALID_DATA_LENGTH;
    L22:
        return ResponseStatus.COMPLETED;
    L5:
        r2 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<WatchFaceInfo> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final byte[] getCheckCode(@fkj byte[] r7) {
        r7.getClass();
        if (r7.length != 0) goto L5;
        boolean r6 = true;
    L6:
        if (r6 == true) goto L12;
        if (r7[0] == (-47)) goto L12;
        return new byte[0];
    L12:
        if (r7.length <= 1) goto L18;
        if (r7[1] == 2) goto L18;
        return new byte[0];
    L18:
        if (r7.length >= 11) goto L22;
        return new byte[0];
    L22:
        return new byte[]{r7[3], r7[4], r7[5], r7[6]};
    L5:
        r6 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    @fkj
    public final R3WatchFaceTransmitCommand setData(@fkj final WatchFaceInfo.R3TransferWatch r3) {
        r3.getClass();
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new lkm(r3));
        return this;
    }
}