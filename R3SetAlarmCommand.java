package titan.core.products.reflex_3;

import defpackage.cjm;
import defpackage.fkj;
import defpackage.gpj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import titan.commons.AlarmType;
import titan.commons.CommonKt;
import titan.commons.CoreAlarm;
import titan.commons.CoreAlarmSet;
import titan.commons.DaysList;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nR3SetAlarmCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3SetAlarmCommand.kt\ntitan/core/products/reflex_3/R3SetAlarmCommand\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,143:1\n1915#2,2:144\n*S KotlinDebug\n*F\n+ 1 R3SetAlarmCommand.kt\ntitan/core/products/reflex_3/R3SetAlarmCommand\n*L\n88#1:144,2\n*E\n"})
public final class R3SetAlarmCommand implements DataCommand {

    @gpj
    private DataCallback<CoreAlarmSet> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3SetAlarmCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3SetAlarmCommand r12) {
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
    public final R3SetAlarmCommand callback(@fkj DataCallback<CoreAlarmSet> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r4) {
        r4.getClass();
        if (r4.length != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == true) goto L12;
        if (r4[0] == 3) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r4.length > 1) goto L14;
    L17:
        parse(r4);
        return ResponseStatus.COMPLETED;
    L14:
        if (r4[1] == 2) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<CoreAlarmSet> r4 = this.listener;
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

    public final void parse(@fkj byte[] r6) {
        r6.getClass();
        boolean r2 = true;
        int r3 = 2;
        String r4 = null;
        byte r42 = 0;
        byte r43 = 0;
        byte r44 = 0;
        byte r45 = 0;
        byte r46 = 0;
        if (r6.length <= 3) goto L16;
        int r62 = CommonKt.asInt(r6[2]);
        if (r62 == 0) goto L12;
        if (r62 != 1) goto L23;
        DataCallback<CoreAlarmSet> r5 = this.listener;
        if (r5 == null) goto L20;
        r5.onResult(new Response.Status(false, r4, r3, r46 == true ? 1 : 0));
        return;
    L20:
        return;
    L23:
        return;
    L12:
        DataCallback<CoreAlarmSet> r52 = this.listener;
        if (r52 == null) goto L21;
        r52.onResult(new Response.Status(r2, r45 == true ? 1 : 0, r3, r44 == true ? 1 : 0));
        return;
    L21:
        return;
    L16:
        DataCallback<CoreAlarmSet> r53 = this.listener;
        if (r53 == null) goto L22;
        r53.onResult(new Response.Status(r2, r43 == true ? 1 : 0, r3, r42 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3SetAlarmCommand setData(@fkj CoreAlarmSet r19) {
        r19.getClass();
        ArrayList<CoreAlarm> r1 = r19.getList();
        int r2 = 2;
        CoreAlarm r3 = null;
        byte r32 = 0;
        byte r33 = 0;
        boolean r4 = false;
        if (r1 != null) goto L5;
    L26:
        DataCallback<CoreAlarmSet> r12 = this.listener;
        if (r12 == null) goto L29;
        r12.onResult(new Response.Status(r4, r33 == true ? 1 : 0, r2, r32 == true ? 1 : 0));
    L29:
        return this;
    L5:
        if (r1.isEmpty() == true) goto L26;
        ArrayList<CoreAlarm> r13 = r19.getList();
        if (r13 == null) goto L10;
        r3 = r13.get(0);
    L10:
        byte r122 = 85;
        if (r3 == null) goto L23;
        byte r132 = (byte) r3.getAlarmId();
        if (r3.isDelete() == false) goto L15;
        r122 = -86;
    L15:
        byte r14 = AlarmType.Companion.getReflex3Conversion(r3.getAlarmType());
        byte r15 = (byte) r3.getHour();
        byte r16 = (byte) r3.getMinute();
        if (r3.getRepeatAlarmWeekly() == true) goto L18;
    L21:
        boolean r5 = false;
    L22:
        final byte[] r6 = {3, 2, r132, r122, r14, r15, r16, repetitionDays(r5, r3.getAlarmRepetitionDays()), (byte) r3.getSnoozeDuration()};
    L24:
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new cjm(r6, this));
        return this;
    L18:
        if (r3.getEnableAlarm() == false) goto L21;
        r5 = true;
        goto L22
    L23:
        r6 = new byte[]{3, 2, 0, 85, 7, 0, 0, 0, 0};
        goto L24
    }
}