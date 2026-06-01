package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.zhm;
import java.util.UUID;
import kotlin.Pair;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3EventCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3EventCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(boolean r11) {
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), null, true, new byte[]{7, 1, !r11 ? 1 : 0}, null, 0, 0, 96, null);
    }

    @fkj
    public final R3EventCommand callback(@fkj DataCallback<Boolean> r1) {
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
        if (r4[0] == 7) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length > 1) goto L14;
    L17:
        parse(r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 1) goto L17;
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

    public final void parse(@fkj byte[] r4) {
        r4.getClass();
        DataCallback<Boolean> r3 = this.listener;
        if (r3 == null) goto L6;
        String r2 = null;
        r3.onResult(new Response.Status(true, r2, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3EventCommand setData(final boolean r3) {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new zhm(r3));
        return this;
    }
}