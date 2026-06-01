package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.mhm;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.CoreBinding;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3BindCommand implements DataCommand {

    @gpj
    private DataCallback<CoreBinding> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3BindCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3BindCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{4, 1, -15, 1, 1, 2, 2, 0}, r11.getKey(), r6, r7, 96, null);
    }

    private final void parse(byte[] r7) {
        int r0 = 2;
        int r1 = CommonKt.asInt(r7[2]);
        boolean r3 = false;
        if (r1 == 0) goto L18;
        String r5 = null;
        byte r52 = 0;
        byte r53 = 0;
        byte r54 = 0;
        if (r1 == 1) goto L14;
        DataCallback<CoreBinding> r6 = this.listener;
        if (r1 == 2) goto L11;
        if (r6 == null) goto L26;
        r6.onResult(new Response.Status(r3, r5, r0, r54 == true ? 1 : 0));
        return;
    L26:
        return;
    L11:
        if (r6 == null) goto L27;
        r6.onResult(new Response.Result(new CoreBinding.R3Binding(true, false, CommonKt.asInt(r7[3]))));
        return;
    L27:
        return;
    L14:
        DataCallback<CoreBinding> r62 = this.listener;
        if (r62 == null) goto L28;
        r62.onResult(new Response.Status(r3, r53 == true ? 1 : 0, r0, r52 == true ? 1 : 0));
        return;
    L28:
        return;
    L18:
        int r02 = CommonKt.asInt(r7[3]);
        DataCallback<CoreBinding> r63 = this.listener;
        if (r02 != 0) goto L23;
        if (r63 == null) goto L29;
        r63.onResult(new Response.Result(new CoreBinding.R3Binding(true, false, CommonKt.asInt(r7[3]))));
        return;
    L29:
        return;
    L23:
        if (r63 == null) goto L30;
        r63.onResult(new Response.Result(new CoreBinding.R3Binding(true, true, CommonKt.asInt(r7[3]))));
        return;
    }

    @fkj
    public final R3BindCommand bind() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new mhm(this));
        return this;
    }

    @fkj
    public final R3BindCommand callback(@fkj DataCallback<CoreBinding> r1) {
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
        if (r5[0] == 4) goto L13;
        return ResponseStatus.INCOMPATIBLE;
    L13:
        if (r5.length <= 1) goto L19;
        if (r5[1] == 1) goto L19;
        return ResponseStatus.INCOMPATIBLE;
    L19:
        if (r5.length >= 4) goto L25;
        DataCallback<CoreBinding> r4 = this.listener;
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
        DataCallback<CoreBinding> r4 = this.listener;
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