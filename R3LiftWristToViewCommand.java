package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.oim;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.CoreLiftWristToView;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3LiftWristToViewCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3LiftWristToViewCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3LiftWristToViewCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3LiftWristToViewCommand callback(@fkj DataCallback<Boolean> r1) {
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
        if (r5[0] == 3) goto L13;
        return ResponseStatus.INCOMPATIBLE;
    L13:
        if (r5.length <= 1) goto L19;
        if (r5[1] == 40) goto L19;
        return ResponseStatus.INCOMPATIBLE;
    L19:
        if (r5.length >= 3) goto L25;
        DataCallback<Boolean> r4 = this.listener;
        if (r4 == null) goto L24;
        r4.onResult(new Response.Status(r1, null, 2, 0 == true ? 1 : 0));
    L24:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L25:
        parse(r5);
        return ResponseStatus.COMPLETED;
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

    public final void parse(@fkj byte[] r5) {
        r5.getClass();
        int r0 = 2;
        int r52 = CommonKt.asInt(r5[2]);
        boolean r1 = true;
        String r2 = null;
        byte r22 = 0;
        byte r23 = 0;
        byte r24 = 0;
        byte r25 = 0;
        byte r26 = 0;
        byte r27 = 0;
        byte r28 = 0;
        if (r52 == 0) goto L18;
        boolean r3 = false;
        if (r52 == 1) goto L14;
        DataCallback<Boolean> r4 = this.listener;
        if (r52 == 2) goto L11;
        if (r4 == null) goto L22;
        r4.onResult(new Response.Status(r3, r2, r0, r28 == true ? 1 : 0));
        return;
    L22:
        return;
    L11:
        if (r4 == null) goto L23;
        r4.onResult(new Response.Status(r3, r27 == true ? 1 : 0, r0, r26 == true ? 1 : 0));
        return;
    L23:
        return;
    L14:
        DataCallback<Boolean> r42 = this.listener;
        if (r42 == null) goto L24;
        r42.onResult(new Response.Status(r3, r25 == true ? 1 : 0, r0, r24 == true ? 1 : 0));
        return;
    L24:
        return;
    L18:
        DataCallback<Boolean> r43 = this.listener;
        if (r43 == null) goto L25;
        r43.onResult(new Response.Status(r1, r23 == true ? 1 : 0, r0, r22 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3LiftWristToViewCommand set(@fkj CoreLiftWristToView r11) {
        r11.getClass();
        if (r11.isEnabled() == false) goto L5;
        byte r0 = -86;
    L6:
        final byte[] r6 = {3, 40, r0, (byte) r11.getDisplayDuration(), r11.isTimeRange(), (byte) r11.getStartHour(), (byte) r11.getStartMin(), (byte) r11.getEndHour(), (byte) r11.getEndMin()};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new oim(r6, this));
        return this;
    L5:
        r0 = 85;
        goto L6
    }
}