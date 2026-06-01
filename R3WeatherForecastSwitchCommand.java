package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.xkm;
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
public final class R3WeatherForecastSwitchCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3WeatherForecastSwitchCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3WeatherForecastSwitchCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    private final void parse(byte[] r4) {
        if (r4.length >= 3) goto L6;
        failed();
        return;
    L6:
        DataCallback<Boolean> r3 = this.listener;
        if (r3 == null) goto L14;
        int r1 = 2;
        if (CommonKt.asInt(r4[2]) != 0) goto L11;
        boolean r42 = true;
    L12:
        r3.onResult(new Response.Status(r42, null, r1, 0 == true ? 1 : 0));
        return;
    L11:
        r42 = false;
        goto L12
    }

    @fkj
    public final R3WeatherForecastSwitchCommand callback(@fkj DataCallback<Boolean> r1) {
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
        if (r5[0] == 3) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r5.length > 1) goto L14;
    L20:
        parse(r5);
        return ResponseStatus.COMPLETED;
    L14:
        if (r5[1] == 45) goto L20;
        DataCallback<Boolean> r4 = this.listener;
        if (r4 == null) goto L19;
        r4.onResult(new Response.Status(r1, null, 2, 0 == true ? 1 : 0));
    L19:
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
    public final R3WeatherForecastSwitchCommand setData(boolean r4) {
        if (r4 == false) goto L4;
        byte r42 = -86;
    L5:
        final byte[] r1 = {3, 45, r42};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new xkm(r1, this));
        return this;
    L4:
        r42 = 85;
        goto L5
    }
}