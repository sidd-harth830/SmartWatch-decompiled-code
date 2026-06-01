package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.whm;
import defpackage.xhm;
import java.util.UUID;
import kotlin.Pair;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3EndSyncCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3EndSyncCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3EndSyncCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{8, 2, 2, 0}, r11.getKey(), r6, r7, 96, null);
    }

    public static TaskPackage b(R3EndSyncCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{8, 2, 1, 0}, r11.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3EndSyncCommand callback(@fkj DataCallback<Boolean> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r4) {
        r4.getClass();
        if (r4.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L12;
        if (r4[0] == 8) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length > 1) goto L14;
    L17:
        DataCallback<Boolean> r3 = this.listener;
        if (r3 == null) goto L21;
        r3.onResult(new Response.Result(Boolean.TRUE));
    L21:
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 2) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    public final void endAutoSync() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new xhm(this));
    }

    @fkj
    public final R3EndSyncCommand endManualSync() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new whm(this));
        return this;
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
}