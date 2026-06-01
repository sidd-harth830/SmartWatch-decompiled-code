package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.ohm;
import defpackage.phm;
import defpackage.qhm;
import defpackage.rhm;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import titan.commons.CameraMode;
import titan.commons.CommonKt;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3CameraCommand implements DataCommand {

    @gpj
    private DataCallback<Boolean> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3CameraCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3CameraCommand r12) {
        Pair r2 = null;
        boolean r3 = false;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    public static TaskPackage b(byte[] r11, R3CameraCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    public static TaskPackage c(byte[] r11, R3CameraCommand r12) {
        Pair r2 = null;
        boolean r3 = false;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    public static TaskPackage d(byte[] r11, R3CameraCommand r12) {
        Pair r2 = null;
        boolean r3 = false;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    private final R3CameraCommand sendCaptureAck() {
        final byte[] r0 = {7, 1, 0};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new phm(r0, this));
        return this;
    }

    private final R3CameraCommand sendCloseAck() {
        final byte[] r0 = {7, 1, 0};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new rhm(r0, this));
        return this;
    }

    private final R3CameraCommand sendOpenAck() {
        final byte[] r0 = {7, 64, 0};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new qhm(r0, this));
        return this;
    }

    @fkj
    public final R3CameraCommand callback(@fkj DataCallback<Boolean> r1) {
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
        if (r0 == false) goto L8;
    L11:
        int r3 = 2;
        if (r5.length <= 1) goto L18;
        if (r5[1] == 2) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r5.length >= 3) goto L24;
        DataCallback<Boolean> r4 = this.listener;
        if (r4 == null) goto L23;
        r4.onResult(new Response.Status(r1, null, r3, 0 == true ? 1 : 0));
    L23:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L24:
        parse(r5);
        return ResponseStatus.COMPLETED;
    L8:
        if (r5[0] == 6) goto L11;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @fkj
    public final ResponseStatus checkEventControl(@fkj byte[] r6) {
        r6.getClass();
        if (r6.length != 0) goto L5;
        boolean r0 = true;
    L7:
        if (r0 == true) goto L13;
        if (r6[0] == 7) goto L13;
        return ResponseStatus.INCOMPATIBLE;
    L13:
        if (r6.length <= 2) goto L35;
        if (ArraysKt.contains(R3CameraCommandKt.access$getCameraActionCommands$p(), r6[2]) == false) goto L35;
        byte r02 = r6[1];
        if (r02 == 64) goto L19;
    L22:
        if (r02 == 1) goto L24;
    L27:
        if (r02 != 1) goto L33;
        if (r6[2] != 6) goto L33;
        sendCaptureAck();
        return ResponseStatus.COMPLETED;
    L33:
        return ResponseStatus.INCOMPATIBLE;
    L24:
        if (r6[2] != 11) goto L27;
        sendCloseAck();
        return ResponseStatus.COMPLETED;
    L19:
        if (r6[2] != 7) goto L22;
        sendOpenAck();
        return ResponseStatus.COMPLETED;
    L35:
        return ResponseStatus.INCOMPATIBLE;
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

    public final void parse(@fkj byte[] r4) {
        r4.getClass();
        DataCallback<Boolean> r3 = this.listener;
        if (r3 == null) goto L10;
        int r1 = 2;
        if (CommonKt.asInt(r4[2]) != 0) goto L7;
        boolean r42 = true;
    L8:
        r3.onResult(new Response.Status(r42, null, r1, 0 == true ? 1 : 0));
        return;
    L7:
        r42 = false;
        goto L8
    }

    @fkj
    public final R3CameraCommand setData(@fkj CameraMode r5) {
        r5.getClass();
        if (r5 != CameraMode.START_CAMERA) goto L5;
        byte r52 = 0;
    L6:
        final byte[] r0 = {6, 2, r52};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new ohm(r0, this));
        return this;
    L5:
        r52 = 1;
        goto L6
    }
}