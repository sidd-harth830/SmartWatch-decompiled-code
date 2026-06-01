package titan.core.products.reflex_3;

import defpackage.dim;
import defpackage.fkj;
import defpackage.gpj;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import titan.commons.CommonKt;
import titan.commons.CoreDND;
import titan.commons.DaysList;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3GetDNDSettingsCommand implements DataCommand {

    @gpj
    private DataCallback<CoreDND> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3GetDNDSettingsCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3GetDNDSettingsCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{2, 48}, r11.getKey(), r6, r7, 96, null);
    }

    private final void parse(byte[] r10) {
        ArrayList r6 = new ArrayList();
        boolean r4 = true;
        String r1 = StringsKt.reversed(CommonKt.convertToBinaryString$default(r10[8], false, 1, null)).toString();
        int r2 = 1;
    L3:
        if (r2 >= 8) goto L17;
        if (Intrinsics.areEqual(String.valueOf(r1.charAt(r2)), "1") == false) goto L15;
        switch(r2) {
            case 0: goto L14;
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L11;
            case 4: goto L10;
            case 5: goto L9;
            case 6: goto L8;
            default: goto L15;
        };
    L8:
        r6.add(DaysList.SATURDAY);
        goto L15
    L9:
        r6.add(DaysList.FRIDAY);
        goto L15
    L10:
        r6.add(DaysList.THURSDAY);
        goto L15
    L11:
        r6.add(DaysList.WEDNESDAY);
        goto L15
    L12:
        r6.add(DaysList.TUESDAY);
        goto L15
    L13:
        r6.add(DaysList.MONDAY);
        goto L15
    L14:
        r6.add(DaysList.SUNDAY);
    L15:
        r2 = r2 + 1;
        goto L3
    L17:
        if (CommonKt.asInt(r10[2]) != 170) goto L19;
        boolean r12 = true;
    L20:
        Pair r22 = new Pair(Integer.valueOf(CommonKt.asInt(r10[3])), Integer.valueOf(CommonKt.asInt(r10[4])));
        boolean r5 = false;
        Pair r3 = new Pair(Integer.valueOf(CommonKt.asInt(r10[5])), Integer.valueOf(CommonKt.asInt(r10[6])));
        if (CommonKt.asInt(r10[7]) != 2) goto L23;
        boolean r102 = false;
        r5 = true;
    L25:
        if (r6.size() > 0) goto L28;
        r4 = r102;
    L28:
        CoreDND r0 = new CoreDND(r12, r22, r3, r4, r5, r6);
        DataCallback<CoreDND> r9 = this.listener;
        if (r9 == null) goto L42;
        r9.onResult(new Response.Result(r0));
        return;
    L42:
        return;
    L23:
        r102 = false;
        goto L25
    L19:
        r12 = false;
        goto L20
    }

    @fkj
    public final R3GetDNDSettingsCommand callback(@fkj DataCallback<CoreDND> r1) {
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
        int r3 = 2;
        if (r0 == true) goto L13;
        if (r5[0] == 2) goto L13;
        return ResponseStatus.INCOMPATIBLE;
    L13:
        if (r5.length <= 1) goto L19;
        if (r5[1] == 48) goto L19;
        return ResponseStatus.INCOMPATIBLE;
    L19:
        if (r5.length >= 9) goto L25;
        DataCallback<CoreDND> r4 = this.listener;
        if (r4 == null) goto L24;
        r4.onResult(new Response.Status(r1, null, r3, 0 == true ? 1 : 0));
    L24:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L25:
        parse(r5);
        return ResponseStatus.COMPLETED;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<CoreDND> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3GetDNDSettingsCommand get() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new dim(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }
}