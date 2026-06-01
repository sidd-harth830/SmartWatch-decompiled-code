package titan.core.products.reflex_3;

import com.titan.logger.LogEventKt;
import defpackage.ckm;
import defpackage.dkm;
import defpackage.ekm;
import defpackage.fkj;
import defpackage.gpj;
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
import titan.commons.CoreSteps;
import titan.commons.R3Steps;
import titan.commons.SportsMode;
import titan.commons.StepsSlotData;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nR3StepsHistoryCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3StepsHistoryCommand.kt\ntitan/core/products/reflex_3/R3StepsHistoryCommand\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,244:1\n221#2,2:245\n*S KotlinDebug\n*F\n+ 1 R3StepsHistoryCommand.kt\ntitan/core/products/reflex_3/R3StepsHistoryCommand\n*L\n142#1:245,2\n*E\n"})
public final class R3StepsHistoryCommand implements DataCommand {

    @fkj
    private TreeMap<Integer, byte[]> incomingPackets;

    @gpj
    private DataCallback<CoreSteps> listener;

    @fkj
    private ArrayList<Byte> missingPackets;
    private int packetSequence;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3StepsHistoryCommand(@fkj String r1) {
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
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{8, 5, 2}, r5, r6, r7, 96, null);
    }

    public static TaskPackage b(byte r11, R3StepsHistoryCommand r12) {
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), null, false, new byte[]{8, 5, 3, r11}, r12.getKey(), 0, 0, 96, null);
    }

    public static TaskPackage c(R3StepsHistoryCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{8, 5, 1, 0}, r11.getKey(), r6, r7, 96, null);
    }

    private final ResponseStatus checkForMissingPackets() {
        int r0 = 2;
        boolean r4 = false;
        if (this.incomingPackets.containsKey(1) == true) goto L5;
    L32:
        DataCallback<CoreSteps> r5 = this.listener;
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
        if (r22 < 13) goto L32;
        byte[] r1 = this.incomingPackets.get(2);
        if (r1 == null) goto L15;
        int r12 = r1.length;
    L17:
        if (r12 < 20) goto L32;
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
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new ekm());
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

    private final void required(final byte r3) {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new ckm(r3, this));
    }

    private final TreeMap<Integer, StepsSlotData> slotDataParse(byte[] r26) {
        TreeMap<Integer, StepsSlotData> r1 = new TreeMap();
        int r2 = ProgressionUtilKt.getProgressionLastElement(0, r26.length - 6, 6);
        if (r2 < 0) goto L12;
        int r3 = 0;
        int r5 = 0;
    L5:
        int r6 = r3 + 1;
        String r7 = CommonKt.convertToBinaryString$default(r26[r5 + 5], false, 1, null) + CommonKt.convertToBinaryString$default(r26[r5 + 4], false, 1, null) + CommonKt.convertToBinaryString$default(r26[r5 + 3], false, 1, null) + CommonKt.convertToBinaryString$default(r26[r5 + 2], false, 1, null) + CommonKt.convertToBinaryString$default(r26[r5 + 1], false, 1, null) + CommonKt.convertToBinaryString$default(r26[r5], false, 1, null);
        Integer r32 = Integer.valueOf(r3);
        SportsMode r10 = SportsMode.Companion.getReflex3Mode(Integer.parseInt(r7.substring(46, 48)));
        long r12 = CommonKt.toDecimal(r7.substring(34, 46));
        long r15 = CommonKt.toDecimal(r7.substring(30, 34));
        long r17 = CommonKt.toDecimal(r7.substring(20, 30));
        long r19 = CommonKt.toDecimal(r7.substring(8, 20));
        if (CommonKt.toDecimal(r7.substring(0, 8)) != 1) goto L8;
        boolean r192 = true;
    L9:
        r1.put(r32, new StepsSlotData(r10, r12, r15, r17, r19, r192));
        if (r5 == r2) goto L12;
        r5 = r5 + 6;
        r3 = r6;
        goto L5
    L8:
        r192 = false;
    L12:
        return r1;
    }

    @fkj
    public final R3StepsHistoryCommand callback(@fkj DataCallback<CoreSteps> r1) {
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
        DataCallback<CoreSteps> r6 = this.listener;
        if (r6 == null) goto L20;
        r6.onResult(new Response.Status(r4, r3, r2, r34 == true ? 1 : 0));
    L20:
        return ResponseStatus.COMPLETED;
    L22:
        return checkForMissingPackets();
    L24:
        if (r7.length <= 1) goto L30;
        if (r7[1] == 5) goto L30;
        return ResponseStatus.INCOMPATIBLE;
    L30:
        if (r7.length >= 4) goto L36;
        DataCallback<CoreSteps> r62 = this.listener;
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
        DataCallback<CoreSteps> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3StepsHistoryCommand getData() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new dkm(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    public final void parse() {
        boolean r2 = true;
        byte[] r0 = new byte[0];
        Iterator<Map.Entry<Integer, byte[]>> r5 = this.incomingPackets.entrySet().iterator();
    L3:
        byte[] r6 = r0;
    L4:
        int r9 = 2;
        if (r5.hasNext() == false) goto L9;
        Map.Entry<Integer, byte[]> r02 = r5.next();
        int r10 = r02.getKey().intValue();
        byte[] r03 = r02.getValue();
        if (r10 <= 2) goto L4;
        r0 = CommonKt.byteMerge(r6, CommonKt.byteCopy(r03, 4, r03[3]));
        goto L3
    L9:
        byte[] r52 = this.incomingPackets.get(1);
        byte[] r102 = this.incomingPackets.get(2);
        String r11 = null;
        if (r52 != null) goto L12;
    L33:
        DataCallback<CoreSteps> r04 = this.listener;
        if (r04 == null) goto L46;
        r04.onResult(new Response.Status(r2, 0 == true ? 1 : 0, r9, 0 == true ? 1 : 0));
        return;
    L46:
        return;
    L12:
        if (r52.length < 13) goto L33;
        if (r102 == null) goto L33;
        if (r102.length < 20) goto L33;
        LogEventKt.coreLogger$default("Steps : " + CommonKt.getGson().toJson(this.incomingPackets.values()), null, false, 6, null);     // Catch: Exception -> L19
    L22:
        if (CommonKt.toInt$default(new byte[]{r52[4], r52[5]}, false, 1, null) != 0) goto L24;
    L30:
        DataCallback<CoreSteps> r05 = this.listener;
        if (r05 == null) goto L44;
        r05.onResult(new Response.Status(r2, r11, r9, 0 == true ? 1 : 0));
        return;
    L44:
        return;
    L24:
        if (CommonKt.asInt(r52[6]) == 0) goto L30;
        if (CommonKt.asInt(r52[7]) == 0) goto L30;
        R3Steps r17 = new R3Steps(getDate(this.incomingPackets.get(1)), CommonKt.toInt$default(new byte[]{r52[8], r52[9]}, false, 1, null), CommonKt.asInt(r52[10]), CommonKt.asInt(r52[11]), CommonKt.asInt(r52[12]), CommonKt.toLong$default(new byte[]{r102[4], r102[5], r102[6], r102[7]}, false, 1, null), CommonKt.toLong$default(new byte[]{r102[8], r102[9], r102[10], r102[11]}, false, 1, null), CommonKt.toLong$default(new byte[]{r102[12], r102[13], r102[14], r102[15]}, false, 1, null), CommonKt.toLong$default(new byte[]{r102[16], r102[17], r102[18], r102[19]}, false, 1, null), slotDataParse(r6));
        DataCallback<CoreSteps> r1 = this.listener;
        if (r1 == null) goto L42;
        r1.onResult(new Response.Result(r17));
        return;
    L42:
        return;
    L19:
        e = move-exception;
        e.printStackTrace();
        goto L22
    }
}