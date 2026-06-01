package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.hkm;
import java.util.Calendar;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.UserInfo;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3UserInfoCommand implements DataCommand {

    @gpj
    private DataCallback<UserInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3UserInfoCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3UserInfoCommand r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3UserInfoCommand callback(@fkj DataCallback<UserInfo> r1) {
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
        if (r4[1] == 16) goto L17;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<UserInfo> r4 = this.listener;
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
        DataCallback<UserInfo> r3 = this.listener;
        if (r3 == null) goto L6;
        String r2 = null;
        r3.onResult(new Response.Status(true, r2, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3UserInfoCommand setData(@fkj UserInfo.R3UserInfo r14) {
        r14.getClass();
        int r0 = r14.getWeight() * 100;
        Calendar r1 = Calendar.getInstance();
        r1.setTime(r14.getDateOfBirth());
        final byte[] r11 = {3, 16, (byte) r14.getHeight(), CommonKt.toBytes(r0)[1], CommonKt.toBytes(r0)[0], r14.isMale(), CommonKt.toBytes(r1.get(1))[1], CommonKt.toBytes(r1.get(1))[0], (byte) (r1.get(2) + 1), (byte) r1.get(5)};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new hkm(r11, this));
        return this;
    }
}