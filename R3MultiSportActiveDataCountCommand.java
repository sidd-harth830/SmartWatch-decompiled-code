package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.tim;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3MultiSportActiveDataCountCommand implements DataCommand {

    @gpj
    private DataCallback<Integer> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3MultiSportActiveDataCountCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3MultiSportActiveDataCountCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{9, 7}, r11.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3MultiSportActiveDataCountCommand callback(@fkj DataCallback<Integer> r1) {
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
        if (r5[0] == 9) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r5.length <= 1) goto L18;
        if (r5[1] == 7) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r5.length >= 3) goto L24;
        DataCallback<Integer> r4 = this.listener;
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
        DataCallback<Integer> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3MultiSportActiveDataCountCommand get() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new tim(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    public final void parse(@fkj byte[] r3) {
        r3.getClass();
        DataCallback<Integer> r2 = this.listener;
        if (r2 == null) goto L6;
        r2.onResult(new Response.Result(Integer.valueOf(CommonKt.asInt(r3[2]))));
        return;
    }
}