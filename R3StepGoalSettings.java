package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.yjm;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.CommonKt;
import titan.commons.GoalType;
import titan.commons.UserInfo;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3StepGoalSettings implements DataCommand {

    @gpj
    private DataCallback<UserInfo> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3StepGoalSettings(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3StepGoalSettings r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3StepGoalSettings callback(@fkj DataCallback<UserInfo> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @fkj
    public final ResponseStatus check(@fkj byte[] r5) {
        r5.getClass();
        boolean r2 = true;
        if (r5.length != 0) goto L5;
        byte r0 = true;
    L7:
        if (r0 == true) goto L13;
        if (r5[0] == 3) goto L13;
        return ResponseStatus.INCOMPATIBLE;
    L13:
        if (r5.length > 1) goto L15;
    L18:
        DataCallback<UserInfo> r4 = this.listener;
        if (r4 == null) goto L22;
        r4.onResult(new Response.Status(r2, null, 2, 0 == true ? 1 : 0));
    L22:
        return ResponseStatus.COMPLETED;
    L15:
        if (r5[1] == 3) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r0 = false;
        goto L7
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

    @fkj
    public final R3StepGoalSettings setData(@fkj UserInfo.R3UserGoalSettings r12) {
        r12.getClass();
        int r0 = r12.getSleepTarget() / 60;
        int r1 = r12.getSleepTarget() % 60;
        byte[] r2 = CommonKt.to32BitByte(r12.getStepsTarget());
        final byte[] r10 = {3, 3, GoalType.Companion.getValue(r12.getGoalType()), r2[3], r2[2], r2[1], r2[0], (byte) r0, (byte) r1};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new yjm(r10, this));
        return this;
    }
}