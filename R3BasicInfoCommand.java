package titan.core.products.reflex_3;

import com.titan.logger.LogEventKt;
import defpackage.fkj;
import defpackage.gpj;
import defpackage.lhm;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.BandMode;
import titan.commons.BatteryStatusMode;
import titan.commons.BindingStatus;
import titan.commons.CommonKt;
import titan.commons.DeviceInfo;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3BasicInfoCommand implements DataCommand {

    @gpj
    private DataCallback<DeviceInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3BasicInfoCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3BasicInfoCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{2, 1}, r11.getKey(), r6, r7, 96, null);
    }

    private final void parse(byte[] r13) {
        int r1 = CommonKt.toInt(new byte[]{r13[2], r13[3]}, true);
        String r3 = String.valueOf(CommonKt.asInt(r13[4]));
        if (CommonKt.asInt(r13[5]) != 0) goto L5;
        BandMode r4 = BandMode.SPORTS_MODE;
    L6:
        BatteryStatusMode r5 = BatteryStatusMode.Companion.getMode(CommonKt.asInt(r13[6]));
        int r6 = CommonKt.asInt(r13[7]);
        if (CommonKt.asInt(r13[8]) != 1) goto L9;
        BindingStatus r7 = BindingStatus.BOUNDED;
    L11:
        if (CommonKt.asInt(r13[9]) != 1) goto L13;
        boolean r8 = true;
        String r2 = r3;
        BandMode r32 = r4;
        BatteryStatusMode r42 = r5;
        int r52 = r6;
        BindingStatus r62 = r7;
        boolean r72 = true;
    L15:
        if (CommonKt.asInt(r13[10]) == r8) goto L18;
        r8 = false;
    L18:
        R3DeviceInfo r0 = new R3DeviceInfo(r1, r2, r32, r42, r52, r62, r72, r8);
        LogEventKt.coreLogger$default("Device Info:" + CommonKt.getGson().toJson(r0), null, false, 6, null);
        System.out.println("Device Info:" + CommonKt.getGson().toJson(r0));
        DataCallback<DeviceInfo> r12 = this.listener;
        if (r12 == null) goto L22;
        r12.onResult(new Response.Result(r0));
        return;
    L22:
        return;
    L13:
        r8 = true;
        r2 = r3;
        r32 = r4;
        r42 = r5;
        r52 = r6;
        r62 = r7;
        r72 = false;
        goto L15
    L9:
        r7 = BindingStatus.UN_BOUNDED;
        goto L11
    L5:
        r4 = BandMode.SLEEP_MODE;
        goto L6
    }

    @fkj
    public final R3BasicInfoCommand callback(@fkj DataCallback<DeviceInfo> r1) {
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
        if (r5[1] == 1) goto L19;
        return ResponseStatus.INCOMPATIBLE;
    L19:
        if (r5.length >= 11) goto L25;
        DataCallback<DeviceInfo> r4 = this.listener;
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
        DataCallback<DeviceInfo> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3BasicInfoCommand getData() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new lhm(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }
}