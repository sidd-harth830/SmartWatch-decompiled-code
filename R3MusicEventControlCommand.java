package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import java.util.UUID;
import kotlin.collections.ArraysKt;
import titan.core.products.DataCommand;
import titan.core.products.ResponseStatus;

/* JADX INFO: loaded from: classes7.dex */
public final class R3MusicEventControlCommand implements DataCommand {
    private final UUID uuid;

    public R3MusicEventControlCommand() {
        this.uuid = UUID.randomUUID();
    }

    public final void check() {
    }

    @fkj
    public final ResponseStatus checkEventControl(@fkj byte[] r3) {
        r3.getClass();
        if (r3.length != 0) goto L5;
        boolean r2 = true;
    L6:
        if (r2 == true) goto L12;
        if (r3[0] == 7) goto L12;
        return ResponseStatus.INCOMPATIBLE;
    L12:
        if (r3.length <= 1) goto L18;
        if (r3[1] == 1) goto L18;
        return ResponseStatus.INCOMPATIBLE;
    L18:
        if (r3.length <= 2) goto L24;
        if (ArraysKt.contains(R3MusicEventControlCommandKt.access$getMusicCommands$p(), r3[2]) == false) goto L24;
        return ResponseStatus.COMPLETED;
    L24:
        return ResponseStatus.INCOMPATIBLE;
    L5:
        r2 = false;
        goto L6
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }
}