package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gkm;
import defpackage.gpj;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.UserInfo;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3UnitCommand implements DataCommand {

    @gpj
    private DataCallback<UserInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3UnitCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3UnitCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3UnitCommand callback(@fkj DataCallback<UserInfo> r1) {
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
        if (r0 == true) goto L12;
        if (r4[0] == 3) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length > 1) goto L14;
    L17:
        DataCallback<UserInfo> r3 = this.listener;
        if (r3 == null) goto L21;
        r3.onResult(new Response.Status(r2, null, 2, 0 == true ? 1 : 0));
    L21:
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 17) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<UserInfo> r4 = this.listener;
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
        String r0 = r1.toString();
        System.out.println(r0);
    }

    @fkj
    public final R3UnitCommand setData(@fkj UserInfo.R3UserInfo r10) {
        r10.getClass();
        if (r10.isMetric() == false) goto L5;
        int r0 = 1;
    L6:
        byte r02 = (byte) r0;
        if (r10.is24HourFormat() == false) goto L9;
        int r3 = 1;
    L10:
        final byte[] r5 = {3, 17, r02, r02, r02, (byte) r10.getStrideLength(), 2, (byte) r3, (byte) r10.getRunLength(), 0, 1};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new gkm(r5, this));
        return this;
    L9:
        r3 = 2;
        goto L10
    L5:
        r0 = 2;
        goto L6
    }
}