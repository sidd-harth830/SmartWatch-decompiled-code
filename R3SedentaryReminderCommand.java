package titan.core.products.reflex_3;

import defpackage.bjm;
import defpackage.fkj;
import defpackage.gpj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import titan.commons.CommonKt;
import titan.commons.DaysList;
import titan.commons.Sedentary;
import titan.commons.SedentaryReminder;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nR3SedentaryReminderCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3SedentaryReminderCommand.kt\ntitan/core/products/reflex_3/R3SedentaryReminderCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,109:1\n1915#2,2:110\n*S KotlinDebug\n*F\n+ 1 R3SedentaryReminderCommand.kt\ntitan/core/products/reflex_3/R3SedentaryReminderCommand\n*L\n73#1:110,2\n*E\n"})
public final class R3SedentaryReminderCommand implements DataCommand {

    @gpj
    private DataCallback<SedentaryReminder> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3SedentaryReminderCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3SedentaryReminderCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    private final byte[] repetitionDays(boolean r4, ArrayList<DaysList> r5) {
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
        return CommonKt.toBytes(CommonKt.toDecimal(StringsKt.reversed(r42).toString()));
    L5:
        r42 = "0";
        goto L6
    }

    @fkj
    public final R3SedentaryReminderCommand callback(@fkj DataCallback<SedentaryReminder> r1) {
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
        DataCallback<SedentaryReminder> r3 = this.listener;
        if (r3 == null) goto L21;
        r3.onResult(new Response.Status(r2, null, 2, 0 == true ? 1 : 0));
    L21:
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 32) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<SedentaryReminder> r4 = this.listener;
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
    public final R3SedentaryReminderCommand set(@fkj SedentaryReminder r12) {
        r12.getClass();
        byte[] r0 = repetitionDays(r12.getList().get(0).getRepeatSedentary(), r12.getList().get(0).getRepeatDaysList());
        Sedentary r122 = r12.getList().get(0);
        r122.getClass();
        Sedentary r123 = r122;
        final byte[] r9 = {3, 32, (byte) r123.getStart().getFirst().intValue(), (byte) r123.getStart().getSecond().intValue(), (byte) r123.getEnd().getFirst().intValue(), (byte) r123.getEnd().getSecond().intValue(), CommonKt.toBytes(r123.getInterval())[1], CommonKt.toBytes(r123.getInterval())[0], r0[1], r0[0]};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new bjm(r9, this));
        return this;
    }
}