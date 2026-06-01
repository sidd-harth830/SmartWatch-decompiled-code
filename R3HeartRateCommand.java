package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gim;
import defpackage.gpj;
import defpackage.him;
import defpackage.iim;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import kotlin.Pair;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.SourceDebugExtension;
import titan.commons.CommonKt;
import titan.commons.CoreHeartRate;
import titan.commons.R3HeartRateModel;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nR3HeartRateCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3HeartRateCommand.kt\ntitan/core/products/reflex_3/R3HeartRateCommand\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,266:1\n221#2,2:267\n*S KotlinDebug\n*F\n+ 1 R3HeartRateCommand.kt\ntitan/core/products/reflex_3/R3HeartRateCommand\n*L\n190#1:267,2\n*E\n"})
public final class R3HeartRateCommand implements DataCommand {

    @fkj
    private TreeMap<Integer, byte[]> incomingPackets;

    @gpj
    private DataCallback<CoreHeartRate> listener;

    @fkj
    private ArrayList<Byte> missingPackets;
    private int packetSequence;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3HeartRateCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.incomingPackets = new TreeMap();
        this.missingPackets = new ArrayList();
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a() {
        Pair r2 = null;
        boolean r3 = false;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{8, 7, 2, 0}, r5, r6, r7, 96, null);
    }

    public static TaskPackage b(byte r11, R3HeartRateCommand r12) {
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), null, true, new byte[]{8, 7, 3, r11}, r12.getKey(), 0, 0, 96, null);
    }

    public static TaskPackage c(R3HeartRateCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{8, 7, 1, 0}, r11.getKey(), r6, r7, 96, null);
    }

    private final ResponseStatus checkForMissingPackets() {
        int r0 = 2;
        boolean r4 = false;
        if (this.incomingPackets.containsKey(1) == true) goto L5;
    L32:
        DataCallback<CoreHeartRate> r5 = this.listener;
        if (r5 == null) goto L36;
        r5.onResult(new Response.Status(r4, null, r0, 0 == true ? 1 : 0));
    L36:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L5:
        if (this.incomingPackets.containsKey(2) == false) goto L32;
        byte[] r2 = this.incomingPackets.get(1);
        if (r2 == null) goto L9;
        int r22 = r2.length;
    L11:
        if (r22 < 14) goto L32;
        byte[] r1 = this.incomingPackets.get(2);
        if (r1 == null) goto L15;
        int r12 = r1.length;
    L17:
        if (r12 < 13) goto L32;
        ArrayList<Byte> r02 = new ArrayList();
        this.missingPackets = r02;
        if (r02.isEmpty() == false) goto L23;
        parse();
        endSync();
        return ResponseStatus.COMPLETED;
    L23:
        if (this.missingPackets.isEmpty() == true) goto L31;
        Iterator<Byte> r03 = this.missingPackets.iterator();
        r03.getClass();
    L26:
        if (r03.hasNext() == false) goto L29;
        Byte r13 = r03.next();
        r13.getClass();
        required(r13.byteValue());
        goto L26
    L29:
        return ResponseStatus.ITEM_MISSED;
    L31:
        return ResponseStatus.INCOMPATIBLE;
    L15:
        r12 = 0;
        goto L17
    L9:
        r22 = 0;
        goto L11
    }

    private final void endSync() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new gim());
    }

    private final Date getDate(byte[] r9) {
        Calendar r0 = CommonKt.getLocalCalendar();
        if (r9 == null) goto L5;
        r0.set(CommonKt.toInt$default(new byte[]{r9[4], r9[5]}, false, 1, null), CommonKt.asInt(r9[6]) - 1, CommonKt.asInt(r9[7]), 0, 0, 0);
        r0.set(14, 0);
    L5:
        Date r8 = r0.getTime();
        r8.getClass();
        return r8;
    }

    private final void parse() {
        byte[] r2 = new byte[0];
        Iterator<Map.Entry<Integer, byte[]>> r3 = this.incomingPackets.entrySet().iterator();
    L3:
        int r6 = 2;
        if (r3.hasNext() == false) goto L8;
        Map.Entry<Integer, byte[]> r4 = r3.next();
        int r7 = r4.getKey().intValue();
        byte[] r42 = r4.getValue();
        if (r7 <= 2) goto L3;
        r2 = CommonKt.byteMerge(r2, CommonKt.byteCopy(r42, 4, r42[3]));
        goto L3
    L8:
        boolean r43 = true;
        byte[] r32 = this.incomingPackets.get(1);
        byte[] r72 = this.incomingPackets.get(2);
        String r8 = null;
        if (r32 != null) goto L11;
    L29:
        DataCallback<CoreHeartRate> r0 = this.listener;
        if (r0 == null) goto L40;
        r0.onResult(new Response.Status(r43, 0 == true ? 1 : 0, r6, 0 == true ? 1 : 0));
        return;
    L40:
        return;
    L11:
        if (r32.length < 14) goto L29;
        if (r72 == null) goto L29;
        if (r72.length < 13) goto L29;
        if (CommonKt.toInt$default(new byte[]{r32[4], r32[5]}, false, 1, null) != 0) goto L18;
    L25:
        DataCallback<CoreHeartRate> r02 = this.listener;
        if (r02 == null) goto L39;
        r02.onResult(new Response.Status(r43, r8, r6, 0 == true ? 1 : 0));
        return;
    L39:
        return;
    L18:
        if (CommonKt.asInt(r32[6]) == 0) goto L25;
        if (CommonKt.asInt(r32[7]) == 0) goto L25;
        Date r15 = CommonKt.atStartOfDay(getDate(r32));
        int r5 = CommonKt.toInt$default(new byte[]{r32[8], r32[9]}, false, 1, null);
        int r20 = CommonKt.asInt(r32[10]);
        R3HeartRateModel r14 = new R3HeartRateModel(r15, r5, CommonKt.toInt$default(new byte[]{r32[11], r32[12]}, false, 1, null), CommonKt.asInt(r32[13]), 0, r20, CommonKt.asInt(r72[4]), CommonKt.asInt(r72[5]), CommonKt.asInt(r72[6]), CommonKt.toInt$default(new byte[]{r72[7], r72[8]}, false, 1, null), CommonKt.toInt$default(new byte[]{r72[9], r72[10]}, false, 1, null), CommonKt.toInt$default(new byte[]{r72[11], r72[12]}, false, 1, null), slotDataParse(r15, CommonKt.toInt$default(new byte[]{r32[8], r32[9]}, false, 1, null), r2));
        DataCallback<CoreHeartRate> r03 = this.listener;
        if (r03 == null) goto L38;
        r03.onResult(new Response.Result(r14));
        return;
    }

    private final void required(final byte r3) {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new iim(r3, this));
    }

    private final TreeMap<Long, Integer> slotDataParse(Date r6, int r7, byte[] r8) {
        Calendar r5 = CommonKt.getLocalCalendar();
        r5.setTime(r6);
        TreeMap<Long, Integer> r62 = new TreeMap();
        r5.add(12, r7);
        int r2 = 0;
        int r72 = ProgressionUtilKt.getProgressionLastElement(0, r8.length - 2, 2);
        if (r72 < 0) goto L9;
    L4:
        r5.add(12, CommonKt.asInt(r8[r2]));
        int r1 = r2 + 1;
        if (CommonKt.asInt(r8[r1]) <= 0) goto L7;
        r62.put(Long.valueOf(r5.getTimeInMillis()), Integer.valueOf(CommonKt.asInt(r8[r1])));
    L7:
        if (r2 == r72) goto L9;
        r2 = r2 + 2;
    L9:
        return r62;
    }

    @fkj
    public final R3HeartRateCommand callback(@fkj DataCallback<CoreHeartRate> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r7) {
        r7.getClass();
        if (r7.length == 0) goto L5;
        boolean r0 = false;
        if (r7[0] != 8) goto L9;
        int r2 = 2;
        String r3 = null;
        byte r32 = 0;
        byte r33 = 0;
        byte r34 = 0;
        boolean r4 = true;
        if (r7.length <= 1) goto L24;
        if (r7[1] != (-18)) goto L24;
        if (this.incomingPackets.size() != 0) goto L22;
        DataCallback<CoreHeartRate> r6 = this.listener;
        if (r6 == null) goto L20;
        r6.onResult(new Response.Status(r4, r3, r2, r34 == true ? 1 : 0));
    L20:
        return ResponseStatus.COMPLETED;
    L22:
        return checkForMissingPackets();
    L24:
        if (r7.length <= 1) goto L30;
        if (r7[1] == 7) goto L30;
        return ResponseStatus.INCOMPATIBLE;
    L30:
        if (r7.length >= 4) goto L36;
        DataCallback<CoreHeartRate> r62 = this.listener;
        if (r62 == null) goto L35;
        r62.onResult(new Response.Status(r0, r33 == true ? 1 : 0, r2, r32 == true ? 1 : 0));
    L35:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L36:
        TreeMap<Integer, byte[]> r02 = this.incomingPackets;
        int r1 = this.packetSequence + 1;
        this.packetSequence = r1;
        r02.put(Integer.valueOf(r1), r7);
        if (this.missingPackets.isEmpty() == true) goto L48;
        int r72 = this.missingPackets.indexOf(Byte.valueOf(r7[2]));
        if (r72 == (-1)) goto L42;
        this.missingPackets.remove(r72);
    L42:
        if (this.missingPackets.isEmpty() == false) goto L46;
        return checkForMissingPackets();
    L46:
        return ResponseStatus.INCOMPLETE;
    L48:
        return ResponseStatus.INCOMPLETE;
    L9:
        return ResponseStatus.INCOMPATIBLE;
    L5:
        return ResponseStatus.INCOMPATIBLE;
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<CoreHeartRate> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3HeartRateCommand get() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new him(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }
}