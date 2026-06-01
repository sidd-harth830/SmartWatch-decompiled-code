package titan.core.products.reflex_3;

import defpackage.cim;
import defpackage.fkj;
import defpackage.gpj;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import titan.commons.CommonKt;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3FindPhoneCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3FindPhoneCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3FindPhoneCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3FindPhoneCommand callback(@fkj DataCallback<Boolean> r1) {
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
        if (r4[0] == 3) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length > 1) goto L14;
    L17:
        parse(r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 38) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @fkj
    public final ResponseStatus checkEventControl(@fkj byte[] r3) {
        r3.getClass();
        if (r3.length != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L12;
        if (r3[0] == 7) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r3.length <= 1) goto L18;
        if (r3[1] == 2) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r3.length <= 2) goto L24;
        if (ArraysKt.contains(R3FindPhoneCommandKt.access$getFindPhoneActionCommands$p(), r3[2]) == false) goto L24;
        return ResponseStatus.COMPLETED;
    L24:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L5:
        r2 = false;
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

    public final void getFindPhoneEvent(@fkj byte[] r2) {
        r2.getClass();
        if (r2.length <= 2) goto L6;
        CommonKt.asInt(r2[2]);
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
    public final R3FindPhoneCommand setData(boolean r5) {
        if (r5 == false) goto L4;
        byte r52 = -86;
    L5:
        final byte[] r0 = {3, 38, r52, 30};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new cim(r0, this));
        return this;
    L4:
        r52 = 85;
        goto L5
    }
}