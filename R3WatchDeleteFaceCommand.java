package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.jkm;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import titan.commons.CommonKt;
import titan.commons.WatchFaceInfo;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3WatchDeleteFaceCommand implements DataCommand {

    @gpj
    private DataCallback<WatchFaceInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3WatchDeleteFaceCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3WatchDeleteFaceCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    private final void parse(byte[] r6) {
        int r2 = 2;
        String r3 = null;
        byte r32 = 0;
        byte r33 = 0;
        byte r34 = 0;
        if (r6.length > 13) goto L5;
    L12:
        DataCallback<WatchFaceInfo> r5 = this.listener;
        if (r5 == null) goto L17;
        r5.onResult(new Response.Status(false, r33 == true ? 1 : 0, r2, r32 == true ? 1 : 0));
        return;
    L17:
        return;
    L5:
        if (CommonKt.asInt(r6[12]) != 5) goto L7;
    L8:
        DataCallback<WatchFaceInfo> r52 = this.listener;
        if (r52 == null) goto L16;
        r52.onResult(new Response.Status(true, r3, r2, r34 == true ? 1 : 0));
        return;
    L16:
        return;
    L7:
        if (CommonKt.asInt(r6[12]) != 0) goto L12;
        goto L8
    }

    @fkj
    public final R3WatchDeleteFaceCommand callback(@fkj DataCallback<WatchFaceInfo> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r5) {
        r5.getClass();
        if (r5.length == 0) goto L5;
        boolean r0 = false;
        if (r5[0] != 51) goto L9;
        int r3 = 2;
        if (r5.length >= 10) goto L13;
    L19:
        DataCallback<WatchFaceInfo> r4 = this.listener;
        if (r4 == null) goto L23;
        r4.onResult(new Response.Status(r0, null, r3, 0 == true ? 1 : 0));
    L23:
        return ResponseStatus.INCOMPATIBLE;
    L13:
        if (Arrays.equals(CommonKt.byteCopy(r5, 1, 4), R3WatchDeleteFaceCommandKt.access$getFixedHeader$p()) == false) goto L19;
        if (Arrays.equals(CommonKt.byteCopy(r5, 8, 2), R3WatchDeleteFaceCommandKt.access$getKeyId$p()) == false) goto L19;
        parse(r5);
        return ResponseStatus.COMPLETED;
    L9:
        return ResponseStatus.INCOMPATIBLE;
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
    public final R3WatchDeleteFaceCommand setData(@fkj WatchFaceInfo.R3WatchDeleteWatch r8) {
        r8.getClass();
        byte[] r0 = ArraysKt.plus(R3WatchDeleteFaceCommandKt.access$getFixedHeader$p(), (byte) 1);
        byte[] r82 = ArraysKt.plus(ArraysKt.plus(ArraysKt.plus(R3WatchDeleteFaceCommandKt.access$getKeyId$p(), R3WatchDeleteFaceCommandKt.access$getSeq$p()), (byte) 2), r8.getFileName());
        int r2 = (r0.length + r82.length) + 2;
        final byte[] r83 = ArraysKt.plus(ArraysKt.plus(ArraysKt.plus(new byte[]{51}, r0), new byte[]{CommonKt.toBytes(r2)[1], CommonKt.toBytes(r2)[0]}), r82);
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new jkm(r83, this));
        return this;
    }
}