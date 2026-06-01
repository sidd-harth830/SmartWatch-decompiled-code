package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.kkm;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.WatchFaceInfo;
import titan.commons.WatchFaceTransferState;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3WatchEndTransferCommand implements DataCommand {

    @gpj
    private DataCallback<WatchFaceInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3WatchEndTransferCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3WatchEndTransferCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3WatchEndTransferCommand callback(@fkj DataCallback<WatchFaceInfo> r1) {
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
        if (r0 == true) goto L12;
        if (r5[0] == (-47)) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r5.length <= 1) goto L18;
        if (r5[1] == 3) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r5.length >= 3) goto L24;
        DataCallback<WatchFaceInfo> r4 = this.listener;
        if (r4 == null) goto L23;
        r4.onResult(new Response.Status(r1, null, 2, 0 == true ? 1 : 0));
    L23:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L24:
        parse(r5);
        return ResponseStatus.COMPLETED;
    L5:
        r0 = false;
        goto L6
    }

    @fkj
    public final ResponseStatus checkEventCommand(@fkj byte[] r3) {
        r3.getClass();
        if (r3.length != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L12;
        if (r3[0] == (-47)) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r3.length <= 1) goto L18;
        if (r3[1] == 3) goto L18;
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
    public final WatchFaceTransferState getEventCommand(@fkj byte[] r3) {
        r3.getClass();
        if (CommonKt.asInt(r3[2]) != 13) goto L7;
        return WatchFaceTransferState.OPERATION_TIMED_OUT;
    L7:
        if (CommonKt.asInt(r3[2]) != 0) goto L11;
        return WatchFaceTransferState.COMPLETED;
    L11:
        return WatchFaceTransferState.NONE;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    public final void parse(@fkj byte[] r4) {
        r4.getClass();
        int r0 = 2;
        int r42 = CommonKt.asInt(r4[2]);
        DataCallback<WatchFaceInfo> r3 = this.listener;
        String r1 = null;
        byte r12 = 0;
        byte r13 = 0;
        byte r14 = 0;
        if (r42 != 0) goto L7;
        if (r3 == null) goto L10;
        r3.onResult(new Response.Status(true, r1, r0, r14 == true ? 1 : 0));
        return;
    L10:
        return;
    L7:
        if (r3 == null) goto L11;
        r3.onResult(new Response.Status(false, r13 == true ? 1 : 0, r0, r12 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3WatchEndTransferCommand setData(@fkj WatchFaceInfo.R3EndTransfer r10) {
        r10.getClass();
        byte[] r102 = CommonKt.to32BitByte(r10.getCheckSum());
        final byte[] r7 = {-47, 3, r102[3], r102[2], r102[1], r102[0]};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new kkm(r7, this));
        return this;
    }
}