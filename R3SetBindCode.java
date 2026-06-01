package titan.core.products.reflex_3;

import defpackage.ejm;
import defpackage.fkj;
import defpackage.gpj;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import titan.commons.BindingStatus;
import titan.commons.CommonKt;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nR3SetBindCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3SetBindCode.kt\ntitan/core/products/reflex_3/R3SetBindCode\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,102:1\n1198#2,2:103\n*S KotlinDebug\n*F\n+ 1 R3SetBindCode.kt\ntitan/core/products/reflex_3/R3SetBindCode\n*L\n28#1:103,2\n*E\n"})
public final class R3SetBindCode implements DataCommand {

    @gpj
    private DataCallback<BindingStatus> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3SetBindCode(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static TaskPackage a(Ref.ObjectRef r11, R3SetBindCode r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, (byte[]) r11.element, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3SetBindCode callback(@fkj DataCallback<BindingStatus> r1) {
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
        if (r5[0] == 4) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r5.length <= 1) goto L18;
        if (r5[1] == 3) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r5.length >= 3) goto L24;
        DataCallback<BindingStatus> r4 = this.listener;
        if (r4 == null) goto L23;
        r4.onResult(new Response.Status(r1, null, 2, 0 == true ? 1 : 0));
    L23:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L24:
        parse(r5);
        return ResponseStatus.COMPLETED;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<BindingStatus> r4 = this.listener;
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
        int r0 = 2;
        int r42 = CommonKt.asInt(r4[2]);
        if (r42 != 0) goto L5;
        DataCallback<BindingStatus> r3 = this.listener;
        if (r3 == null) goto L25;
        r3.onResult(new Response.Result(BindingStatus.BOUNDED));
        return;
    L25:
        return;
    L5:
        if (r42 == 1) goto L14;
        DataCallback<BindingStatus> r32 = this.listener;
        if (r42 == 2) goto L11;
        if (r32 == null) goto L22;
        r32.onResult(new Response.Status(false, null, r0, 0 == true ? 1 : 0));
        return;
    L22:
        return;
    L11:
        if (r32 == null) goto L23;
        r32.onResult(new Response.Result(BindingStatus.RE_BOUND_REQUIRED));
        return;
    L23:
        return;
    L14:
        DataCallback<BindingStatus> r33 = this.listener;
        if (r33 == null) goto L24;
        r33.onResult(new Response.Result(BindingStatus.UN_BOUNDED));
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, byte[]] */
    /* JADX WARN: Type inference failed for: r2v7, types: [T, byte[]] */
    @fkj
    public final R3SetBindCode setData(@fkj String r5) {
        r5.getClass();
        final Ref.ObjectRef r0 = new Ref.ObjectRef();
        ?? r1 = {4, 3, 2, 2, 0};
        r0.element = r1;
        r0.element = ArraysKt.plus((byte[]) r1, (byte) r5.length());
        int r12 = 0;
    L4:
        if (r12 >= r5.length()) goto L6;
        char r2 = r5.charAt(r12);
        r0.element = ArraysKt.plus((byte[]) r0.element, (byte) Integer.parseInt(String.valueOf(r2)));
        r12 = r12 + 1;
        goto L4
    L6:
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new ejm(r0, this));
        return this;
    }
}