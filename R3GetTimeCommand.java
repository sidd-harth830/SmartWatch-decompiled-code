package titan.core.products.reflex_3;

import defpackage.eim;
import defpackage.fkj;
import defpackage.gpj;
import java.util.Calendar;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.DaysList;
import titan.commons.DeviceTime;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3GetTimeCommand implements DataCommand {

    @gpj
    private DataCallback<DeviceTime> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3GetTimeCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3GetTimeCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{2, 3}, r11.getKey(), r6, r7, 96, null);
    }

    private final DaysList getDayOfWeek(int r1) {
        switch(r1) {
            case 0: goto L18;
            case 1: goto L16;
            case 2: goto L14;
            case 3: goto L12;
            case 4: goto L10;
            case 5: goto L8;
            case 6: goto L6;
            default: goto L4;
        };
    L4:
        return DaysList.MONDAY;
    L6:
        return DaysList.SUNDAY;
    L8:
        return DaysList.SATURDAY;
    L10:
        return DaysList.FRIDAY;
    L12:
        return DaysList.THURSDAY;
    L14:
        return DaysList.WEDNESDAY;
    L16:
        return DaysList.TUESDAY;
    L18:
        return DaysList.MONDAY;
    }

    private final void parse(byte[] r7) {
        Calendar r0 = CommonKt.getLocalCalendar();
        r0.set(1, CommonKt.toInt$default(new byte[]{r7[2], r7[3]}, false, 1, null));
        r0.set(2, r7[4] - 1);
        r0.set(5, r7[5]);
        r0.set(11, r7[6]);
        r0.set(12, r7[7]);
        r0.set(13, r7[8]);
        r0.set(13, r7[8]);
        DataCallback<DeviceTime> r1 = this.listener;
        if (r1 == null) goto L6;
        r1.onResult(new Response.Result(new DeviceTime.R3DeviceTime(r0, getDayOfWeek(CommonKt.asInt(r7[9])))));
        return;
    }

    @fkj
    public final R3GetTimeCommand callback(@fkj DataCallback<DeviceTime> r1) {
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
        if (r5[1] == 3) goto L19;
        return ResponseStatus.INCOMPATIBLE;
    L19:
        if (r5.length >= 10) goto L25;
        DataCallback<DeviceTime> r4 = this.listener;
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
        DataCallback<DeviceTime> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3GetTimeCommand get() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new eim(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }
}