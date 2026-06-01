package titan.core.products.reflex_3;

import defpackage.fkj;
import defpackage.gpj;
import defpackage.uim;
import defpackage.vim;
import defpackage.wim;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import kotlin.Pair;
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
@SourceDebugExtension({"SMAP\nR3MultiSportCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 R3MultiSportCommand.kt\ntitan/core/products/reflex_3/R3MultiSportCommand\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n221#2,2:302\n1#3:304\n*S KotlinDebug\n*F\n+ 1 R3MultiSportCommand.kt\ntitan/core/products/reflex_3/R3MultiSportCommand\n*L\n192#1:302,2\n*E\n"})
public final class R3MultiSportCommand implements DataCommand {

    @fkj
    private TreeMap<Integer, byte[]> incomingPackets;

    @gpj
    private DataCallback<CoreMultiSport> listener;

    @fkj
    private ArrayList<Byte> missingPackets;
    private int packetSequence;

    @fkj
    private final String productKey;
    private final UUID uuid;

    public R3MultiSportCommand(@fkj String r1) {
        r1.getClass();
        this.productKey = r1;
        this.incomingPackets = new TreeMap();
        this.missingPackets = new ArrayList();
        this.uuid = UUID.randomUUID();
    }

    public static TaskPackage a(R3MultiSportCommand r11) {
        Pair r2 = null;
        boolean r3 = true;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{9, 6, 1}, r11.getKey(), r6, r7, 96, null);
    }

    public static TaskPackage b() {
        Pair r2 = null;
        boolean r3 = false;
        UUID r5 = null;
        int r6 = 0;
        long r7 = 0;
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), r2, r3, new byte[]{9, 6, 0, 1}, r5, r6, r7, 96, null);
    }

    public static TaskPackage c(byte r11) {
        return new TaskPackage(new Pair("00000af0-0000-1000-8000-00805f9b34fb", "00000af1-0000-1000-8000-00805f9b34fb"), null, true, new byte[]{9, 6, 3, r11}, null, 0, 0, 96, null);
    }

    private final ResponseStatus checkForMissingPackets() {
        int r0 = 2;
        boolean r4 = false;
        if (this.incomingPackets.containsKey(1) == true) goto L5;
    L32:
        DataCallback<CoreMultiSport> r5 = this.listener;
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
        if (r22 < 17) goto L32;
        byte[] r1 = this.incomingPackets.get(2);
        if (r1 == null) goto L15;
        int r12 = r1.length;
    L17:
        if (r12 < 15) goto L32;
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
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new uim());
    }

    private final Date getDate(byte[] r8) {
        Calendar r0 = CommonKt.getLocalCalendar();
        if (r8 == null) goto L5;
        r0.set(CommonKt.asInt(r8[4]) + 2000, CommonKt.asInt(r8[5]) - 1, CommonKt.asInt(r8[6]), CommonKt.asInt(r8[7]), CommonKt.asInt(r8[8]), CommonKt.asInt(r8[9]));
        r0.set(14, 0);
    L5:
        Date r7 = r0.getTime();
        r7.getClass();
        return r7;
    }

    private final void required(final byte r2) {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new wim(r2));
    }

    private final TreeMap<Integer, Integer> slotDataParse(byte[] r5) {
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
    public final R3MultiSportCommand callback(@fkj DataCallback<CoreMultiSport> r1) {
        r1.getClass();
        this.listener = r1;
        return this;
    }

    @fkj
    public final ResponseStatus check(@fkj byte[] r7) {
        r7.getClass();
        if (r7.length == 0) goto L5;
        boolean r0 = false;
        if (r7[0] != 9) goto L9;
        boolean r3 = true;
        if (r7.length > 1) goto L13;
    L16:
        String r4 = null;
        byte r42 = 0;
        byte r43 = 0;
        byte r44 = 0;
        int r5 = 2;
        if (r7.length <= 2) goto L32;
        if (r7[1] != 6) goto L32;
        if (r7[2] != 0) goto L32;
        if (this.incomingPackets.size() != 0) goto L30;
        DataCallback<CoreMultiSport> r6 = this.listener;
        if (r6 == null) goto L28;
        r6.onResult(new Response.Status(r3, r4, r5, r44 == true ? 1 : 0));
    L28:
        return ResponseStatus.COMPLETED;
    L30:
        return checkForMissingPackets();
    L32:
        if (r7.length >= 4) goto L38;
        DataCallback<CoreMultiSport> r62 = this.listener;
        if (r62 == null) goto L37;
        r62.onResult(new Response.Status(r0, r43 == true ? 1 : 0, r5, r42 == true ? 1 : 0));
    L37:
        return ResponseStatus.INVALID_DATA_LENGTH;
    L38:
        TreeMap<Integer, byte[]> r02 = this.incomingPackets;
        int r1 = this.packetSequence + 1;
        this.packetSequence = r1;
        r02.put(Integer.valueOf(r1), r7);
        if (this.missingPackets.isEmpty() == true) goto L50;
        int r72 = this.missingPackets.indexOf(Byte.valueOf(r7[2]));
        if (r72 == (-1)) goto L44;
        this.missingPackets.remove(r72);
    L44:
        if (this.missingPackets.isEmpty() == false) goto L48;
        return checkForMissingPackets();
    L48:
        return ResponseStatus.INCOMPLETE;
    L50:
        return ResponseStatus.INCOMPLETE;
    L13:
        if (r7[1] == 6) goto L16;
        return ResponseStatus.INCOMPATIBLE;
    L9:
        return ResponseStatus.INCOMPATIBLE;
    L5:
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
    public final R3MultiSportCommand get() {
        CommManagerKt.getSmartWearableManager(this.productKey).getWearable().executeCommand(new vim(this));
        return this;
    }

    @Override // titan.core.products.DataCommand
    @gpj
    public UUID getKey() {
        return this.uuid;
    }

    public final void parse() {
        int r1 = 2;
        byte[] r4 = new byte[0];
        Iterator<Map.Entry<Integer, byte[]>> r5 = this.incomingPackets.entrySet().iterator();
    L3:
        int r8 = 4;
        if (r5.hasNext() == false) goto L8;
        Map.Entry<Integer, byte[]> r6 = r5.next();
        int r9 = r6.getKey().intValue();
        byte[] r62 = r6.getValue();
        if (r9 <= 3) goto L3;
        r4 = CommonKt.byteMerge(r4, CommonKt.byteCopy(r62, 4, r62[3]));
        goto L3
    L8:
        boolean r63 = true;
        byte[] r52 = this.incomingPackets.get(1);
        byte[] r92 = this.incomingPackets.get(2);
        byte[] r7 = this.incomingPackets.get(3);
        R3MultiSport r10 = null;
        if (r52 != null) goto L11;
    L32:
        DataCallback<CoreMultiSport> r0 = this.listener;
        if (r0 == null) goto L44;
        r0.onResult(new Response.Status(r63, 0 == true ? 1 : 0, r1, 0 == true ? 1 : 0));
        return;
    L44:
        return;
    L11:
        if (r52.length < 17) goto L32;
        if (r92 == null) goto L32;
        if (r92.length < 15) goto L32;
        if (r7 == null) goto L32;
        if (r7.length < 12) goto L32;
        StringBuilder r11 = new StringBuilder();
        byte[] r2 = this.incomingPackets.get(2);
        if (r2 == null) goto L23;
        int r15 = 14;
    L21:
        if (r8 >= r15) goto L23;
        r11.append(CommonKt.convertToBinaryString$default(r2[r15], false, 1, null));
        r15 = r15 - 1;
        r8 = r8;
    L23:
        int r16 = r8;
        int r22 = r11.toString().length();
        MultiSportInfo r23 = MultiSportHelperKt.getMultiSportInfoForSDKData(WearableController.Companion.instance(), CommonKt.asInt(r92[r16]));
        if (r23 == null) goto L26;
        Date r18 = getDate(r52);
        int r20 = CommonKt.toInt$default(new byte[]{r52[11], r52[12]}, false, 1, null);
        int r21 = CommonKt.toInt$default(new byte[]{r52[13], r52[14]}, false, 1, null);
        int r222 = CommonKt.toInt$default(new byte[]{r52[15], r52[16]}, false, 1, null);
        int r53 = r22 - 18;
        String r93 = r11.substring(r53, r22);
        r93.getClass();
        long r24 = CommonKt.toDecimal(r93);
        int r94 = r22 - 38;
        String r54 = r11.substring(r94, r53);
        r54.getClass();
        long r26 = CommonKt.toDecimal(r54);
        int r55 = r22 - 56;
        String r95 = r11.substring(r55, r94);
        r95.getClass();
        long r28 = CommonKt.toDecimal(r95);
        String r25 = r11.substring(r22 - 74, r55);
        r25.getClass();
        r10 = new R3MultiSport(r18, 5, r20, r21, r222, r23, r24, r26, r28, CommonKt.toDecimal(r25), CommonKt.asInt(r7[r16]), CommonKt.asInt(r7[5]), CommonKt.toInt$default(new byte[]{r7[6], r7[7]}, false, 1, null), CommonKt.toInt$default(new byte[]{r7[8], r7[9]}, false, 1, null), CommonKt.toInt$default(new byte[]{r7[10], r7[11]}, false, 1, null), slotDataParse(r4));
    L26:
        System.out.println(r10);
        if (r10 == null) goto L42;
        DataCallback<CoreMultiSport> r02 = this.listener;
        if (r02 == null) goto L43;
        r02.onResult(new Response.Result(r10));
        return;
    L43:
        return;
    }
}