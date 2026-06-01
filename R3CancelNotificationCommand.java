package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.shm;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import titan.commons.CoreNotificationModel;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3CancelNotificationCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3CancelNotificationCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3CancelNotificationCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3CancelNotificationCommand callback(@fkj DataCallback<Boolean> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fkj
    public final ResponseStatus check(@fkj byte[] r4) {
        r4.getClass();
        boolean r2 = true;
        if (r4.length != 0) goto L5;
        byte r0 = true;
    L6:
        if (r0 == false) goto L8;
    L11:
        int r1 = 2;
        if (r4.length > 1) goto L14;
    L17:
        DataCallback<Boolean> r3 = this.listener;
        if (r3 == null) goto L21;
        r3.onResult(new Response.Status(r2, null, r1, 0 == true ? 1 : 0));
    L21:
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 2) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L8:
        if (r4[0] == 5) goto L11;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<Boolean> r4 = this.listener;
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

    @fkj
    public final R3CancelNotificationCommand setData(@fkj CoreNotificationModel r3) {
        r3.getClass();
        final byte[] r32 = ArraysKt.plus(new byte[]{5, 2}, r3.getData());
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new shm(r32, this));
        return this;
    }
}