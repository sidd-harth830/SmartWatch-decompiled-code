package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.xim;
import defpackage.yim;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.SourceDebugExtension;
import titan.commons.CommonKt;
import titan.commons.CoreMultiSport;
import titan.commons.controller.MultiSportInfo;
import titan.commons.controller.wearable.MultiSportHelperKt;
import titan.commons.controller.wearable.WearableController;
import titan.core.bluetooth.CommManagerKt;
import titan.core.products.DataCallback;
import titan.core.products.DataCommand;
import titan.core.products.Response;
import titan.core.products.ResponseStatus;
import titan.core.products.TaskPackage;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension({"SMAP\nR3MultiSportV3Command.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3MultiSportV3Command.kt\ntitan/core/products/reflex_3/R3MultiSportV3Command\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n221#2,2:281\n1#3:283\n*S KotlinDebug\n*F\n+ 1 R3MultiSportV3Command.kt\ntitan/core/products/reflex_3/R3MultiSportV3Command\n*L\n88#1:281,2\n*E\n"})
public final class R3MultiSportV3Command implements DataCommand {

    @fkj
    private TreeMap<Integer, byte[]> incomingPackets;

    @gpj
    private DataCallback<CoreMultiSport> listener;
    private int packetLength;
    private int packetSequence;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3MultiSportV3Command(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.incomingPackets = new TreeMap();
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(byte[] r11, R3MultiSportV3Command r12) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af6-0000-1000-8000-00805f9b34fb"), r2, r3, r11, r12.getKey(), r6, r7, 96, null);
    }

    public static TaskPackage b() {
        Pair r2 = null;
        boolean r3 = false;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{3, 16, -96, -120, 19, 1, -48, 7, 12, 11}, r5, r6, r7, 96, null);
    }

    private final void endSync() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new yim());
    }

    private final void endSyncCommand() {
        endSync();
        endSync();
    }

    private final Date getDate(byte[] r9) {
        Calendar r0 = CommonKt.getLocalCalendar();
        if (r9 == null) goto L5;
        r0.set(CommonKt.toInt$default(new byte[]{r9[4], r9[5]}, false, 1, null), CommonKt.asInt(r9[6]) - 1, CommonKt.asInt(r9[7]), CommonKt.asInt(r9[8]), CommonKt.asInt(r9[9]), CommonKt.asInt(r9[10]));
        r0.set(14, 0);
    L5:
        Date r8 = r0.getTime();
        r8.getClass();
        return r8;
    }

    private final R3MultiSportV3ActivityDetails parseActivityData(byte[] r15) {
        TreeMap r14 = new TreeMap();
        TreeMap r0 = new TreeMap();
        TreeMap r1 = new TreeMap();
        int r2 = ProgressionUtilKt.getProgressionLastElement(0, r15.length - 6, 6);
        if (r2 < 0) goto L9;
        int r3 = 0;
        int r5 = 0;
    L5:
        int r6 = r3 + 1;
        r14.put(Integer.valueOf(r3), Integer.valueOf(CommonKt.toInt$default(new byte[]{r15[r5], r15[r5 + 1]}, false, 1, null)));
        r0.put(Integer.valueOf(r3), Integer.valueOf(CommonKt.toInt$default(new byte[]{r15[r5 + 2], r15[r5 + 3]}, false, 1, null)));
        r1.put(Integer.valueOf(r3), Integer.valueOf(CommonKt.toInt$default(new byte[]{r15[r5 + 4], r15[r5 + 5]}, false, 1, null)));
        if (r5 == r2) goto L9;
        r5 = r5 + 6;
        r3 = r6;
    L9:
        return new R3MultiSportV3ActivityDetails(r14, r0, r1);
    }

    private final TreeMap<Integer, Integer> slotHRDataParse(byte[] r5) {
        TreeMap<Integer, Integer> r4 = new TreeMap();
        int r0 = r5.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L8;
        if (CommonKt.asInt(r5[r1]) <= 0) goto L7;
        r4.put(Integer.valueOf(r1), Integer.valueOf(CommonKt.asInt(r5[r1])));
    L7:
        r1 = r1 + 1;
        goto L3
    L8:
        return r4;
    }

    @fkj
    public final R3MultiSportV3Command callback(@fkj DataCallback<CoreMultiSport> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r6) {
        r6.getClass();
        if (r6.length != 0) goto L7;
        return ResponseStatus.INCOMPATIBLE;
    L7:
        if (r6[0] == 51) goto L11;
        return ResponseStatus.INCOMPATIBLE;
    L11:
        if (this.incomingPackets.size() < 1) goto L19;
        TreeMap<Integer, byte[]> r0 = this.incomingPackets;
        int r1 = this.packetSequence + 1;
        this.packetSequence = r1;
        r0.put(Integer.valueOf(r1), r6);
        int r02 = this.packetLength - (r6.length - 1);
        this.packetLength = r02;
        if (r02 > 0) goto L17;
        parse();
        return ResponseStatus.COMPLETED;
    L17:
        return ResponseStatus.INCOMPLETE;
    L19:
        if (r6.length < 8) goto L32;
        if (Arrays.equals(CommonKt.byteCopy(r6, 1, 4), R3MultiSportV3CommandKt.access$getFixedHeader$p()) == false) goto L32;
        this.packetLength = CommonKt.toInt$default(new byte[]{r6[6], r6[7]}, false, 1, null);
        TreeMap<Integer, byte[]> r03 = this.incomingPackets;
        int r12 = this.packetSequence + 1;
        this.packetSequence = r12;
        r03.put(Integer.valueOf(r12), r6);
        int r04 = this.packetLength - (r6.length - 1);
        this.packetLength = r04;
        if (r04 > 0) goto L30;
        if (r6.length > 26) goto L30;
        parse();
        return ResponseStatus.COMPLETED;
    L30:
        return ResponseStatus.INCOMPLETE;
    L32:
        return ResponseStatus.INCOMPATIBLE;
    }

    @Override // titan.core.products.DataCommand
    public void failed() {
        DataCallback<CoreMultiSport> r4 = this.listener;
        if (r4 == null) goto L6;
        String r3 = null;
        r4.onResult(new Response.Status(false, r3, 2, 0 == true ? 1 : 0));
        return;
    }

    @fkj
    public final R3MultiSportV3Command get() {
        final byte[] r0 = ArraysKt.plus(ArraysKt.plus(ArraysKt.plus(ArraysKt.plus(ArraysKt.plus(ArraysKt.plus(new byte[]{51}, R3MultiSportV3CommandKt.access$getFixedHeader$p()), new byte[]{1, 16, 0}), R3MultiSportV3CommandKt.access$getCmdID$p()), new byte[]{0, 0}), new byte[]{0, 4, 0}), R3MultiSportV3CommandKt.access$getSyncOffset$p());
        System.out.println(r0);
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new xim(r0, this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    public final void parse() {
        boolean r1 = false;
        byte[] r2 = new byte[0];
        byte[] r3 = new byte[0];
        byte[] r4 = new byte[0];
        byte[] r5 = new byte[0];
        byte[] r6 = new byte[0];
        byte[] r7 = new byte[0];
        Iterator<Map.Entry<Integer, byte[]>> r8 = this.incomingPackets.entrySet().iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        byte[] r9 = r8.next().getValue();
        r2 = CommonKt.byteMerge(r2, CommonKt.byteCopy(r9, 1, r9.length - 1));
        goto L4
    L6:
        int r11 = 2;
        R3MultiSportV3 r12 = null;
        byte r122 = 0;
        byte r123 = 0;
        if (r2.length >= 78) goto L12;
        DataCallback<CoreMultiSport> r0 = this.listener;
        if (r0 == null) goto L31;
        r0.onResult(new Response.Status(r1, r123 == true ? 1 : 0, r11, r122 == true ? 1 : 0));
        return;
    L31:
        return;
    L12:
        byte[] r32 = CommonKt.byteMerge(r3, CommonKt.byteCopy(r2, 26, 18));
        byte[] r42 = CommonKt.byteMerge(r4, CommonKt.byteCopy(r2, 44, 15));
        byte[] r52 = CommonKt.byteMerge(r5, CommonKt.byteCopy(r2, 59, 19));
        int r13 = CommonKt.toInt$default(new byte[]{r32[14], r32[15]}, false, 1, null);
        if (r13 <= 0) goto L16;
        r6 = CommonKt.byteMerge(r6, CommonKt.byteCopy(r2, 101, r13));
    L16:
        if (r2.length <= 100) goto L18;
        byte r17 = 15;
        int r82 = CommonKt.toInt$default(new byte[]{r2[99], r2[100]}, false, 1, null);
    L19:
        int r132 = r13 + 101;
        if (r82 <= 0) goto L22;
        r7 = CommonKt.byteMerge(r7, CommonKt.byteCopy(r2, r132, r82 * 6));
    L22:
        byte[] r27 = r6;
        String r14 = CommonKt.convertToBinaryString$default(r42[14], false, 1, null) + CommonKt.convertToBinaryString$default(r42[13], false, 1, null) + CommonKt.convertToBinaryString$default(r42[12], false, 1, null) + CommonKt.convertToBinaryString$default(r42[11], false, 1, null) + CommonKt.convertToBinaryString$default(r42[10], false, 1, null) + CommonKt.convertToBinaryString$default(r42[9], false, 1, null) + CommonKt.convertToBinaryString$default(r42[8], false, 1, null) + CommonKt.convertToBinaryString$default(r42[7], false, 1, null) + CommonKt.convertToBinaryString$default(r42[6], false, 1, null) + CommonKt.convertToBinaryString$default(r42[5], false, 1, null);
        R3MultiSportV3ActivityDetails r22 = parseActivityData(r7);
        MultiSportInfo r35 = MultiSportHelperKt.getMultiSportInfoForSDKData(WearableController.Companion.instance(), CommonKt.asInt(r42[4]));
        if (r35 == null) goto L25;
        r12 = new R3MultiSportV3(getDate(r32), CommonKt.toInt$default(new byte[]{r32[12], r32[13]}, false, 1, null), 5, CommonKt.toInt$default(new byte[]{r32[14], r32[r17]}, false, 1, null), 0, r35, CommonKt.toDecimal(r14.substring(62, 80)), CommonKt.toDecimal(r14.substring(42, 62)), CommonKt.toDecimal(r14.substring(24, 42)), CommonKt.toDecimal(r14.substring(6, 24)), CommonKt.asInt(r52[4]), CommonKt.asInt(r52[5]), CommonKt.toInt$default(new byte[]{r52[6], r52[7]}, false, 1, null), CommonKt.toInt$default(new byte[]{r52[8], r52[9]}, false, 1, null), 0, slotHRDataParse(r27), r22.getStepsDetails(), r22.getCalorieDetails(), r22.getDistanceDetails());
    L25:
        if (r12 == null) goto L32;
        DataCallback<CoreMultiSport> r02 = this.listener;
        if (r02 == null) goto L33;
        r02.onResult(new Response.Result(r12));
        return;
    L33:
        return;
    L32:
        return;
    L18:
        r17 = 15;
        r82 = 0;
        goto L19
    }
}