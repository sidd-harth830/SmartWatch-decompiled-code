package titan.core.products.reflex_3;

import defpackage.fjm;
import defpackage.fkj;
import defpackage.gpj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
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
@SourceDebugExtension({"SMAP\nR3SetDNDCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3SetDNDCommand.kt\ntitan/core/products/reflex_3/R3SetDNDCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,106:1\n1915#2,2:107\n*S KotlinDebug\n*F\n+ 1 R3SetDNDCommand.kt\ntitan/core/products/reflex_3/R3SetDNDCommand\n*L\n70#1:107,2\n*E\n"})
public final class R3SetDNDCommand implements DataCommand {

    @gpj
    private DataCallback<CoreDND> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3SetDNDCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3SetDNDCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    private final byte repetitionDays(boolean r4, ArrayList<DaysList> r5) {
        if (r4 == false) goto L5;
        String r42 = "1";
    L6:
        Iterator<T> r1 = DaysList.Companion.getDaysList(DaysList.MONDAY).iterator();
    L8:
        if (r1.hasNext() == false) goto L14;
        if (r5.contains((DaysList) r1.next()) == true) goto L11;
        r42 = r42 + "0";
        goto L8
    L11:
        r42 = r42 + "1";
        goto L8
    L14:
        return (byte) CommonKt.toDecimal(StringsKt.reversed(r42).toString());
    L5:
        r42 = "0";
        goto L6
    }

    @fkj
    public final R3SetDNDCommand callback(@fkj DataCallback<CoreDND> r1) {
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
        DataCallback<CoreDND> r3 = this.listener;
        if (r3 == null) goto L21;
        r3.onResult(new Response.Status(r2, null, 2, 0 == true ? 1 : 0));
    L21:
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 41) goto L17;
        return ResponseStatus.INCOMPATIBLE;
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

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    @fkj
    public final R3SetDNDCommand set(@fkj CoreDND r12) {
        r12.getClass();
        if (r12.isOn() == false) goto L5;
        byte r0 = -86;
    L6:
        byte r1 = (byte) r12.getStart().getFirst().intValue();
        byte r2 = (byte) r12.getStart().getSecond().intValue();
        byte r3 = (byte) r12.getEnd().getFirst().intValue();
        byte r4 = (byte) r12.getEnd().getSecond().intValue();
        if (r12.isTimeBased() == false) goto L9;
        byte r5 = 2;
    L10:
        final byte[] r8 = {3, 41, r0, r1, r2, r3, r4, r5, repetitionDays(r12.getRepeatWeekly(), r12.getRepeatDaysList())};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new fjm(r8, this));
        return this;
    L9:
        r5 = 1;
        goto L10
    L5:
        r0 = 85;
        goto L6
    }
}