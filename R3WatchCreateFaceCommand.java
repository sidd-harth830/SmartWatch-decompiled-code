package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.ikm;
import java.util.UUID;
import kotlin.Pair;
import kotlin.text.Charsets;
import titan.commons.CommonKt;
import titan.commons.WatchFaceInfo;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3WatchCreateFaceCommand implements DataCommand {

    @gpj
    private DataCallback<WatchFaceInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3WatchCreateFaceCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3WatchCreateFaceCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    private final void parse(byte[] r4) {
        int r0 = 2;
        int r42 = CommonKt.asInt(r4[2]);
        DataCallback<WatchFaceInfo> r3 = this.listener;
        String r1 = null;
        byte r12 = 0;
        byte r13 = 0;
        byte r14 = 0;
        if (r42 != 0) goto L7;
        if (r3 == null) goto L10;
        r3.onResult(new Response.Status(true, r1, r0, r14 == true ? 1 : 0));
        return;
    L10:
        return;
    L7:
        if (r3 == null) goto L11;
        r3.onResult(new Response.Status(false, r13 == true ? 1 : 0, r0, r12 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3WatchCreateFaceCommand callback(@fkj DataCallback<WatchFaceInfo> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r4) {
        r4.getClass();
        if (r4.length == 0) goto L5;
        boolean r0 = false;
        if (r4[0] == (-47)) goto L11;
        return ResponseStatus.INCOMPATIBLE;
    L11:
        if (r4.length <= 1) goto L17;
        if (r4[1] == 1) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L17:
        if (r4.length >= 3) goto L23;
        DataCallback<WatchFaceInfo> r3 = this.listener;
        if (r3 == null) goto L22;
        String r2 = null;
        r3.onResult(new Response.Status(r0, r2, 2, 0 == true ? 1 : 0));
    L22:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L23:
        parse(r4);
        return ResponseStatus.COMPLETED;
    L5:
        return ResponseStatus.INCOMPATIBLE;
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<WatchFaceInfo> r4 = this.listener;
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
    public final R3WatchCreateFaceCommand setWatchFace(@fkj WatchFaceInfo.R3CreateWatch r11) {
        r11.getClass();
        if (r11.getFileName().length() <= 12) goto L5;
        byte[] r0 = r11.getFileName().substring(0, 12).getBytes(Charsets.UTF_8);
        r0.getClass();
    L8:
        byte[] r112 = CommonKt.to32BitByte(r11.getFileSize());
        final byte[] r113 = CommonKt.byteMerge(new byte[]{-47, 1, -1, r112[3], r112[2], r112[1], r112[0], 2}, r0);
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new ikm(r113, this));
        return this;
    L5:
        r0 = new byte[12];
        byte[] r2 = r11.getFileName().getBytes(Charsets.UTF_8);
        r2.getClass();
        int r3 = r2.length;
        int r4 = 0;
    L6:
        if (r4 >= r3) goto L8;
        r0[r4] = r2[r4];
        r4 = r4 + 1;
        goto L6
    }
}