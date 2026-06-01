package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.vkm;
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
public final class R3WatchPRNCommand implements DataCommand {

    @gpj
    private DataCallback<WatchFaceInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3WatchPRNCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(WatchFaceInfo.R3SetPRN r11, R3WatchPRNCommand r12) {
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), null, true, new byte[]{-47, 5, (byte) r11.getPrn()}, r12.getKey(), 0, 0, 96, null);
    }

    @fkj
    public final R3WatchPRNCommand callback(@fkj DataCallback<WatchFaceInfo> r1) {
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
        if (r5[1] == 5) goto L18;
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

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<WatchFaceInfo> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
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
    public final R3WatchPRNCommand setData(@fkj final WatchFaceInfo.R3SetPRN r3) {
        r3.getClass();
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new vkm(r3, this));
        return this;
    }
}