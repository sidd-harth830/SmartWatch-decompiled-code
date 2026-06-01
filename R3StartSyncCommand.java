package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.wjm;
import defpackage.xjm;
import java.util.UUID;
import kotlin.Pair;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3StartSyncCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3StartSyncCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3StartSyncCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{8, 1, 1, 0}, r11.getKey(), r6, r7, 96, null);
    }

    public static TaskPackage b(R3StartSyncCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{8, 1, 2, 0}, r11.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3StartSyncCommand callback(@fkj DataCallback<Boolean> r1) {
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
    L7:
        if (r0 == true) goto L13;
        if (r5[0] == 8) goto L13;
        return ResponseStatus.INCOMPATIBLE;
    L13:
        if (r5.length > 1) goto L15;
    L18:
        int r52 = r5.length;
        DataCallback<Boolean> r4 = this.listener;
        if (r52 >= 8) goto L24;
        if (r4 == null) goto L23;
        r4.onResult(new Response.Status(r1, null, 2, 0 == true ? 1 : 0));
    L23:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L24:
        if (r4 == null) goto L27;
        r4.onResult(new Response.Result(Boolean.TRUE));
    L27:
        return ResponseStatus.COMPLETED;
    L15:
        if (r5[1] == 1) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L7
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

    public final void parse(@fkj byte[] r1) {
        r1.getClass();
    }

    @fkj
    public final R3StartSyncCommand startAutoSync() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new xjm(this));
        return this;
    }

    @fkj
    public final R3StartSyncCommand startManualSync() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new wjm(this));
        return this;
    }
}