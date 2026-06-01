package titan.core.products.reflex_3;

import defpackage.ajm;
import defpackage.fkj;
import defpackage.gpj;
import java.util.UUID;
import kotlin.Pair;
import titan.commons.BindingStatus;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3PinPairingEnable implements DataCommand {

    @gpj
    private DataCallback<BindingStatus> listener;

    @fkj
    private final String productKey;

    public R3PinPairingEnable(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
    }

    public static TaskPackage a(byte[] r11, R3PinPairingEnable r12) {
        Pair r2 = null;
        boolean r3 = false;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    @fkj
    public final R3PinPairingEnable enable() {
        final byte[] r0 = {-86, -6, 1};
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new ajm(r0, this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return null;
    }
}