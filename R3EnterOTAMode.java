package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.yhm;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.OTAStatus;
import titan.core.bluetooth.CommManagerKt;
import titan.core.bluetooth.OTAState;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3EnterOTAMode implements DataCommand {

    @gpj
    private DataCallback<OTAStatus> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3EnterOTAMode(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3EnterOTAMode r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{1, 1}, r11.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3EnterOTAMode callback(@fkj DataCallback<OTAStatus> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fkj
    public final ResponseStatus check(@fkj byte[] r4) {
        r4.getClass();
        boolean r1 = false;
        if (r4.length != 0) goto L5;
        byte r0 = true;
    L6:
        if (r0 == true) goto L12;
        if (r4[0] == 1) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length <= 1) goto L18;
        if (r4[1] == 1) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r4.length >= 3) goto L24;
        DataCallback<OTAStatus> r3 = this.listener;
        if (r3 == null) goto L23;
        r3.onResult(new Response.Status(r1, null, 2, 0 == true ? 1 : 0));
    L23:
        return ResponseStatus.COMPLETED;
    L24:
        parse(r4);
        return ResponseStatus.COMPLETED;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<OTAStatus> r4 = this.listener;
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

    public final void parse(@fkj byte[] r5) {
        r5.getClass();
        if (CommonKt.asInt(r5[2]) != 0) goto L9;
        DataCallback<OTAStatus> r4 = this.listener;
        if (r4 == null) goto L28;
        r4.onResult(new Response.Result(new R3OTAStatus(OTAState.DFU_MODE, true)));
        return;
    L28:
        return;
    L9:
        if (CommonKt.asInt(r5[2]) != 1) goto L15;
        DataCallback<OTAStatus> r42 = this.listener;
        if (r42 == null) goto L29;
        r42.onResult(new Response.Result(new R3OTAStatus(OTAState.BATTERY_LOW, false)));
        return;
    L29:
        return;
    L15:
        if (CommonKt.asInt(r5[2]) != 2) goto L20;
        DataCallback<OTAStatus> r43 = this.listener;
        if (r43 == null) goto L30;
        r43.onResult(new Response.Result(new R3OTAStatus(OTAState.NOT_SUPPORTED, false)));
        return;
    L30:
        return;
    L20:
        int r52 = CommonKt.asInt(r5[2]);
        DataCallback<OTAStatus> r44 = this.listener;
        if (r52 != 3) goto L25;
        if (r44 == null) goto L31;
        r44.onResult(new Response.Result(new R3OTAStatus(OTAState.FAILED, false)));
        return;
    L31:
        return;
    L25:
        if (r44 == null) goto L32;
        r44.onResult(new Response.Result(new R3OTAStatus(OTAState.NONE, true)));
        return;
    }

    @fkj
    public final R3EnterOTAMode setData() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new yhm(this));
        return this;
    }
}