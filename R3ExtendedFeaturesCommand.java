package titan.core.products.reflex_3;

import defpackage.aim;
import defpackage.fkj;
import defpackage.gpj;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Pair;
import kotlin.text.StringsKt;
import titan.commons.CommonKt;
import titan.commons.LangSupport;
import titan.commons.SupportedFeatures;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
public final class R3ExtendedFeaturesCommand implements DataCommand {

    @gpj
    private DataCallback<SupportedFeatures> listener;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3ExtendedFeaturesCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3ExtendedFeaturesCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{2, 7}, r11.getKey(), r6, r7, 96, null);
    }

    private final ArrayList<LangSupport> getLanguageSupport(byte r4) {
        String r3 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r4, false, 1, null), 8, '0')).toString();
        ArrayList<LangSupport> r42 = new ArrayList();
        if (r3.charAt(0) != '1') goto L6;
        r42.add(LangSupport.ROMANIAN);
    L6:
        if (r3.charAt(1) != '1') goto L9;
        r42.add(LangSupport.LITHUANIAN);
    L9:
        if (r3.charAt(2) != '1') goto L12;
        r42.add(LangSupport.DUTCH);
    L12:
        if (r3.charAt(3) != '1') goto L15;
        r42.add(LangSupport.SLOVENIAN);
    L15:
        if (r3.charAt(4) != '1') goto L18;
        r42.add(LangSupport.HUNGARIAN);
    L18:
        if (r3.charAt(5) != '1') goto L21;
        r42.add(LangSupport.POLISH);
    L21:
        if (r3.charAt(6) != '1') goto L24;
        r42.add(LangSupport.RUSSIAN);
    L24:
        if (r3.charAt(7) != '1') goto L26;
        r42.add(LangSupport.UKRAINIAN);
    L26:
        return r42;
    }

    @fkj
    public final R3ExtendedFeaturesCommand callback(@fkj DataCallback<SupportedFeatures> r1) {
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
        if (r5[1] == 7) goto L19;
        return ResponseStatus.INCOMPATIBLE;
    L19:
        if (r5.length >= 4) goto L25;
        DataCallback<SupportedFeatures> r4 = this.listener;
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
        DataCallback<SupportedFeatures> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3ExtendedFeaturesCommand get() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new aim(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    public final void parse(@fkj byte[] r9) {
        r9.getClass();
        boolean r2 = false;
        String r0 = StringsKt.reversed(StringsKt.padStart(CommonKt.convertToBinaryString$default(r9[3], false, 1, null), 8, '0')).toString();
        if (r0.charAt(0) != '1') goto L5;
        boolean r4 = true;
    L7:
        if (r0.charAt(1) != '1') goto L9;
        boolean r6 = true;
    L11:
        if (r0.charAt(2) != '1') goto L13;
        r2 = true;
    L13:
        R3ExtendedSupportedFeatures r1 = new R3ExtendedSupportedFeatures(r4, r6, r2, getLanguageSupport(r9[2]));
        DataCallback<SupportedFeatures> r8 = this.listener;
        if (r8 == null) goto L17;
        r8.onResult(new Response.Result(r1));
        return;
    L17:
        return;
    L9:
        r6 = false;
        goto L11
    L5:
        r4 = false;
        goto L7
    }
}