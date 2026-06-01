package titan.core.products.reflex_3;

import android.os.Handler;
import defpackage.fkj;
import defpackage.gpj;
import defpackage.mkm;
import defpackage.nkm;
import defpackage.ofy;
import defpackage.okm;
import defpackage.pkm;
import defpackage.qkm;
import defpackage.rkm;
import defpackage.skm;
import defpackage.tkm;
import defpackage.ukm;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.text.Charsets;
import titan.commons.CommonKt;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3WatchFaces implements DataCommand {

    @fkj
    public static final R3WatchFaces INSTANCE = null;
    private static int currentLength;

    @gpj
    private static byte[] dataPacket;

    @gpj
    private static DataCallback<Boolean> listener;

    static {
        INSTANCE = new R3WatchFaces();
    }

    private R3WatchFaces() {
    }

    public static TaskPackage a(byte[] r11) {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
    }

    public static TaskPackage b(byte[] r11) {
        Pair r2 = null;
        boolean r3 = false;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
    }

    public static TaskPackage c(byte[] r11) {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
    }

    public static void d() {
        INSTANCE.transferWatchFace();
    }

    public static TaskPackage e() {
        Pair r1 = new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb");
        byte[] r2 = {51, ofy.k2, ofy.A1, ofy.k2, ofy.A1, 1, 18, 0, 8, 0, 0, 0, 2};
        byte[] r3 = "watch2".getBytes(Charsets.UTF_8);
        r3.getClass();
        Pair r22 = null;
        boolean r32 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(r1, r22, r32, ArraysKt.plus(r2, r3), r5, r6, r7, 96, null);
    }

    private final void endTransfer() {
        final byte[] r4 = {-47, 3, 5, -116, 30, 0};
        String r0 = null;
        byte r02 = 0;
        boolean r1 = true;
        CommManagerKt.getSmartWearableManager$default(null, 1, null).getWearable().executeCommand(new rkm(r4));
        DataCallback<Boolean> r42 = listener;
        if (r42 == null) goto L6;
        r42.onResult(new Response.Status(r1, r0, 2, r02 == true ? 1 : 0));
        return;
    }

    public static TaskPackage f(byte[] r11) {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
    }

    public static TaskPackage g(byte[] r11) {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
    }

    public static TaskPackage h(byte[] r11) {
        Pair r2 = null;
        boolean r3 = true;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r5, r6, r7, 96, null);
    }

    public static void i() {
        INSTANCE.transferWatchFace();
    }

    private final void setPRN() {
        final byte[] r2 = {-47, 5, 10};
        CommManagerKt.getSmartWearableManager$default(null, 1, null).getWearable().executeCommand(new skm(r2));
    }

    private final void transferWatchFace() {
        int r1 = 0;
    L4:
        if (r1 >= 10) goto L24;
        byte[] r2 = dataPacket;
        if (r2 == null) goto L8;
        int r22 = r2.length;
    L9:
        System.out.println("CurrentLength-" + currentLength);
        int r3 = currentLength;
        if (r3 >= (r22 - 1)) goto L11;
        if ((r3 + 114) >= r22) goto L16;
        r22 = r3 + 114;
    L16:
        System.out.println("MaxLength-" + r22);
        byte[] r32 = dataPacket;
        if (r32 == null) goto L19;
        byte[] r33 = ArraysKt.copyOfRange(r32, currentLength, r22);
    L20:
        currentLength = r22;
        if (r33 == null) goto L23;
        final byte[] r23 = CommonKt.byteMerge(new byte[]{-47, 2, 0}, r33);
        CommManagerKt.getSmartWearableManager$default(null, 1, null).getWearable().executeCommand(new qkm(r23));
    L23:
        r1 = r1 + 1;
        goto L4
    L19:
        r33 = null;
        goto L20
    L11:
        endTransfer();
        return;
    L8:
        r22 = 0;
        goto L9
    }

    @fkj
    public final R3WatchFaces callback(@fkj DataCallback<Boolean> r1) {
        r1.getClass();
        listener = r1;
        return this;
    }

    public final boolean check(@fkj byte[] r5) {
        r5.getClass();
        if (r5.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L11;
        if (r5[0] == (-47)) goto L11;
        return false;
    L11:
        if (r5.length <= 2) goto L18;
        if (r5[1] != 1) goto L18;
        if (r5[2] != 0) goto L18;
        System.out.println("start key received");
        setPRN();
    L27:
        return true;
    L18:
        if (r5.length <= 1) goto L23;
        if (r5[1] != 5) goto L23;
        System.out.println("prn received");
        new Handler().postDelayed(new tkm(), 1000);
    L23:
        if (r5.length <= 1) goto L27;
        if (r5[1] != 2) goto L27;
        System.out.println("data key received");
        new Handler().postDelayed(new ukm(), 500);
        goto L27
    L5:
        r0 = false;
        goto L6
    }

    @fkj
    public final R3WatchFaces deleteWatchFace() {
        CommManagerKt.getSmartWearableManager$default(null, 1, null).getWearable().executeCommand(new mkm());
        return this;
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<Boolean> r4 = listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return null;
    }

    public final void parse(@fkj byte[] r4) {
        r4.getClass();
        DataCallback<Boolean> r3 = listener;
        if (r3 == null) goto L6;
        String r2 = null;
        r3.onResult(new Response.Status(true, r2, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3WatchFaces setFastMode() {
        final byte[] r0 = {3, 53, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        String r1 = null;
        byte r12 = 0;
        boolean r2 = true;
        CommManagerKt.getSmartWearableManager$default(null, 1, null).getWearable().executeCommand(new okm(r0));
        DataCallback<Boolean> r02 = listener;
        if (r02 == null) goto L5;
        r02.onResult(new Response.Status(r2, r1, 2, r12 == true ? 1 : 0));
    L5:
        return this;
    }

    @fkj
    public final R3WatchFaces setSlowMode() {
        final byte[] r0 = {3, 53, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        String r1 = null;
        byte r12 = 0;
        boolean r2 = true;
        CommManagerKt.getSmartWearableManager$default(null, 1, null).getWearable().executeCommand(new nkm(r0));
        DataCallback<Boolean> r02 = listener;
        if (r02 == null) goto L5;
        r02.onResult(new Response.Status(r2, r1, 2, r12 == true ? 1 : 0));
    L5:
        return this;
    }

    @fkj
    public final R3WatchFaces setWatchFace(@fkj byte[] r10, @fkj String r11) {
        r10.getClass();
        r11.getClass();
        dataPacket = r10;
        currentLength = 0;
        byte[] r102 = CommonKt.to32BitByte(r10.length);
        System.out.println("Size Array-" + r102);
        if (r11.length() <= 12) goto L5;
        r11 = r11.substring(0, 12);
    L5:
        byte[] r7 = {-47, 1, -1, r102[3], r102[2], r102[1], r102[0], 2};
        byte[] r103 = r11.getBytes(Charsets.UTF_8);
        r103.getClass();
        final byte[] r104 = CommonKt.byteMerge(r7, CommonKt.byteMerge(r103, new byte[]{0, 0, 0, 0, 0, 0}));
        CommManagerKt.getSmartWearableManager$default(null, 1, null).getWearable().executeCommand(new pkm(r104));
        return this;
    }
}